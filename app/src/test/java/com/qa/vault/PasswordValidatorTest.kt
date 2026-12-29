package com.qa.vault

import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class PasswordValidatorTest {
  @Test fun acceptsStrongPassword() { assertTrue(PasswordValidator.isStrong("Vault1234")) }
  @Test fun rejectsShortOrDigitlessPassword() { assertFalse(PasswordValidator.isStrong("short")); assertFalse(PasswordValidator.isStrong("onlyletters")) }
}
