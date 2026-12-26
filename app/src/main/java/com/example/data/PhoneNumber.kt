package com.example.data

/**
 * The number the way the server gets it: every way to write an Ethiopian number (09, 07, 9, 7, 251, +251, 00251)
 * becomes +251 and nine digits. Spaces and dashes do not matter. Null when it can not be a phone number.
 */
fun phoneNumberOrNull(typed: String): String? {
    val digits = typed.filter(Char::isDigit).removePrefix("00")
    val local = digits.removePrefix("251").removePrefix("0")
    return when {
        local.length == 9 && local[0] in "79" -> "+251$local"
        digits.length !in 9..15 -> null
        typed.trim().startsWith("+") || digits.startsWith("251") -> "+$digits"
        else -> digits
    }
}

/** Our own codes are 12 letters and digits, so spaces and dashes inside them come from copying. Older codes can hold spaces. */
fun redeemCodeOf(typed: String): String {
    val joined = typed.filterNot { it.isWhitespace() || it == '-' }
    return if (joined.length == 12 && joined.all { it.isLetterOrDigit() }) joined.uppercase() else typed.trim()
}

private val PHONE_IN_TEXT = Regex("""(?<![\dA-Za-z])(?:(?:\+|00)?251[ -]?0?|0)?[79](?:[ -]?\d){8}(?![\dA-Za-z])""")
private val CODE_IN_TEXT = Regex("""(?<![0-9A-Za-z])(?=\d*[A-Z])[2-9A-HJ-NP-Z]{12}(?![0-9A-Za-z])""")

/** The phone number in what was copied, which can be the whole message of the bot. */
fun pastedPhone(copied: String): String = PHONE_IN_TEXT.find(copied)?.value ?: copied.firstLine()

/** The code in what was copied, which can be the whole message of the bot. */
fun pastedCode(copied: String): String = CODE_IN_TEXT.find(copied)?.value ?: copied.firstLine()

private fun String.firstLine() = trim().lineSequence().first().trim().take(60)
