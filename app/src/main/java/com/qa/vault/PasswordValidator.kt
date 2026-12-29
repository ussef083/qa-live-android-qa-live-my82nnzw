package com.qa.vault

object PasswordValidator {
  fun isStrong(password: String): Boolean =
    password.length >= 8 && password.any { it.isDigit() } && password.any { it.isLetter() }
}
