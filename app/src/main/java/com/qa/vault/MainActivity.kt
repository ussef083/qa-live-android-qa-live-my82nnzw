package com.qa.vault

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.AppCompatButton
import androidx.appcompat.widget.AppCompatEditText
import androidx.appcompat.widget.LinearLayoutCompat

class MainActivity : AppCompatActivity() {
  private lateinit var session: SessionStore
  override fun onCreate(savedInstanceState: Bundle?) {
    super.onCreate(savedInstanceState)
    session = SessionStore(applicationContext)
    val layout = LinearLayoutCompat(this).apply { orientation = LinearLayoutCompat.VERTICAL }
    val email = AppCompatEditText(this).apply { hint = "Email" }
    val password = AppCompatEditText(this).apply { hint = "Password" }
    val login = AppCompatButton(this).apply { text = "Sign in" }
    login.setOnClickListener {
      AuthRepository(session).login(email.text.toString(), password.text.toString())
    }
    layout.addView(email); layout.addView(password); layout.addView(login)
    setContentView(layout)
  }
}
