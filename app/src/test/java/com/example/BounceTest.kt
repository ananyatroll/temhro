package com.example

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.verticalScroll
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.test.*
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.unit.dp
import com.example.ui.components.bounces
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [36])
class BounceTest {
    @get:Rule val rule = createComposeRule()

    private fun show(height: Int) = rule.setContent {
        Box(Modifier.size(300.dp)) {
            Column(Modifier.testTag("page").bounces().verticalScroll(rememberScrollState())) {
                Spacer(Modifier.testTag("top").fillMaxWidth().height(40.dp))
                BasicTextField("", {}, Modifier.testTag("field").fillMaxWidth().height(40.dp))
                Spacer(Modifier.height(height.dp))
            }
        }
    }

    private fun top() = rule.onNodeWithTag("top").fetchSemanticsNode().positionInRoot.y

    @Test
    fun aPageIsPulledPastItsStartAndSwingsBackPastIt() {
        show(600)
        rule.onNodeWithTag("page").performTouchInput { down(Offset(100f, 50f)); moveBy(Offset(0f, 60f)); moveBy(Offset(0f, 60f)) }
        assertTrue("${top()}", top() > 10f)
        rule.mainClock.autoAdvance = false
        rule.onNodeWithTag("page").performTouchInput { up() }
        val way = (0..60).map { rule.mainClock.advanceTimeByFrame(); rule.waitForIdle(); top() }
        assertTrue("$way", way.any { it < -1f }) // the jiggle
        rule.mainClock.autoAdvance = true
        rule.waitForIdle()
        assertEquals(0f, top(), 0.01f)
    }

    @Test
    fun aPullThatIsTakenBackScrollsOnlyWithWhatIsLeft() {
        show(600)
        rule.onNodeWithTag("page").performTouchInput { down(Offset(100f, 50f)); moveBy(Offset(0f, 100f)) }
        val pulled = top()
        rule.onNodeWithTag("page").performTouchInput { moveBy(Offset(0f, -300f)) }
        assertTrue("$pulled ${top()}", pulled > 0f && top() < 0f)
        rule.onNodeWithTag("page").performTouchInput { up() }
    }

    @Test
    fun aFieldThatIsTypedInNeverPullsThePage() {
        show(30) // hardly longer than the screen: the field cannot be brought to where the phone wants it
        rule.onNodeWithTag("field").performClick()
        rule.waitForIdle()
        assertEquals(0f, top(), 40f)
    }
}
