#!/usr/bin/env python3
"""In-memory lab order server for the QE Lab network lesson.

Plain HTTP, standard library only. No payments, secrets, or external services.
Binds to loopback by default so an Android emulator can reach it at 10.0.2.2.
"""
from __future__ import annotations

import argparse
import json
import socket
import sys
import threading
import time
from http.server import BaseHTTPRequestHandler, ThreadingHTTPServer
from typing import Any
from urllib.parse import urlparse

_ABORT_ERRORS = (ConnectionResetError, BrokenPipeError, ConnectionAbortedError)


class LabStore:
    """Thread-safe in-memory orders, idempotency keys, and one-shot faults."""

    def __init__(self) -> None:
        self._lock = threading.Lock()
        self.reset()

    def reset(self) -> None:
        with self._lock:
            self._orders: list[dict[str, Any]] = []
            self._by_key: dict[str, dict[str, Any]] = {}
            self._next_id = 1
            self._fault: dict[str, Any] | None = None

    def set_fault(self, delay_ms: int = 0, drop_reply: bool = False) -> dict[str, Any]:
        fault = {"delay_ms": max(0, int(delay_ms)), "drop_reply": bool(drop_reply)}
        with self._lock:
            self._fault = dict(fault)
        return fault

    def take_fault(self) -> dict[str, Any] | None:
        with self._lock:
            fault = self._fault
            self._fault = None
            return dict(fault) if fault else None

    def create_or_replay(self, item: str, key: str | None) -> tuple[dict[str, Any], bool]:
        """Store an order, or return the original if the request key was seen."""
        with self._lock:
            if key:
                existing = self._by_key.get(key)
                if existing is not None:
                    return dict(existing), False
            order: dict[str, Any] = {"id": f"ord-{self._next_id}", "item": item}
            self._next_id += 1
            if key:
                order["idempotency_key"] = key
                self._by_key[key] = order
            self._orders.append(order)
            return dict(order), True

    def snapshot(self) -> dict[str, Any]:
        with self._lock:
            orders = [dict(o) for o in self._orders]
            return {"count": len(orders), "orders": orders}


STORE = LabStore()


def format_order_log(*, key: bool, created: bool, order_id: str) -> str:
    action = "stored" if created else "replayed"
    key_state = "yes" if key else "no"
    return f"POST /orders key={key_state} {action} id={order_id}"


def _read_json(handler: BaseHTTPRequestHandler) -> dict[str, Any]:
    length = int(handler.headers.get("Content-Length", "0") or "0")
    raw = handler.rfile.read(length) if length > 0 else b""
    if not raw:
        return {}
    try:
        data = json.loads(raw.decode("utf-8"))
    except (UnicodeDecodeError, json.JSONDecodeError) as exc:
        raise ValueError(f"invalid JSON: {exc}") from exc
    if data is None:
        return {}
    if not isinstance(data, dict):
        raise ValueError("JSON object required")
    return data


class LabHandler(BaseHTTPRequestHandler):
    store: LabStore = STORE
    request_log: bool = False

    def log_message(self, fmt: str, *args: Any) -> None:
        return

    def log_error(self, fmt: str, *args: Any) -> None:
        return

    def handle_one_request(self) -> None:
        try:
            super().handle_one_request()
        except _ABORT_ERRORS:
            self.close_connection = True

    def handle(self) -> None:
        try:
            super().handle()
        except _ABORT_ERRORS:
            self.close_connection = True

    def finish(self) -> None:
        try:
            super().finish()
        except (*_ABORT_ERRORS, OSError):
            pass

    def _emit(self, line: str) -> None:
        if self.request_log:
            print(line, flush=True)

    def _send_json(self, code: int, payload: dict[str, Any]) -> None:
        body = json.dumps(payload).encode("utf-8")
        try:
            self.send_response(code)
            self.send_header("Content-Type", "application/json; charset=utf-8")
            self.send_header("Content-Length", str(len(body)))
            self.end_headers()
            self.wfile.write(body)
        except (*_ABORT_ERRORS, OSError):
            self.close_connection = True

    def _send_error_json(self, code: int, message: str) -> None:
        self._send_json(code, {"error": message})

    def _drop_reply(self) -> None:
        self.close_connection = True
        try:
            self.connection.shutdown(socket.SHUT_RDWR)
        except OSError:
            pass
        try:
            self.connection.close()
        except OSError:
            pass

    def do_GET(self) -> None:
        path = urlparse(self.path).path
        self._emit(f"GET {path}")
        if path == "/orders":
            self._send_json(200, self.store.snapshot())
            return
        if path in ("/", "/health"):
            self._send_json(200, {"ok": True, "service": "qelab-orders"})
            return
        self._send_error_json(404, "not found")

    def do_POST(self) -> None:
        path = urlparse(self.path).path
        try:
            payload = _read_json(self)
        except ValueError as exc:
            self._emit(f"POST {path}")
            self._send_error_json(400, str(exc))
            return
        if path == "/reset":
            self.store.reset()
            self._emit("POST /reset")
            self._send_json(200, {"reset": True})
            return
        if path == "/fault":
            delay_ms = int(payload.get("delay_ms", 0) or 0)
            drop_reply = bool(payload.get("drop_reply", False))
            fault = self.store.set_fault(delay_ms=delay_ms, drop_reply=drop_reply)
            self._emit("POST /fault")
            self._send_json(200, {"fault": fault})
            return
        if path == "/orders":
            self._handle_create(payload)
            return
        self._emit(f"POST {path}")
        self._send_error_json(404, "not found")

    def _handle_create(self, payload: dict[str, Any]) -> None:
        item = payload.get("item", "lab-widget")
        if not isinstance(item, str) or not item:
            item = "lab-widget"
        key_header = self.headers.get("Idempotency-Key")
        key = key_header.strip() if isinstance(key_header, str) and key_header.strip() else None
        order, created = self.store.create_or_replay(item, key)
        self._emit(format_order_log(key=bool(key), created=created, order_id=str(order.get("id", ""))))
        fault = self.store.take_fault()
        if fault:
            delay_ms = int(fault.get("delay_ms", 0) or 0)
            if delay_ms > 0:
                time.sleep(delay_ms / 1000.0)
            if fault.get("drop_reply"):
                self._drop_reply()
                return
        try:
            self._send_json(200, order)
        except (*_ABORT_ERRORS, OSError):
            # Client already gave up (timeout) after the order was stored.
            return


class LabHTTPServer(ThreadingHTTPServer):
    """Threading server that does not print tracebacks for aborted keep-alive sockets."""

    def handle_error(self, request: Any, client_address: Any) -> None:
        exc = sys.exc_info()[1]
        if isinstance(exc, _ABORT_ERRORS):
            return
        super().handle_error(request, client_address)


def make_handler(store: LabStore, request_log: bool = False) -> type[LabHandler]:
    class BoundHandler(LabHandler):
        pass

    BoundHandler.store = store
    BoundHandler.request_log = request_log
    BoundHandler.protocol_version = "HTTP/1.1"
    return BoundHandler


def serve(
    host: str,
    port: int,
    store: LabStore | None = None,
    request_log: bool = False,
) -> LabHTTPServer:
    handler = make_handler(store or STORE, request_log=request_log)
    return LabHTTPServer((host, port), handler)


def main() -> None:
    parser = argparse.ArgumentParser(
        description="QE Lab local order server (in-memory, no payments)."
    )
    parser.add_argument("--host", default="127.0.0.1", help="Bind address (default 127.0.0.1)")
    parser.add_argument("--port", type=int, default=8080, help="Bind port (default 8080)")
    parser.add_argument(
        "--log",
        dest="request_log",
        action="store_true",
        default=True,
        help="Print one line per request to stdout (default on)",
    )
    parser.add_argument(
        "--quiet",
        dest="request_log",
        action="store_false",
        help="Disable per-request logging",
    )
    args = parser.parse_args()
    httpd = serve(args.host, args.port, request_log=args.request_log)
    print(f"QE Lab order server listening on http://{args.host}:{args.port}", flush=True)
    print("POST /orders  GET /orders  POST /reset  POST /fault", flush=True)
    if args.request_log:
        print("Request logging on (use --quiet to disable)", flush=True)
    try:
        httpd.serve_forever()
    except KeyboardInterrupt:
        print("\nStopping", flush=True)
    finally:
        httpd.server_close()


if __name__ == "__main__":
    main()
