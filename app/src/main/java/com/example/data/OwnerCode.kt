package com.example.data

import java.security.MessageDigest

/** A code the owner of the app writes as the student's name to open every package. Only its hash is here, so the code cannot be read in the app. */
object OwnerCode {
    private const val HASH = "63471ec1c61699a6428972a54266c4e826400a7714d57a676cb4f2bd1f085e69"

    /** Big or small letters and spaces do not matter. */
    fun matches(name: String): Boolean = hashOf(name) == HASH

    internal fun hashOf(name: String): String =
        MessageDigest.getInstance("SHA-256")
            .digest("temhiro:${name.filterNot(Char::isWhitespace).uppercase(java.util.Locale.ROOT)}".toByteArray())
            .joinToString("") { "%02x".format(java.util.Locale.ROOT, it) }

    /** The name to greet with: the first word, without the rest of the code. */
    fun nameIn(code: String): String = code.trim().takeWhile(Char::isLetter).lowercase().replaceFirstChar(Char::uppercase)
}
