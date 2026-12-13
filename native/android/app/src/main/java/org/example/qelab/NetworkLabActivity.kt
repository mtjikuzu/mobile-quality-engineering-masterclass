package org.example.qelab

import android.app.Activity
import android.os.Bundle
import android.text.InputType
import android.text.TextUtils
import android.widget.Button
import android.widget.CheckBox
import android.widget.EditText
import android.widget.LinearLayout
import android.widget.ScrollView
import android.widget.TextView
import java.util.UUID
import java.util.concurrent.Executors

/**
 * Separate networked lab screen for lesson 4.
 * Reach this activity from the QE Lab Network launcher icon, or:
 * adb shell am start -n org.example.qelab/.NetworkLabActivity
 * Existing login/home screens in MainActivity are unchanged.
 */
class NetworkLabActivity : Activity() {
    private val io = Executors.newSingleThreadExecutor()
    private var inFlight = false
    private var hasAttempted = false
    private var lastKey: String? = null
    private var lastUsedKey = false
    private lateinit var statusView: TextView
    private lateinit var countView: TextView
    private lateinit var baseUrlView: EditText
    private lateinit var timeoutView: EditText
    private lateinit var useKeyView: CheckBox
    private lateinit var placeView: Button
    private lateinit var retryView: Button
    private lateinit var refreshView: Button

    override fun onCreate(state: Bundle?) {
        super.onCreate(state)
        val scroll = ScrollView(this)
        val p = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(24, 16, 24, 16)
        }
        scroll.addView(p)
        setContentView(scroll)

        text(p, "Network lab").apply {
            id = R.id.network_title
            contentDescription = "Network lab"
            textSize = 22f
            setTextColor(INK)
        }
        text(p, "Orders go to the local lab server. Retry without a request key can store a second order.").apply {
            textSize = 16f
            setTextColor(INK)
        }

        caption(p, "Base URL")
        baseUrlView = field(p, R.id.network_base_url, "Base URL", "http://10.0.2.2:8080")
        caption(p, "Client timeout (ms)")
        timeoutView = field(p, R.id.network_timeout_ms, "Client timeout in milliseconds", "5000")
        timeoutView.inputType = InputType.TYPE_CLASS_NUMBER

        useKeyView = CheckBox(this).apply {
            id = R.id.network_use_request_key
            text = "Use request key"
            contentDescription = "Use request key"
            textSize = 18f
            setTextColor(INK)
        }
        p.addView(useKeyView)

        statusView = proofLine(p, R.id.network_status, "Request status", "Idle", lines = 2)
        countView = proofLine(p, R.id.network_order_count, "Orders on server", "Orders on server: not fetched", lines = 1)

        placeView = action(p, R.id.network_place_order, "Place order") { submit(newAttempt = true) }
        retryView = action(p, R.id.network_retry, "Retry") { submit(newAttempt = false) }
        retryView.isEnabled = false
        refreshView = action(p, R.id.network_refresh_count, "Refresh count") { refreshCount() }
    }

    override fun onDestroy() {
        io.shutdownNow()
        super.onDestroy()
    }

    private fun text(p: LinearLayout, value: String): TextView =
        TextView(this).apply { text = value; p.addView(this) }

    private fun caption(p: LinearLayout, value: String) {
        p.addView(TextView(this).apply {
            text = value
            textSize = 16f
            setTextColor(INK)
            setPadding(0, 12, 0, 0)
        })
    }

    private fun proofLine(
        p: LinearLayout,
        ident: Int,
        description: String,
        value: String,
        lines: Int
    ): TextView = TextView(this).apply {
        id = ident
        text = value
        contentDescription = description
        textSize = 20f
        setTextColor(INK)
        setLines(lines)
        maxLines = lines
        ellipsize = TextUtils.TruncateAt.END
        if (lines == 1) {
            setSingleLine()
        }
        val fm = paint.fontMetricsInt
        val linePx = (fm.bottom - fm.top).coerceAtLeast(textSize.toInt())
        val extra = if (includeFontPadding) (linePx * 0.25f).toInt() else 0
        val h = (linePx + extra) * lines
        minHeight = h
        maxHeight = h
        p.addView(this)
    }

    private fun field(p: LinearLayout, ident: Int, description: String, value: String): EditText {
        val box = EditText(this).apply {
            id = ident
            setText(value)
            hint = description
            contentDescription = description
            setSingleLine()
            textSize = 18f
            setTextColor(INK)
        }
        p.addView(box)
        return box
    }

    private fun action(p: LinearLayout, ident: Int, title: String, onClick: () -> Unit): Button {
        val b = Button(this).apply {
            id = ident
            text = title
            contentDescription = title
            setOnClickListener { onClick() }
        }
        p.addView(b)
        return b
    }

    private fun timeoutMs(): Int =
        timeoutView.text.toString().toIntOrNull()?.takeIf { it > 0 } ?: 5000

    private fun client(): OrderClient = OrderClient(baseUrlView.text.toString(), timeoutMs())

    private fun submit(newAttempt: Boolean) {
        if (inFlight) return
        if (!newAttempt && !hasAttempted) return
        val key = if (newAttempt) {
            if (useKeyView.isChecked) UUID.randomUUID().toString() else null
        } else {
            if (lastUsedKey) lastKey else null
        }
        if (newAttempt) {
            lastKey = key
            lastUsedKey = key != null
        }
        hasAttempted = true
        inFlight = true
        setBusy(true)
        statusView.text = "Sending"
        io.execute {
            val outcome = try {
                client().placeOrder("lab-widget", key)
            } catch (e: Exception) {
                OrderClient.mapFailure(e)
            }
            val count = try {
                client().orderCount()
            } catch (e: Exception) {
                countFrom(e)
            }
            runOnUiThread {
                statusView.text = when (outcome) {
                    is OrderClient.Outcome.Success -> "Success: order ${outcome.orderId}"
                    OrderClient.Outcome.TimedOut -> "Timed out"
                    is OrderClient.Outcome.Failed -> "Failed: ${outcome.reason}"
                }
                showCount(count)
                inFlight = false
                setBusy(false)
            }
        }
    }

    private fun refreshCount() {
        if (inFlight) return
        inFlight = true
        setBusy(true)
        io.execute {
            val count = try {
                client().orderCount()
            } catch (e: Exception) {
                countFrom(e)
            }
            runOnUiThread {
                showCount(count)
                inFlight = false
                setBusy(false)
            }
        }
    }

    private fun countFrom(error: Exception): OrderClient.CountOutcome {
        return when (val outcome = OrderClient.mapFailure(error)) {
            OrderClient.Outcome.TimedOut -> OrderClient.CountOutcome(null, "timed out")
            is OrderClient.Outcome.Failed -> OrderClient.CountOutcome(null, outcome.reason)
            is OrderClient.Outcome.Success -> OrderClient.CountOutcome(null, "request failed")
        }
    }

    private fun showCount(count: OrderClient.CountOutcome) {
        countView.text = if (count.count != null) {
            "Orders on server: ${count.count}"
        } else {
            "Orders on server: unavailable"
        }
    }

    private fun setBusy(busy: Boolean) {
        val enable = !busy
        placeView.isEnabled = enable
        refreshView.isEnabled = enable
        retryView.isEnabled = enable && hasAttempted
        baseUrlView.isEnabled = enable
        timeoutView.isEnabled = enable
        useKeyView.isEnabled = enable
    }

    companion object {
        private val INK = 0xFF161616.toInt()
    }
}
