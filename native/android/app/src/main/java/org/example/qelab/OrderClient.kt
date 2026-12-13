package org.example.qelab

import org.json.JSONObject
import java.io.IOException
import java.net.HttpURLConnection
import java.net.SocketTimeoutException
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
        } catch (e: SocketTimeoutException) {
            Outcome.TimedOut
        } catch (e: IOException) {
            Outcome.Failed(e.message ?: "I/O error")
        } catch (e: Exception) {
            Outcome.Failed(e.message ?: e.javaClass.simpleName)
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
        } catch (e: SocketTimeoutException) {
            CountOutcome(null, "timed out")
        } catch (e: Exception) {
            CountOutcome(null, e.message ?: e.javaClass.simpleName)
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
        } catch (e: SocketTimeoutException) {
            conn.disconnect()
            return Outcome.TimedOut
        }
        val text = streamText(conn, code)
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
}
