# QE Lab local order server

Small in-memory HTTP server for lesson 4 (poor network conditions). It stores toy orders, optionally keyed by an `Idempotency-Key` request header, and can delay or drop the next `POST /orders` reply. No payments, secrets, or external services.

Python 3 standard library only.

## Start the server on the host

From the repository root:

```sh
python3 lab-server/server.py
```

Default bind is `127.0.0.1:8080`. An Android emulator reaches that host loopback as `http://10.0.2.2:8080`.

Optional flags:

```sh
python3 lab-server/server.py --host 127.0.0.1 --port 8080
```

Per-request lines go to stdout by default (method, path, whether `Idempotency-Key` was present, stored or replayed, order id). Example:

```
POST /orders key=no stored id=ord-1
POST /orders key=yes replayed id=ord-1
```

Pass `--quiet` to turn that off. `--log` is accepted and is the default.

Leave this process running while you use the Network lab screen.

## Endpoints

| Method | Path | Purpose |
| --- | --- | --- |
| `POST` | `/orders` | Create an order. JSON body `{"item":"lab-widget"}`. Header `Idempotency-Key` is optional. The same key returns the stored order instead of creating another. |
| `GET` | `/orders` | `{"count": N, "orders": [...]}` |
| `POST` | `/reset` | Clear orders, keys, and any pending fault. |
| `POST` | `/fault` | Shape the next `POST /orders` only. JSON `{"delay_ms": 8000}` and/or `{"drop_reply": true}`. |
| `GET` | `/health` | Liveness check. |

The order is stored before a delay or drop, so a client timeout or a lost reply still leaves a record on the server.

## Run the app on an emulator

1. Install JDK 17+, Android SDK platform 35, and Gradle 8.9 as in `native/README.md`.
2. Create and boot an AVD. Confirm `adb devices` lists one online emulator.
3. Start this server on the host (command above).
4. From `native/android`:

```sh
gradle :app:installDebug --console=plain
```

5. Open the **QE Lab Network** launcher icon (same app, separate activity). Do not use the original QE Lab login/home screens for this lesson; those stay as recorded for videos 1 to 3.
6. Confirm the base URL is `http://10.0.2.2:8080`. Client timeout defaults to 5000 milliseconds.
7. Tap **Refresh count**, then **Place order**.

Launch the screen from a shell if you prefer not to use the extra launcher icon:

```sh
adb shell am start -n org.example.qelab/.NetworkLabActivity
```

## Demonstrate a duplicate order (no request key)

On the host, after the server is up:

```sh
curl -s -X POST http://127.0.0.1:8080/reset
curl -s -X POST http://127.0.0.1:8080/fault -H 'Content-Type: application/json' -d '{"delay_ms":8000}'
```

On the emulator, leave **Use request key** off. Tap **Place order**. The app should show `Timed out` (the client waited about 5 seconds; the server still stored the order). Tap **Retry**. Retry repeats the last request, including whether a request key was sent; changing the toggle after Place order does not change that. The server now holds two orders because the retry had no request key.

Inspect from the host:

```sh
curl -s http://127.0.0.1:8080/orders
```

## Demonstrate a safe retry (with request key)

```sh
curl -s -X POST http://127.0.0.1:8080/reset
curl -s -X POST http://127.0.0.1:8080/fault -H 'Content-Type: application/json' -d '{"delay_ms":8000}'
```

On the emulator, turn **Use request key** on. Tap **Place order**, wait for `Timed out`, then tap **Retry**. `GET /orders` should report `count` 1. The retry sent the same `Idempotency-Key`; the server returned the original order.

A lost reply after the write (order stored, HTTP body never sent):

```sh
curl -s -X POST http://127.0.0.1:8080/reset
curl -s -X POST http://127.0.0.1:8080/fault -H 'Content-Type: application/json' -d '{"drop_reply":true}'
```

Place order once. The status line should show `Failed: connection dropped`. The order still exists on the server. Retry without a request key creates a second order; retry with the same request key does not.

## Shape the emulator network

On a tested emulator, `adb emu network delay` and `adb emu network speed` were accepted by the console but did not visibly affect traffic to `10.0.2.2`. Use `POST /fault` for a deterministic delay or dropped reply. Airplane mode did cut the route.

```sh
adb emu network speed gsm
adb emu network delay gprs
adb emu network speed full
adb emu network delay none
adb shell cmd connectivity airplane-mode enable
adb shell cmd connectivity airplane-mode disable
```

`adb emu` talks to the emulator console of the running AVD. Airplane mode is a device setting (`cmd connectivity`). After airplane mode, Place order should show `Failed: cannot reach server` until connectivity is restored.

Named `network speed` and `network delay` profiles are documented with the [Android emulator console](https://developer.android.com/studio/run/emulator-console). Do not quote throughput or latency numbers unless you measured them on your machine.

## Server tests

From the repository root:

```sh
python3 lab-server/test_server.py
```

Or:

```sh
cd lab-server && python3 -m unittest test_server.py
```

These tests bind an ephemeral local port. They do not need the app or an emulator.

## Instrumented tests (Android)

`NetworkLabTest` uses OkHttp MockWebServer on the device or emulator. It does **not** require this Python process. The class documents that in its header comment. Existing `LabTest` cases still target login/home only.

```sh
cd native/android
gradle :app:connectedDebugAndroidTest --console=plain
```
