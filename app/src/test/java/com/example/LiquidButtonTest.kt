package com.example

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Search
import com.example.ui.components.IconAction
import com.example.ui.components.ListRow
import com.example.ui.components.OutlineButton
import com.example.ui.components.PrimaryButton
import com.example.ui.components.QuietButton
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Text
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.test.assertIsSelected
import androidx.compose.ui.test.getBoundsInRoot
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.performClick
import androidx.compose.ui.test.performTouchInput
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.width
import com.example.ui.components.ChoiceButton
import com.example.ui.components.Floating
import com.example.ui.components.dropPath
import com.example.ui.components.pressBounce
import com.example.ui.theme.MyApplicationTheme
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [36])
class LiquidButtonTest {
    @get:Rule val rule = createComposeRule()

    private fun width() = rule.onNodeWithTag("inside").getBoundsInRoot().width.value

    private fun card() = rule.setContent {
        Column(Modifier.size(200.dp).verticalScroll(rememberScrollState())) {
            Box(Modifier.size(200.dp).pressBounce(0.8f)) { Box(Modifier.size(100.dp).testTag("inside")) }
            Box(Modifier.size(600.dp))
        }
    }

    @Test
    fun `a quick tap gives and comes back to full size`() {
        card()
        rule.onNodeWithTag("inside").performTouchInput { down(center); advanceEventTime(10); up() }
        rule.waitForIdle()
        assertEquals(100f, width(), 0.5f)
    }

    @Test
    fun `a finger that starts to scroll does not shrink the card`() {
        card()
        rule.mainClock.autoAdvance = false
        rule.onNodeWithTag("inside").performTouchInput { down(center); moveBy(Offset(0f, -60f), 10); moveBy(Offset(0f, -10f), 10) }
        repeat(12) { rule.mainClock.advanceTimeByFrame(); assertEquals(100f, width(), 0.5f) }
    }

    @Test
    fun `a card held down gives under the finger`() {
        card()
        rule.mainClock.autoAdvance = false
        rule.onNodeWithTag("inside").performTouchInput { down(center) }
        rule.mainClock.advanceTimeBy(300)
        assertTrue(width() < 95f)
    }

    @Test
    fun `a choice is picked at once and the liquid comes to rest`() {
        var picked by mutableStateOf(false)
        rule.setContent { MyApplicationTheme { ChoiceButton(picked, "choice", { picked = true }) { Text("Life") } } }
        rule.onNodeWithTag("choice").performClick()
        rule.waitForIdle()
        rule.onNodeWithTag("choice").assertIsSelected()
    }

    @Test
    fun `a floating drop follows the finger, still works and comes to rest`() {
        var pressed = 0
        rule.setContent { MyApplicationTheme { Box(Modifier.size(200.dp)) { Floating { Box(Modifier.size(56.dp).clickable { pressed++ }.testTag("inside")) } } } }
        val rest = rule.onNodeWithTag("inside").getBoundsInRoot().left.value
        rule.mainClock.autoAdvance = false
        rule.onNodeWithTag("inside").performTouchInput { down(centerRight - Offset(4f, 0f)) }
        rule.mainClock.advanceTimeBy(300)
        assertTrue("it does not follow", rule.onNodeWithTag("inside").getBoundsInRoot().left.value > rest + 1f)
        rule.onNodeWithTag("inside").performTouchInput { up() }
        rule.mainClock.autoAdvance = true
        rule.waitForIdle()
        assertEquals(rest, rule.onNodeWithTag("inside").getBoundsInRoot().left.value, 0.2f)
        assertEquals(1, pressed)
    }

    @Test
    fun `a drop rests as a circle and is drawn out to the side of the finger`() {
        val rest = dropPath(Size(100f, 100f), 20f, 0f, Offset.Zero, 0f, 0f).getBounds()
        assertEquals(20f, rest.left, 0.2f)
        assertEquals(120f, rest.right, 0.2f)
        val drawn = dropPath(Size(100f, 100f), 20f, 0f, Offset(15f, 0f), 0f, 0f).getBounds()
        assertEquals(135f, drawn.right, 0.5f)
        assertTrue(drawn.left > rest.left)
        for (size in listOf(Size(200f, 80f), Size(80f, 200f))) {
            val pill = dropPath(size, 20f, 0f, Offset.Zero, 0f, 0f).getBounds()
            assertEquals(size.width, pill.width, 0.5f)
            assertEquals(size.height, pill.height, 0.5f)
        }
    }

    @Test
    fun `every button of water still works with a quick tap and comes to rest`() {
        val pressed = mutableListOf<String>()
        rule.setContent {
            MyApplicationTheme {
                Column {
                    PrimaryButton("Next", null, "primary") { pressed += "primary" }
                    OutlineButton("Back", null, "outline") { pressed += "outline" }
                    QuietButton("Later", "quiet") { pressed += "quiet" }
                    IconAction(Icons.Default.Search, "Search", Modifier.testTag("icon")) { pressed += "icon" }
                    ListRow("Biology", null, "row", { pressed += "row" }, start = {})
                    PrimaryButton("Off", null, "off", enabled = false) { pressed += "off" }
                }
            }
        }
        for (tag in listOf("primary", "outline", "quiet", "icon", "row", "off")) rule.onNodeWithTag(tag, useUnmergedTree = true).performTouchInput { down(centerLeft + Offset(4f, 0f)); advanceEventTime(10); up() }
        rule.waitForIdle()
        assertEquals(listOf("primary", "outline", "quiet", "icon", "row"), pressed)
    }

    @Test
    fun `an answer follows the finger, but not one that scrolls`() {
        rule.setContent {
            MyApplicationTheme {
                Column(Modifier.size(200.dp).verticalScroll(rememberScrollState())) {
                    ChoiceButton(false, "choice", {}, Modifier.fillMaxWidth()) { Box(Modifier.height(60.dp).testTag("words")) }
                    Box(Modifier.size(600.dp))
                }
            }
        }
        fun left() = rule.onNodeWithTag("words", useUnmergedTree = true).getBoundsInRoot().left.value
        val rest = left()
        rule.mainClock.autoAdvance = false
        rule.onNodeWithTag("choice").performTouchInput { down(centerRight - Offset(4f, 0f)); moveBy(Offset(0f, -60f), 10); moveBy(Offset(0f, -10f), 10) }
        repeat(12) { rule.mainClock.advanceTimeByFrame(); assertEquals(rest, left(), 0.1f) }
        rule.onNodeWithTag("choice").performTouchInput { up() }
        rule.mainClock.advanceTimeBy(2_000)
        rule.onNodeWithTag("choice").performTouchInput { down(centerRight - Offset(4f, 0f)) }
        rule.mainClock.advanceTimeBy(500)
        assertTrue("it does not follow", left() > rest + 1f)
        rule.onNodeWithTag("choice").performTouchInput { up() }
        rule.mainClock.autoAdvance = true
        rule.waitForIdle()
        assertEquals(rest, left(), 0.2f)
    }

    @Test
    fun `a button of water rests with its own corners and rises only near the finger`() {
        val size = Size(300f, 60f)
        val rest = dropPath(size, 0f, 0f, Offset.Zero, 0f, 0f, corner = 20f, points = 300).getBounds()
        assertEquals(300f, rest.width, 0.5f)
        assertEquals(60f, rest.height, 0.5f)
        val raised = dropPath(size, 0f, 0f, Offset.Zero, 0f, 0f, 20f, bulge = 4f, finger = Offset(60f, 0f), reach = 30f, points = 300).getBounds()
        assertEquals(-4f, raised.top, 0.2f)
        assertEquals(300f, raised.right, 0.3f)
    }
}
