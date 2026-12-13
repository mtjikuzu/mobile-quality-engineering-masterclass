#!/usr/bin/env python3
"""Unit tests for the in-memory lab order server."""
from __future__ import annotations

import contextlib
import http.client
import io
import json
import threading
import time
import unittest
from urllib.error import HTTPError, URLError
from urllib.request import Request, urlopen

import os
import sys

sys.path.insert(0, os.path.dirname(os.path.abspath(__file__)))
import server


class LabServerTests(unittest.TestCase):
    def setUp(self) -> None:
        self.store = server.LabStore()
        self.httpd = server.serve("127.0.0.1", 0, self.store)
        self.port = self.httpd.server_address[1]
        self.thread = threading.Thread(target=self.httpd.serve_forever, daemon=True)
        self.thread.start()
        self.base = f"http://127.0.0.1:{self.port}"

    def tearDown(self) -> None:
        self.httpd.shutdown()
        self.httpd.server_close()

    def _request(
        self,
        method: str,
        path: str,
        body: dict | None = None,
        headers: dict[str, str] | None = None,
        timeout: float = 3.0,
    ) -> tuple[int, dict]:
        data = None if body is None else json.dumps(body).encode("utf-8")
        req_headers = {"Content-Type": "application/json"}
        if headers:
            req_headers.update(headers)
        req = Request(self.base + path, data=data, headers=req_headers, method=method)
        try:
            with urlopen(req, timeout=timeout) as resp:
                raw = resp.read().decode("utf-8")
                payload = json.loads(raw) if raw else {}
                return resp.status, payload
        except HTTPError as exc:
            raw = exc.read().decode("utf-8")
            payload = json.loads(raw) if raw else {"error": str(exc)}
            return exc.code, payload

    def test_same_key_stores_one_order(self) -> None:
        headers = {"Idempotency-Key": "order-1"}
        _, first = self._request("POST", "/orders", {"item": "lab-widget"}, headers)
        _, second = self._request("POST", "/orders", {"item": "lab-widget"}, headers)
        _, listing = self._request("GET", "/orders")
        self.assertEqual(first["id"], second["id"])
        self.assertEqual(listing["count"], 1)
        self.assertEqual(len(listing["orders"]), 1)

    def test_new_key_on_retry_stores_two_orders(self) -> None:
        _, first = self._request(
            "POST", "/orders", {"item": "lab-widget"}, {"Idempotency-Key": "order-1"}
        )
        _, second = self._request(
            "POST", "/orders", {"item": "lab-widget"}, {"Idempotency-Key": "order-2"}
        )
        _, listing = self._request("GET", "/orders")
        self.assertNotEqual(first["id"], second["id"])
        self.assertEqual(listing["count"], 2)

    def test_retry_without_key_stores_two_orders(self) -> None:
        self._request("POST", "/orders", {"item": "lab-widget"})
        self._request("POST", "/orders", {"item": "lab-widget"})
        _, listing = self._request("GET", "/orders")
        self.assertEqual(listing["count"], 2)

    def test_reset_clears_orders_and_keys(self) -> None:
        self._request("POST", "/orders", {"item": "a"}, {"Idempotency-Key": "k"})
        self._request("POST", "/reset")
        _, listing = self._request("GET", "/orders")
        self.assertEqual(listing["count"], 0)
        _, again = self._request("POST", "/orders", {"item": "a"}, {"Idempotency-Key": "k"})
        self.assertEqual(again["id"], "ord-1")

    def test_delay_applies_only_to_next_order(self) -> None:
        self._request("POST", "/fault", {"delay_ms": 200})
        start = time.monotonic()
        self._request("POST", "/orders", {"item": "slow"}, timeout=3.0)
        elapsed = time.monotonic() - start
        self.assertGreaterEqual(elapsed, 0.15)
        start_fast = time.monotonic()
        self._request("POST", "/orders", {"item": "fast"}, timeout=3.0)
        self.assertLess(time.monotonic() - start_fast, 1.0)

    def test_drop_reply_keeps_stored_order(self) -> None:
        self._request("POST", "/fault", {"drop_reply": True})
        try:
            self._request("POST", "/orders", {"item": "lost"}, timeout=2.0)
            self.fail("expected the server to drop the HTTP reply")
        except (URLError, ConnectionError, http.client.HTTPException, TimeoutError, OSError):
            pass
        _, listing = self._request("GET", "/orders")
        self.assertEqual(listing["count"], 1)
        self.assertEqual(listing["orders"][0]["item"], "lost")

    def test_order_is_listed_while_reply_is_delayed(self) -> None:
        self._request("POST", "/fault", {"delay_ms": 400})
        worker = threading.Thread(
            target=lambda: self._request("POST", "/orders", {"item": "pending"}, timeout=3.0)
        )
        worker.start()
        time.sleep(0.08)
        _, listing = self._request("GET", "/orders")
        worker.join()
        self.assertEqual(listing["count"], 1)
        self.assertEqual(listing["orders"][0]["item"], "pending")

    def test_logs_store_and_replay_line(self) -> None:
        self.httpd.RequestHandlerClass.request_log = True
        buf = io.StringIO()
        with contextlib.redirect_stdout(buf):
            self._request("POST", "/orders", {"item": "lab-widget"}, {"Idempotency-Key": "order-1"})
            self._request("POST", "/orders", {"item": "lab-widget"}, {"Idempotency-Key": "order-1"})
        text = buf.getvalue()
        stored = server.format_order_log(key=True, created=True, order_id="ord-1")
        replayed = server.format_order_log(key=True, created=False, order_id="ord-1")
        self.assertEqual(stored, "POST /orders key=yes stored id=ord-1")
        self.assertEqual(replayed, "POST /orders key=yes replayed id=ord-1")
        self.assertIn(stored, text)
        self.assertIn(replayed, text)

    def test_get_orders_does_not_consume_fault(self) -> None:
        self._request("POST", "/fault", {"delay_ms": 150})
        self._request("GET", "/orders")
        start = time.monotonic()
        self._request("POST", "/orders", {"item": "after-get"}, timeout=3.0)
        self.assertGreaterEqual(time.monotonic() - start, 0.10)


if __name__ == "__main__":
    unittest.main()
