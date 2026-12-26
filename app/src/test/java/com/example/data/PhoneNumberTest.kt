package com.example.data

import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Test

class PhoneNumberTest {
  @Test
  fun everyUsualWayToWriteANumberIsRead() {
    listOf("+251912345678", "251912345678", "+251 912-345-678", "00251912345678", "+2510912345678", "0912345678", "09 12 34 56 78", "912345678")
      .forEach { assertEquals(it, "+251912345678", phoneNumberOrNull(it)) }
    listOf("0712345678", "251712345678", "+251 7 12 34 56 78", "712345678").forEach { assertEquals(it, "+251712345678", phoneNumberOrNull(it)) }
    assertEquals("+14155550123", phoneNumberOrNull("+1 415 555 0123"))
    listOf("", "abc", "0912", "251").forEach { assertNull(it, phoneNumberOrNull(it)) }
  }

  @Test
  fun pastingTheWholeMessageOfTheBotFillsTheRightField() {
    val message = "Phone Number:\n251911111111\n\nRedeem Code:\nABCD2345EFGH\n\n1. Tap a button"
    assertEquals("251911111111", pastedPhone(message))
    assertEquals("ABCD2345EFGH", pastedCode(message))
    listOf("0912345678", "+251 912 345 678", "0712345678", " 251911111111 ").forEach { assertEquals(it.trim(), pastedPhone(it)) }
    assertEquals("ABCD2345EFGH", pastedCode(" ABCD2345EFGH\n"))
    // What is not recognised is shown as it is, so the student sees what was copied
    assertEquals("old code 7", pastedCode("old code 7"))
    assertEquals("hello", pastedPhone("hello\nthere"))
  }

  @Test
  fun codesMayBeTypedInPieces() {
    assertEquals("ABCD1234EFGH", redeemCodeOf(" abcd-1234 efgh "))
    assertEquals("short", redeemCodeOf(" short "))
  }
}
