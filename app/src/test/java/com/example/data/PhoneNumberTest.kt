package com.example.data

import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Test

class PhoneNumberTest {
  @Test
  fun everyUsualWayToWriteANumberIsRead() {
    listOf("+251912345678", "251912345678", "+251 912-345-678").forEach { assertEquals(it, "+251912345678", phoneNumberOrNull(it)) }
    listOf("0912345678", "09 12 34 56 78").forEach { assertEquals(it, "0912345678", phoneNumberOrNull(it)) }
    listOf("", "abc", "0912").forEach { assertNull(it, phoneNumberOrNull(it)) }
  }

  @Test
  fun codesMayBeTypedInPieces() {
    assertEquals("ABCD1234EFGH", redeemCodeOf(" abcd-1234 efgh "))
    assertEquals("short", redeemCodeOf(" short "))
  }
}
