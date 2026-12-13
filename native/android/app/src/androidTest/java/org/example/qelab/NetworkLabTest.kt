package org.example.qelab

import android.os.SystemClock
import android.view.View
import androidx.test.espresso.Espresso.onView
import androidx.test.espresso.action.ViewActions.click
import androidx.test.espresso.action.ViewActions.closeSoftKeyboard
import androidx.test.espresso.action.ViewActions.replaceText
import androidx.test.espresso.assertion.ViewAssertions.matches
import androidx.test.espresso.matcher.ViewMatchers.withId
import androidx.test.espresso.matcher.ViewMatchers.withText
import androidx.test.ext.junit.rules.ActivityScenarioRule
import androidx.test.ext.junit.runners.AndroidJUnit4
import okhttp3.mockwebserver.Dispatcher
import okhttp3.mockwebserver.MockResponse
import okhttp3.mockwebserver.MockWebServer
import okhttp3.mockwebserver.RecordedRequest
import okhttp3.mockwebserver.SocketPolicy
import org.hamcrest.Matcher
import org.hamcrest.Matchers.containsString
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertNull
import org.junit.Before
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import java.util.concurrent.TimeUnit
import java.util.concurrent.atomic.AtomicInteger

/**
 * Instrumented tests for the Network lab screen.
 *
 * These tests start [NetworkLabActivity] directly and talk to an on-device
 * OkHttp [MockWebServer] (loopback). They do not require the Python lab-server
 * process or a host listener at 10.0.2.2:8080.
 *
 * Existing [LabTest] cases are unchanged and still cover login/home only.
 */
@RunWith(AndroidJUnit4::class)
class NetworkLabTest {
    @get:Rule val activity = ActivityScenarioRule(NetworkLabActivity::class.java)

    private lateinit var server: MockWebServer
    private val stored = AtomicInteger(0)
    private val postsSeen = AtomicInteger(0)
    private val postDelayMs = AtomicInteger(0)
    private val dropReply = java.util.concurrent.atomic.AtomicBoolean(false)
    private val keys = java.util.concurrent.ConcurrentHashMap<String, String>()

    @Before
    fun startServer() {
        stored.set(0)
        postsSeen.set(0)
        postDelayMs.set(0)
        dropReply.set(false)
        keys.clear()
        server = MockWebServer()
        server.dispatcher = object : Dispatcher() {
            override fun dispatch(request: RecordedRequest): MockResponse {
                val path = request.path ?: ""
                if (request.method == "GET" && path.startsWith("/orders")) {
                    val n = stored.get()
                    return MockResponse()
                        .setHeader("Content-Type", "application/json")
                        .setBody("""{"count":$n,"orders":[]}""")
                }
                if (request.method == "POST" && path.startsWith("/orders")) {
                    postsSeen.incrementAndGet()
                    val key = request.getHeader("Idempotency-Key")
                    val id = synchronized(keys) {
                        if (!key.isNullOrBlank() && keys.containsKey(key)) {
                            keys.getValue(key)
                        } else {
                            val created = "ord-${stored.incrementAndGet()}"
                            if (!key.isNullOrBlank()) keys[key] = created
                            created
                        }
                    }
                    if (dropReply.getAndSet(false)) {
                        return MockResponse().setSocketPolicy(SocketPolicy.DISCONNECT_AFTER_REQUEST)
                    }
                    val delay = postDelayMs.get()
                    val response = MockResponse()
                        .setHeader("Content-Type", "application/json")
                        .setBody("""{"id":"$id","item":"lab-widget"}""")
                    if (delay > 0) {
                        response.setBodyDelay(delay.toLong(), TimeUnit.MILLISECONDS)
                    }
                    return response
                }
                return MockResponse().setResponseCode(404)
            }
        }
        server.start()
    }

    @After
    fun stopServer() {
        server.shutdown()
    }

    @Test
    fun placeOrderSuccess_showsOrderIdAndCount() {
        pointAtServer()
        onView(withId(R.id.network_place_order)).perform(click())
        waitPosts(1)
        waitMatch(R.id.network_status, withText("Success: order ord-1"))
        waitMatch(R.id.network_order_count, withText("Orders on server: 1"))
    }

    @Test
    fun delayedReply_showsTimedOut() {
        postDelayMs.set(3000)
        pointAtServer()
        onView(withId(R.id.network_timeout_ms)).perform(replaceText("1000"), closeSoftKeyboard())
        onView(withId(R.id.network_place_order)).perform(click())
        waitPosts(1, 8_000)
        waitMatch(R.id.network_status, withText("Timed out"), 8_000)
        waitMatch(R.id.network_order_count, withText("Orders on server: 1"), 8_000)
    }

    @Test
    fun retryWithoutKey_sendsTwoPosts() {
        pointAtServer()
        onView(withId(R.id.network_place_order)).perform(click())
        waitPosts(1)
        waitMatch(R.id.network_status, withText("Success: order ord-1"))
        onView(withId(R.id.network_retry)).perform(click())
        waitPosts(2)
        waitMatch(R.id.network_status, withText("Success: order ord-2"))
        waitMatch(R.id.network_order_count, withText("Orders on server: 2"))
        val posts = drainPosts()
        assertEquals(2, posts.size)
        posts.forEach { assertNull(it.getHeader("Idempotency-Key")) }
    }

    @Test
    fun retryWithRequestKey_sendsSameKey() {
        pointAtServer()
        onView(withId(R.id.network_use_request_key)).perform(click())
        onView(withId(R.id.network_place_order)).perform(click())
        waitPosts(1)
        waitMatch(R.id.network_status, withText(containsString("Success: order")))
        onView(withId(R.id.network_retry)).perform(click())
        waitPosts(2)
        waitMatch(R.id.network_status, withText("Success: order ord-1"))
        waitMatch(R.id.network_order_count, withText("Orders on server: 1"))
        val posts = drainPosts()
        assertEquals(2, posts.size)
        val first = posts[0].getHeader("Idempotency-Key")
        val second = posts[1].getHeader("Idempotency-Key")
        assertNotNull(first)
        assertEquals(first, second)
    }

    @Test
    fun droppedReply_showsConnectionDropped() {
        dropReply.set(true)
        pointAtServer()
        onView(withId(R.id.network_place_order)).perform(click())
        waitPosts(1)
        waitMatch(R.id.network_status, withText("Failed: connection dropped"))
        waitMatch(R.id.network_order_count, withText("Orders on server: 1"))
    }

    @Test
    fun refreshCount_showsServerValue() {
        stored.set(4)
        pointAtServer()
        onView(withId(R.id.network_refresh_count)).perform(click())
        waitMatch(R.id.network_order_count, withText("Orders on server: 4"))
    }

    @Test
    fun refreshCount_whenServerDown_showsUnavailable() {
        pointAtServer()
        server.shutdown()
        onView(withId(R.id.network_refresh_count)).perform(click())
        waitMatch(R.id.network_order_count, withText("Orders on server: unavailable"))
    }

    private fun pointAtServer() {
        val url = server.url("/").toString().trimEnd('/')
        onView(withId(R.id.network_base_url)).perform(replaceText(url), closeSoftKeyboard())
    }

    private fun waitPosts(n: Int, timeoutMs: Long = 8_000) {
        val end = SystemClock.uptimeMillis() + timeoutMs
        while (postsSeen.get() < n && SystemClock.uptimeMillis() < end) {
            SystemClock.sleep(50)
        }
        assertEquals("expected $n POST /orders, saw ${postsSeen.get()}", n, postsSeen.get())
    }

    private fun drainPosts(): List<RecordedRequest> {
        val posts = mutableListOf<RecordedRequest>()
        while (true) {
            val req = server.takeRequest(100, TimeUnit.MILLISECONDS) ?: break
            if (req.method == "POST" && (req.path ?: "").startsWith("/orders")) {
                posts.add(req)
            }
        }
        return posts
    }

    private fun waitMatch(id: Int, matcher: Matcher<View>, timeoutMs: Long = 8_000) {
        val end = SystemClock.uptimeMillis() + timeoutMs
        var last: Throwable? = null
        while (SystemClock.uptimeMillis() < end) {
            try {
                onView(withId(id)).check(matches(matcher))
                return
            } catch (t: Throwable) {
                last = t
                SystemClock.sleep(50)
            }
        }
        throw last ?: AssertionError("timed out waiting for view $id")
    }
}
