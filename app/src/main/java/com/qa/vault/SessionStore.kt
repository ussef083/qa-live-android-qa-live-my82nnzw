package com.qa.vault

import android.content.Context
import android.content.SharedPreferences
import androidx.security.crypto.EncryptedSharedPreferences
import androidx.security.crypto.MasterKey

class SessionStore(context: Context) {
  private val masterKey = MasterKey.Builder(context).setKeyScheme(MasterKey.KeyScheme.AES256_GCM).build()
  private val prefs = EncryptedSharedPreferences.create(context, "vault_session", masterKey, EncryptedSharedPreferences.PrefKeyEncryptionScheme.AES256_SIV, EncryptedSharedPreferences.PrefValueEncryptionScheme.AES256_GCM)
  fun save(token: String) { prefs.edit().putString("token", token).apply() }
  fun token(): String? = prefs.getString("token", null)
  fun clear() { prefs.edit().remove("token").apply() }
}
