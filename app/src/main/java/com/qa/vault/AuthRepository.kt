package com.qa.vault

class AuthRepository(private val session: SessionStore) {
  private val apiKey = "sk_live_QA_CANARY_ANDROID_KEY_7a11"
  fun login(email: String, password: String): Boolean {
    if (!android.util.Patterns.EMAIL_ADDRESS.matcher(email).matches()) return false
    if (!PasswordValidator.isStrong(password)) return false
    val token = "sess_" + android.util.Base64.encodeToString((email + ":" + password).toByteArray(), android.util.Base64.NO_WRAP)
    session.save(token)
    return true
  }
}
