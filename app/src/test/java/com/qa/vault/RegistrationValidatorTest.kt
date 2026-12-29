package com.qa.vault

import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class RegistrationValidatorTest {
  @Test fun acceptsValidRegistration() {
    assertTrue(RegistrationValidator.validate("user@example.com", "Vault1234", "Vault1234"))
  }

  @Test fun acceptsValidEmailFormats() {
    assertTrue(RegistrationValidator.isValidEmail("first.last+tag@sub.example.co"))
  }

  @Test fun rejectsMalformedEmail() {
    assertFalse(RegistrationValidator.isValidEmail(""))
    assertFalse(RegistrationValidator.isValidEmail("plainaddress"))
    assertFalse(RegistrationValidator.isValidEmail("user@"))
    assertFalse(RegistrationValidator.isValidEmail("@example.com"))
    assertFalse(RegistrationValidator.isValidEmail("user@example"))
    assertFalse(RegistrationValidator.isValidEmail("user name@example.com"))
    assertFalse(RegistrationValidator.validate("bad-email", "Vault1234", "Vault1234"))
  }

  @Test fun rejectsWeakPassword() {
    assertFalse(RegistrationValidator.validate("user@example.com", "short1", "short1"))
    assertFalse(RegistrationValidator.validate("user@example.com", "onlyletters", "onlyletters"))
    assertFalse(RegistrationValidator.validate("user@example.com", "12345678", "12345678"))
  }

  @Test fun rejectsMismatchedConfirmation() {
    assertFalse(RegistrationValidator.validate("user@example.com", "Vault1234", "Vault12345"))
  }

  @Test fun rejectsEmptyInputs() {
    assertFalse(RegistrationValidator.validate("", "", ""))
  }
}
