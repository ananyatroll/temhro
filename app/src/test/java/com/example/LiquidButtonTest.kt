package com.example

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
}
