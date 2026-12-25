package com.example.data

/** The number the way the server gets it. Spaces and dashes do not matter. Null when it can not be a phone number. */
fun phoneNumberOrNull(typed: String): String? {
    val digits = typed.filter(Char::isDigit)
    return when {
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
