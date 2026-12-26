package com.example.ui.tools.math

import java.math.BigDecimal
import java.math.MathContext
import java.util.Locale
import kotlin.math.abs
import kotlin.math.acos
import kotlin.math.asin
import kotlin.math.atan
import kotlin.math.cbrt
import kotlin.math.ceil
import kotlin.math.cos
import kotlin.math.cosh
import kotlin.math.exp
import kotlin.math.floor
import kotlin.math.ln
import kotlin.math.log10
import kotlin.math.pow
import kotlin.math.round
import kotlin.math.sin
import kotlin.math.sinh
import kotlin.math.sqrt
import kotlin.math.tan
import kotlin.math.tanh

/** A typed formula, read once and then worked out for any x. The answer is NaN where it has none, such as 1/0. */
fun interface Formula {
    fun at(x: Double): Double
}

/** Reads "2(3 + 4)", "sin(30)", "3x^2 - √x", "logb(2,8)" and the like. Null when it is not finished or not a formula. */
fun formulaFrom(text: String, inDegrees: Boolean, answer: Double = 0.0): Formula? =
    runCatching { Reader(text.lowercase(Locale.ROOT).filterNot(Char::isWhitespace), inDegrees, answer).readAll() }.getOrNull()

// Functions that take two numbers with a comma between, such as logb(base, value)
private val twoArg = listOf("logb", "root", "ncr", "npr", "gcd", "lcm", "mod")

// Functions of one number. Longer names first, so "sinh" is read before "sin" and "exp" before "e".
private val oneArg = listOf(
    "asin", "acos", "atan", "sinh", "cosh", "tanh", "sin⁻¹", "cos⁻¹", "tan⁻¹",
    "sin", "cos", "tan", "sqrt", "cbrt", "∛", "√", "abs", "exp", "log", "ln", "floor", "ceil", "round"
)

private class Reader(private val text: String, private val inDegrees: Boolean, private val answer: Double) {
    private var at = 0
    private var depth = 0

    fun readAll(): Formula = sum().also { check(at == text.length) }

    private fun take(vararg options: String): String? = options.firstOrNull { text.startsWith(it, at) }?.also { at += it.length }
    private fun take(options: List<String>): String? = take(*options.toTypedArray())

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
            // "2x", "3(4)" and "2π" have no sign between them; a comma or a bracket ends this product
            if (sign == null && (at >= text.length || text[at] in "+-−),")) break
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

        take(twoArg)?.let { word ->
            take("(") ?: check(false)
            val first = sum()
            take(",") ?: check(false)
            val second = sum()
            take(")") // the last bracket may be left out
            return Formula { applyTwo(word, first.at(it), second.at(it)) }
        }

        val word = checkNotNull(take(oneArg + listOf("ans", "pi", "π", "e", "x")))
        return when (word) {
            "x" -> Formula { it }
            "e" -> Formula { Math.E }
            "pi", "π" -> Formula { Math.PI }
            "ans" -> answer.let { last -> Formula { last } }
            else -> {
                var of = if (text.startsWith("(", at)) value() else power() // "sin x", "√9"
                val hadBrackets = text[at - 1] == ')'
                // "sin 2x" is the sine of 2x, but "√4x" is x times the root of 4
                if (!hadBrackets && word != "sqrt" && word != "√" && word != "∛" && word != "cbrt") while (at < text.length && (text[at].isDigit() || text[at] in ".xπ" || text.startsWith("pi", at) || text[at] == 'e')) {
                    val a = of
                    val b = power()
                    of = Formula { a.at(it) * b.at(it) }
                }
                Formula { applyOne(word, of.at(it)) }
            }
        }
    }

    private fun applyOne(word: String, value: Double): Double {
        val angle = if (inDegrees) Math.toRadians(value) else value
        fun back(radians: Double) = if (inDegrees) Math.toDegrees(radians) else radians
        return when (word) {
            "sin" -> clean(sin(angle))
            "cos" -> clean(cos(angle))
            "tan" -> clean(cos(angle)).let { if (it == 0.0) Double.NaN else clean(sin(angle)) / it }
            "asin", "sin⁻¹" -> back(asin(value))
            "acos", "cos⁻¹" -> back(acos(value))
            "atan", "tan⁻¹" -> back(atan(value))
            "sinh" -> sinh(value)
            "cosh" -> cosh(value)
            "tanh" -> tanh(value)
            "exp" -> exp(value)
            "sqrt", "√" -> sqrt(value)
            "cbrt", "∛" -> cbrt(value)
            "abs" -> abs(value)
            "floor" -> floor(value)
            "ceil" -> ceil(value)
            "round" -> round(value)
            "log" -> if (value > 0) log10(value) else Double.NaN
            else -> if (value > 0) ln(value) else Double.NaN
        }
    }

    private fun applyTwo(word: String, first: Double, second: Double): Double = when (word) {
        "logb" -> if (first > 0 && first != 1.0 && second > 0) ln(second) / ln(first) else Double.NaN // log of [second] to base [first]
        "root" -> nthRoot(first, second) // the [first]th root of [second]
        "ncr" -> combinations(first, second)
        "npr" -> permutations(first, second)
        "gcd" -> wholeStep(first, second) { a, b -> gcd(a, b).toDouble() }
        "lcm" -> wholeStep(first, second) { a, b -> if (a == 0L || b == 0L) 0.0 else abs(a / gcd(a, b) * b).toDouble() }
        "mod" -> if (second == 0.0) Double.NaN else first - second * floor(first / second)
        else -> Double.NaN
    }

    /** The [n]th root of [value], real where it exists: the cube root of −8 is −2. */
    private fun nthRoot(n: Double, value: Double): Double = when {
        n == 0.0 -> Double.NaN
        value >= 0 -> value.pow(1 / n)
        n % 2.0 == 1.0 -> -(-value).pow(1 / n) // an odd root of a negative number is real
        else -> Double.NaN
    }

    private fun combinations(n: Double, r: Double): Double {
        if (!whole(n) || !whole(r) || r < 0 || r > n) return Double.NaN
        val take = minOf(r, n - r).toInt()
        var result = 1.0
        for (i in 0 until take) result = result * (n - i) / (i + 1)
        return round(result)
    }

    private fun permutations(n: Double, r: Double): Double {
        if (!whole(n) || !whole(r) || r < 0 || r > n) return Double.NaN
        var result = 1.0
        for (i in 0 until r.toInt()) result *= (n - i)
        return result
    }

    private inline fun wholeStep(a: Double, b: Double, step: (Long, Long) -> Double): Double =
        if (whole(a) && whole(b)) step(a.toLong(), b.toLong()) else Double.NaN

    private fun gcd(a: Long, b: Long): Long = if (b == 0L) abs(a) else gcd(b, a % b)

    private fun whole(value: Double) = value.isFinite() && value % 1.0 == 0.0 && abs(value) < 1e15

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
