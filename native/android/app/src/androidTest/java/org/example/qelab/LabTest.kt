package org.example.qelab
import androidx.test.ext.junit.rules.ActivityScenarioRule
import androidx.test.ext.junit.runners.AndroidJUnit4
import androidx.test.espresso.Espresso.onView
import androidx.test.espresso.action.ViewActions.*
import androidx.test.espresso.assertion.ViewAssertions.matches
import androidx.test.espresso.matcher.ViewMatchers.*
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
@RunWith(AndroidJUnit4::class)
class LabTest {
 @get:Rule val activity = ActivityScenarioRule(MainActivity::class.java)
 private fun login() { onView(withId(R.id.username)).perform(typeText("student"),closeSoftKeyboard()); onView(withId(R.id.password)).perform(typeText("demo"),closeSoftKeyboard()); onView(withId(R.id.sign_in)).perform(click()) }
 @Test fun validLogin() { login(); onView(withId(R.id.status)).check(matches(withText("Home"))) }
 @Test fun offlineFixture() { login(); onView(withId(R.id.offline)).perform(click()); onView(withId(R.id.load)).perform(click()); onView(withId(R.id.status)).check(matches(withText("Unavailable"))) }
 @Test fun savedState() { login(); onView(withId(R.id.save)).perform(click()); onView(withId(R.id.offer)).perform(click()); onView(withId(R.id.status)).check(matches(withText("Saved"))) }
}
