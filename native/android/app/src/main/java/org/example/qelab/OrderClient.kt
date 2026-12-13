package org.example.qelab

import org.json.JSONObject
import java.net.ConnectException
import java.net.HttpURLConnection
import java.net.NoRouteToHostException
import java.net.ProtocolException
import java.net.SocketException
import java.net.SocketTimeoutException
import java.net.UnknownHostException
import java.net.URL
import java.nio.charset.StandardCharsets

/** Minimal HTTP client for the local lab order server. No extra libraries. */
class OrderClient(private val baseUrl: String, private val timeoutMs: Int) {
    sealed class Outcome {
        data class Success(val orderId: String) : Outcome()
        object TimedOut : Outcome()
        data class Failed(val reason: String) : Outcome()
    }

    data class CountOutcome(val count: Int?, val error: String?)

    fun placeOrder(item: String, idempotencyKey: String?): Outcome {
        return try {
            val body = JSONObject().put("item", item).toString()
            val conn = open("POST", "/orders")
            if (!idempotencyKey.isNullOrBlank()) {
                conn.setRequestProperty("Idempotency-Key", idempotencyKey)
            }
            conn.doOutput = true
            conn.outputStream.use { it.write(body.toByteArray(StandardCharsets.UTF_8)) }
            readOrder(conn)
        } catch (e: Exception) {
            mapFailure(e)
        }
    }

    fun orderCount(): CountOutcome {
        return try {
            val conn = open("GET", "/orders")
            val code = conn.responseCode
            val text = streamText(conn, code)
            conn.disconnect()
            if (code in 200..299) {
                CountOutcome(JSONObject(text).getInt("count"), null)
            } else {
                CountOutcome(null, "HTTP $code")
            }
        } catch (e: Exception) {
            when (val outcome = mapFailure(e)) {
                Outcome.TimedOut -> CountOutcome(null, "timed out")
                is Outcome.Failed -> CountOutcome(null, outcome.reason)
                is Outcome.Success -> CountOutcome(null, "request failed")
            }
        }
    }

    private fun open(method: String, path: String): HttpURLConnection {
        val root = baseUrl.trim().trimEnd('/')
        val conn = URL(root + path).openConnection() as HttpURLConnection
        conn.requestMethod = method
        conn.connectTimeout = timeoutMs
        conn.readTimeout = timeoutMs
        conn.setRequestProperty("Accept", "application/json")
        conn.setRequestProperty("Content-Type", "application/json; charset=utf-8")
        return conn
    }

    private fun readOrder(conn: HttpURLConnection): Outcome {
        val code = try {
            conn.responseCode
        } catch (e: Exception) {
            conn.disconnect()
            return mapFailure(e)
        }
        val text = try {
            streamText(conn, code)
        } catch (e: Exception) {
            conn.disconnect()
            return mapFailure(e)
        }
        conn.disconnect()
        if (code in 200..299) {
            val id = JSONObject(text).getString("id")
            return Outcome.Success(id)
        }
        return Outcome.Failed("HTTP $code")
    }

    private fun streamText(conn: HttpURLConnection, code: Int): String {
        val stream = if (code in 200..299) conn.inputStream else conn.errorStream
        return stream?.bufferedReader(StandardCharsets.UTF_8)?.use { it.readText() }.orEmpty()
    }

    companion object {
        fun mapFailure(error: Throwable): Outcome {
            if (isTimeout(error)) return Outcome.TimedOut
            val blob = failureBlob(error)
            if (isDropped(error, blob)) return Outcome.Failed("connection dropped")
            if (isUnreachable(error, blob)) return Outcome.Failed("cannot reach server")
            return Outcome.Failed("request failed")
        }

        private fun isTimeout(error: Throwable): Boolean {
            var cur: Throwable? = error
            while (cur != null) {
                if (cur is SocketTimeoutException) return true
                val msg = (cur.message ?: "").lowercase()
                if (msg.contains("timeout") || msg.contains("timed out")) return true
                cur = cur.cause
            }
            return false
        }

        private fun isDropped(error: Throwable, blob: String): Boolean {
            if (error is ProtocolException || causeIs<ProtocolException>(error)) return true
            return blob.contains("unexpected end of stream")
                || blob.contains("connection reset")
                || blob.contains("connection abort")
                || blob.contains("broken pipe")
                || blob.contains("connection closed")
                || blob.contains("failed to receive")
                || blob.contains("software caused connection")
                || (error is SocketException && (blob.contains("reset") || blob.contains("pipe")))
        }

        private fun isUnreachable(error: Throwable, blob: String): Boolean {
            if (error is ConnectException
                || error is UnknownHostException
                || error is NoRouteToHostException
                || causeIs<ConnectException>(error)
                || causeIs<UnknownHostException>(error)
                || causeIs<NoRouteToHostException>(error)
            ) {
                return true
            }
            return blob.contains("failed to connect")
                || blob.contains("unable to resolve")
                || blob.contains("unknown host")
                || blob.contains("network is unreachable")
                || blob.contains("no address associated")
                || blob.contains("connection refused")
                || blob.contains("econnrefused")
                || blob.contains("enetunreach")
                || blob.contains("ehostunreach")
        }

        private fun failureBlob(error: Throwable): String {
            val parts = ArrayList<String>()
            var cur: Throwable? = error
            while (cur != null) {
                cur.message?.let { parts.add(it) }
                parts.add(cur.javaClass.simpleName)
                cur = cur.cause
            }
            return parts.joinToString(" ").lowercase()
        }

        private inline fun <reified T> causeIs(error: Throwable): Boolean {
            var cur: Throwable? = error.cause
            while (cur != null) {
                if (cur is T) return true
                cur = cur.cause
            }
            return false
        }
    }
}
