package com.example

import android.app.Application
import androidx.compose.ui.test.assertTextContains
import androidx.compose.ui.test.assertTextEquals
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.performClick
import androidx.compose.ui.test.performScrollTo
import androidx.compose.ui.test.performTextReplacement
import androidx.compose.ui.test.performTouchInput
import androidx.compose.ui.test.click
import androidx.test.core.app.ApplicationProvider
import com.example.ui.screens.MathScreen
import com.example.ui.theme.MyApplicationTheme
import com.example.ui.tools.math.convert
import com.example.ui.tools.math.formulaFrom
import com.example.ui.tools.math.numberText
import com.example.ui.tools.math.unitKinds
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [36], qualifiers = "w360dp-h740dp-xhdpi")
class MathToolsTest {
  @get:Rule(order = -1) val viewModels = CloseViewModels()

  @get:Rule val rule = createComposeRule()

  private fun viewModel() = studyViewModel(ApplicationProvider.getApplicationContext<Application>())

  @Test
  fun formulasAreWorkedOutLikeInTheSchoolBooks() {
    val answers = mapOf(
      "2+3×4" to "14", "(2+3)*4" to "20", "-2^2" to "−4", "2^3^2" to "512", "2^-1" to "0.5", "10÷4" to "2.5", "8/2/2" to "2", "10-3-2" to "5",
      "2(3+4)" to "14", "2π" to "6.283185307", "3!" to "6", "5!÷3!" to "20", "50%" to "0.5", "200×10%" to "20", "√(16)" to "4", "√9+1" to "4", "2√9" to "6",
      "sin(30)" to "0.5", "cos(90)" to "0", "sin(180)" to "0", "tan(45)" to "1", "sin⁻¹(0.5)" to "30", "cos⁻¹(0)" to "90", "log(1000)" to "3", "ln(e)" to "1", "e^0" to "1",
      "0.1+0.2" to "0.3", "1/3" to "0.3333333333", "2^40" to "1.09951163 × 10^12", "1/10^9" to "1 × 10^−9", "sin(30" to "0.5", "2²+3³" to "31", "−5+2" to "−3", "6÷2(1+2)" to "9", "abs(-3)" to "3"
    )
    for ((typed, answer) in answers) assertEquals(typed, answer, numberText(formulaFrom(typed, inDegrees = true)!!.at(0.0)))
    // The advanced functions the 2nd layer reaches
    val more = mapOf(
      "sinh(0)" to "0", "cosh(0)" to "1", "tanh(0)" to "0", "exp(1)" to "2.718281828",
      "logb(2,8)" to "3", "root(2,9)" to "3", "ncr(5,2)" to "10", "npr(5,2)" to "20",
      "gcd(12,18)" to "6", "lcm(4,6)" to "12", "mod(17,5)" to "2", "∛(27)" to "3", "cbrt(-8)" to "−2",
      "floor(2.7)" to "2", "ceil(2.1)" to "3", "round(2.6)" to "3", "round(2.4)" to "2"
    )
    for ((typed, answer) in more) assertEquals(typed, answer, numberText(formulaFrom(typed, inDegrees = true)!!.at(0.0)))
    assertEquals("1", numberText(formulaFrom("sin(π÷2)", inDegrees = false)!!.at(0.0)))
    assertEquals("12", numberText(formulaFrom("Ans+2", inDegrees = true, answer = 10.0)!!.at(0.0)))
    assertEquals(11.0, formulaFrom("3x^2 - 1", inDegrees = false)!!.at(2.0), 1e-12)
    for (none in listOf("1/0", "√(-4)", "tan(90)", "ln(0)", "log(-1)", "(-3)!", "2.5!", "0/0", "ncr(5,7)", "logb(1,8)", "mod(5,0)", "root(0,4)")) assertTrue(none, formulaFrom(none, inDegrees = true)!!.at(0.0).isNaN())
    for (wrong in listOf("", "2+", "×3", "2..3", "sin", ")", "2)", "hello", "()", "^2", "(".repeat(5000))) assertNull(wrong, formulaFrom(wrong, inDegrees = true))
  }

  @Test
  fun unitsAreConverted() {
    fun check(kind: String, from: String, to: String, value: Double, answer: String) {
      val units = unitKinds.first { it.id == kind }.units
      assertEquals("$from $to", answer, numberText(convert(value, units.first { it.symbol == from }, units.first { it.symbol == to })))
    }
    check("length", "km", "mi", 1.609344, "1")
    check("length", "in", "cm", 1.0, "2.54")
    check("temperature", "°C", "°F", 100.0, "212")
    check("temperature", "°F", "°C", -40.0, "−40")
    check("temperature", "K", "°C", 0.0, "−273.15")
    check("speed", "km/h", "m/s", 36.0, "10")
    check("mass", "quintal", "kg", 2.0, "200")
    check("energy", "kWh", "kJ", 1.0, "3600")
    check("angle", "°", "rad", 180.0, "3.141592654")
    check("angle", "turn", "°", 1.0, "360")
    check("data", "GB", "MB", 1.0, "1000")
    check("data", "KB", "byte", 1.0, "1000")
    check("data", "byte", "bit", 1.0, "8")
    check("power", "kW", "W", 2.0, "2000")
    check("force", "kgf", "N", 1.0, "9.80665")
    check("frequency", "kHz", "Hz", 2.0, "2000")
    check("fuel", "mpg", "km/L", 1.0, "0.425143707")
  }

  @Test
  fun theCalculatorGoesOnWithItsAnswer() {
    val viewModel = viewModel()
    rule.setContent { MyApplicationTheme { MathScreen(viewModel) {} } }
    fun press(vararg keys: String) = keys.forEach { rule.onNodeWithTag("key_$it").performScrollTo().performClick() }
    press("sin", "3", "0", ")", "+", "2", "=")
    rule.onNodeWithTag("calc_result").assertTextEquals("= 2.5")
    press("×", "4")
    rule.onNodeWithTag("calc_typed").assertTextEquals("Ans×4")
    rule.onNodeWithTag("calc_result").assertTextEquals("= 10")
    press("=", "7")
    rule.onNodeWithTag("calc_typed").assertTextEquals("7")
    press("√", "⌫")
    rule.onNodeWithTag("calc_typed").assertTextEquals("7")
    press("÷", "0")
    rule.onNodeWithTag("calc_result").assertTextEquals("No answer")
    press("C")
    rule.onNodeWithTag("calc_typed").assertTextEquals("0")
  }

  @Test
  fun aGraphCanBeReadAndAWrongFormulaIsExplained() {
    val viewModel = viewModel()
    rule.setContent { MyApplicationTheme { MathScreen(viewModel) {} } }
    rule.onNodeWithTag("math_graph").performClick()
    rule.onNodeWithTag("graph_page").performTouchInput { click(center) }
    rule.waitForIdle()
    rule.onNodeWithTag("graph_values", useUnmergedTree = true).assertExists()
    rule.onNodeWithTag("graph_formula_0").performScrollTo().performTextReplacement("2x +")
    rule.onNodeWithTag("graph_problem_0").assertTextContains("Example", substring = true)
    rule.onNodeWithTag("graph_add").performScrollTo().performClick()
    rule.onNodeWithTag("graph_formula_1").assertExists()
  }

  @Test
  fun aNumberIsShownInEveryOtherUnit() {
    val viewModel = viewModel()
    rule.setContent { MyApplicationTheme { MathScreen(viewModel) {} } }
    rule.onNodeWithTag("math_units").performClick()
    rule.onNodeWithTag("units_value").performTextReplacement("2,5")
    rule.onNodeWithTag("result_cm").assertTextEquals("250")
    rule.onNodeWithTag("units_temperature").performScrollTo().performClick()
    rule.onNodeWithTag("result_K").assertTextEquals("275.65")
  }

  @Test
  fun everyPartOfTheToolKeepsWhatWasTyped() {
    val viewModel = viewModel()
    rule.setContent { MyApplicationTheme { MathScreen(viewModel) {} } }
    rule.onNodeWithTag("key_7").performScrollTo().performClick()
    rule.onNodeWithTag("math_units").performScrollTo().performClick()
    rule.onNodeWithTag("units_value").performTextReplacement("4")
    rule.onNodeWithTag("math_calc").performClick()
    rule.onNodeWithTag("calc_typed").assertTextEquals("7")
    rule.onNodeWithTag("math_units").performClick()
    rule.onNodeWithTag("result_cm").assertTextEquals("400")
  }

  @Test
  fun theCalculatorReachesAdvancedKeysAndRemembers() {
    val viewModel = viewModel()
    rule.setContent { MyApplicationTheme { MathScreen(viewModel) {} } }
    fun press(vararg keys: String) = keys.forEach { rule.onNodeWithTag("key_$it").performScrollTo().performClick() }
    // The 2nd layer brings the comma and combinations within reach
    rule.onNodeWithTag("calc_second").performScrollTo().performClick()
    press("nCr", "5", ",", "2", ")", "=")
    rule.onNodeWithTag("calc_result").assertTextEquals("= 10")
    // The sum is remembered, and tapping it brings the answer back to carry on
    rule.onNodeWithTag("history_0").performScrollTo().performClick()
    rule.onNodeWithTag("calc_typed").assertTextEquals("Ans")
    rule.onNodeWithTag("calc_result").assertTextEquals("= 10")
  }
}
