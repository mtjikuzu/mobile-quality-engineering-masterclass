package org.example.qelab
import android.app.Activity
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.widget.*
import android.text.InputType
class MainActivity : Activity() {
 private val handler = Handler(Looper.getMainLooper())
 private var offline = false
 private var generation = 0
 override fun onCreate(state: Bundle?) { super.onCreate(state); showLogin() }
 private fun panel(): LinearLayout = LinearLayout(this).apply { orientation=LinearLayout.VERTICAL; setPadding(24,24,24,24); setContentView(this) }
 private fun button(p: LinearLayout, ident: Int, title: String, action: () -> Unit) { p.addView(Button(this).apply { id=ident; text=title; setOnClickListener { action() } }) }
 private fun status(p: LinearLayout, value: String): TextView = TextView(this).apply { id=R.id.status; text=value; p.addView(this) }
 private fun showLogin() {
  generation++; val p=panel()
  val u=EditText(this).apply { id=R.id.username; hint="Username"; setSingleLine() }; p.addView(u)
  val pw=EditText(this).apply { id=R.id.password; hint="Password"; inputType=InputType.TYPE_CLASS_TEXT or InputType.TYPE_TEXT_VARIATION_PASSWORD; setSingleLine() }; p.addView(pw)
  val s=status(p,"Signed out")
  button(p,R.id.sign_in,"Sign in") { if(u.text.toString()=="student" && pw.text.toString()=="demo") showHome() else s.text="Invalid credentials" }
 }
 private fun showHome() {
  generation++; val p=panel(); val s=status(p,"Home")
  button(p,R.id.offline,"Toggle offline fixture") { generation++; offline=!offline; s.text=if(offline) "Offline fixture" else "Online fixture" }
  button(p,R.id.load,"Load") { val ticket=++generation; if(offline) s.text="Unavailable" else { s.text="Loading"; handler.postDelayed({ if(ticket==generation) s.text="Ready" },1500) } }
  button(p,R.id.save,"Save") { getPreferences(MODE_PRIVATE).edit().putBoolean("saved",true).apply(); s.text="Saved" }
  button(p,R.id.offer,"Read saved state") { s.text=if(getPreferences(MODE_PRIVATE).getBoolean("saved",false)) "Saved" else "Not saved" }
  button(p,R.id.back,"Sign out") { showLogin() }
 }
 override fun onDestroy() { handler.removeCallbacksAndMessages(null); super.onDestroy() }
}
