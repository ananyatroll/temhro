package com.example.ui.tools.math

import java.math.BigDecimal
import java.math.MathContext
import java.util.Locale
import kotlin.math.abs
import kotlin.math.acos
import kotlin.math.asin
import kotlin.math.atan
import kotlin.math.cos
import kotlin.math.ln
import kotlin.math.log10
import kotlin.math.pow
import kotlin.math.sin
import kotlin.math.sqrt

/** A typed formula, read once and then worked out for any x. The answer is NaN where it has none, such as 1/0. */
fun interface Formula {
    fun at(x: Double): Double
}

/** Reads "2(3 + 4)", "sin(30)", "3x^2 - √x" and the like. Null when it is not finished or not a formula. */
fun formulaFrom(text: String, inDegrees: Boolean, answer: Double = 0.0): Formula? =
    runCatching { Reader(text.lowercase(Locale.ROOT).filterNot(Char::isWhitespace), inDegrees, answer).readAll() }.getOrNull()

private class Reader(private val text: String, private val inDegrees: Boolean, private val answer: Double) {
    private var at = 0
    private var depth = 0

    fun readAll(): Formula = sum().also { check(at == text.length) }

    private fun take(vararg options: String): String? = options.firstOrNull { text.startsWith(it, at) }?.also { at += it.length }

    private fun sum(): Formula {
        check(++depth < 200) // a very long row of brackets must not crash the app
        var left = product()
        while (true) {
            val sign = take("+", "-", "−") ?: break
            val a = left
            val b = product()
            left = if (sign == "+") Formula { a.at(it) + b.at(it) } else Formula { a.at(it) - b.at(it) }
        }
        depth--
        return left
    }

    private fun product(): Formula {
        var left = signed()
        while (true) {
            val sign = take("*", "×", "·", "/", "÷")
            // "2x", "3(4)" and "2π" have no sign between them
            if (sign == null && (at >= text.length || text[at] in "+-−)" )) break
            val a = left
            val b = if (sign == null) power() else signed()
            left = if (sign == "/" || sign == "÷") Formula { x -> b.at(x).let { if (it == 0.0) Double.NaN else a.at(x) / it } } else Formula { a.at(it) * b.at(it) }
        }
        return left
    }

    /** -2^2 is -4, as in the school books. */
    private fun signed(): Formula {
        check(++depth < 200)
        val result = when (take("-", "−", "+")) {
            null -> power()
            "+" -> signed()
            else -> signed().let { inner -> Formula { -inner.at(it) } }
        }
        depth--
        return result
    }

    private fun power(): Formula {
        var base = value()
        while (true) {
            val b = base
            base = when (take("!", "%", "²", "³")) {
                "!" -> Formula { factorial(b.at(it)) }
                "%" -> Formula { b.at(it) / 100 }
                "²" -> Formula { b.at(it).pow(2) }
                "³" -> Formula { b.at(it).pow(3) }
                else -> break
            }
        }
        if (take("^") == null) return base
        val b = base
        val exponent = signed()
        return Formula { b.at(it).pow(exponent.at(it)) }
    }

    private fun value(): Formula {
        val start = at
        while (at < text.length && (text[at].isDigit() || text[at] == '.')) at++
        if (at > start) return text.substring(start, at).toDouble().let { number -> Formula { number } }
        if (take("(") != null) return sum().also { take(")") ?: check(at == text.length) } // the last bracket may be left out
        val word = checkNotNull(take("asin", "acos", "atan", "sin⁻¹", "cos⁻¹", "tan⁻¹", "sin", "cos", "tan", "sqrt", "√", "abs", "log", "ln", "ans", "pi", "π", "e", "x"))
        return when (word) {
            "x" -> Formula { it }
            "e" -> Formula { Math.E }
            "pi", "π" -> Formula { Math.PI }
            "ans" -> answer.let { last -> Formula { last } }
            else -> {
                var of = if (text.startsWith("(", at)) value() else power() // "sin x", "√9"
                val hadBrackets = text[at - 1] == ')'
                // "sin 2x" is the sine of 2x, but "√4x" is x times the root of 4
                if (!hadBrackets && word != "sqrt" && word != "√") while (at < text.length && (text[at].isDigit() || text[at] in ".xπ" || text.startsWith("pi", at) || text[at] == 'e')) {
                    val a = of
                    val b = power()
                    of = Formula { a.at(it) * b.at(it) }
                }
                Formula { apply(word, of.at(it)) }
            }
        }
    }

    private fun apply(word: String, value: Double): Double {
        val angle = if (inDegrees) Math.toRadians(value) else value
        fun back(radians: Double) = if (inDegrees) Math.toDegrees(radians) else radians
        return when (word) {
            "sin" -> clean(sin(angle))
            "cos" -> clean(cos(angle))
            "tan" -> clean(cos(angle)).let { if (it == 0.0) Double.NaN else clean(sin(angle)) / it }
            "asin", "sin⁻¹" -> back(asin(value))
            "acos", "cos⁻¹" -> back(acos(value))
            "atan", "tan⁻¹" -> back(atan(value))
            "sqrt", "√" -> sqrt(value)
            "abs" -> abs(value)
            "log" -> if (value > 0) log10(value) else Double.NaN
            else -> if (value > 0) ln(value) else Double.NaN
        }
    }

    /** sin(180°) is 0 and not 0.00000000000000012. */
    private fun clean(value: Double) = if (abs(value) < 1e-15) 0.0 else value

    private fun factorial(value: Double): Double =
        if (value < 0 || value > 170 || value % 1.0 != 0.0) Double.NaN else (2..value.toInt()).fold(1.0) { all, n -> all * n }
}

/** Ten digits, without the crumbs that computers leave behind: 0.1 + 0.2 is 0.3. */
fun numberText(value: Double): String {
    if (value == 0.0) return "0"
    if (!value.isFinite()) return "–" // too big to write down
    val rounded = BigDecimal(value).round(MathContext(10)).stripTrailingZeros()
    if (abs(value) in 1e-6..<1e12) return rounded.toPlainString().replace("-", "−")
    val (digits, power) = String.format(Locale.US, "%.8e", value).split("e")
    return "${digits.trimEnd('0').trimEnd('.')} × 10^${power.toInt()}".replace("-", "−")
}
