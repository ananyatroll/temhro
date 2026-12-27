package com.example

import android.graphics.Bitmap
import android.graphics.Canvas
import android.view.View
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.size
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalView
import androidx.compose.ui.unit.dp
import com.example.ui.components.ChoiceButton
import com.example.ui.components.TakingTurns
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Rect
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.PathOperation
import androidx.compose.ui.test.assertIsSelected
import androidx.compose.ui.test.assertIsNotSelected
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onAllNodesWithText
import androidx.compose.ui.test.assertCountEquals
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.performClick
import com.example.ui.components.ChipRow
import com.example.ui.components.ChoiceChip
import com.example.ui.components.SlidingTabs
import com.example.ui.components.flowPath
import com.example.ui.theme.MyApplicationTheme
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config
import org.robolectric.annotation.GraphicsMode

@RunWith(RobolectricTestRunner::class)
@GraphicsMode(GraphicsMode.Mode.NATIVE)
@Config(sdk = [36], qualifiers = "w360dp-h740dp-xhdpi")
class FlowTest {
    @get:Rule val rule = createComposeRule()

    private fun Path.has(x: Float, y: Float) = Path().let { dot -> dot.addRect(Rect(Offset(x - 0.5f, y - 0.5f), Offset(x + 0.5f, y + 0.5f))); !Path.combine(PathOperation.Intersect, this, dot).isEmpty }

    @Test
    fun `the mark is thin in the middle on its way and whole when it is there`() {
        val old = Rect(0f, 0f, 100f, 48f)
        val new = Rect(200f, 0f, 300f, 48f)
        val way = flowPath(old, new, 20f, 14f)
        assertTrue(way.has(150f, 24f)); assertFalse(way.has(150f, 5f)); assertTrue(way.has(40f, 5f)); assertTrue(way.has(260f, 5f))
        assertEquals(new, flowPath(new, new, 20f, 14f).getBounds())
    }

    @Test
    fun `the old choice runs dry before the new one fills`() {
        var chip by mutableIntStateOf(0)
        lateinit var view: View
        rule.setContent { view = LocalView.current; MyApplicationTheme { TakingTurns { Column { repeat(3) { i -> ChoiceButton(chip == i, "chip_$i", { chip = i }) { Box(Modifier.size(120.dp, 48.dp)) } } } } } }
        rule.waitForIdle()
        fun ink(chip: Int): Float {
            val place = rule.onNodeWithTag("chip_$chip").fetchSemanticsNode().boundsInRoot
            val page = Bitmap.createBitmap(view.width, view.height, Bitmap.Config.ARGB_8888)
            rule.runOnUiThread { view.draw(Canvas(page)) }
            val dots = (4 until place.width.toInt() - 4 step 6).flatMap { x -> (12 until place.height.toInt() - 12 step 6).map { y -> page.getPixel(place.left.toInt() + x, place.top.toInt() + y) } }
            return dots.count { android.graphics.Color.red(it) < 60 } / dots.size.toFloat()
        }
        assertTrue(ink(0) > 0.9f)
        rule.mainClock.autoAdvance = false
        rule.onNodeWithTag("chip_2").performClick()
        val seen = (1..60).map { rule.mainClock.advanceTimeByFrame(); ink(0) to ink(2) }
        assertTrue("both at once: $seen", seen.none { (old, new) -> old > 0.25f && new > 0.05f })
        assertTrue("it jumped: $seen", seen.any { it.first in 0.2f..0.8f } && seen.any { it.second in 0.2f..0.8f })
        assertEquals(ink(1), seen.last().first, 0f) // as empty as one that was never chosen
        assertTrue(seen.last().second > 0.9f)
        // With nothing chosen before there is nothing to wait for
        rule.runOnIdle { chip = -1 }
        rule.mainClock.advanceTimeBy(1000)
        rule.onNodeWithTag("chip_1").performClick()
        rule.mainClock.advanceTimeBy(200)
        assertTrue(ink(1) > 0.05f)
    }

    @Test
    fun `tabs and chips choose at once, and more than one chip can be on`() {
        var tab by mutableIntStateOf(0)
        var chip by mutableIntStateOf(0)
        var extra by mutableStateOf(false)
        rule.setContent { MyApplicationTheme { Column {
            SlidingTabs(listOf("Timer" to "a", "Tasks" to "b"), tab) { tab = it }
            ChipRow { repeat(4) { i -> ChoiceChip("Chip $i", chip == i, "chip_$i") { chip = i } }; ChoiceChip("More", extra, "more") { extra = !extra } }
        } } }
        rule.onAllNodesWithText("Tasks").assertCountEquals(1) // the words on the mark are only seen, not read out twice
        rule.mainClock.autoAdvance = false
        for (next in listOf(3, 1, 2, 0)) { // before the one before has landed
            rule.onNodeWithTag("chip_$next").performClick()
            rule.onNodeWithTag(if (next % 2 == 0) "a" else "b").performClick()
            rule.mainClock.advanceTimeBy(90)
            rule.onNodeWithTag("chip_$next").assertIsSelected()
        }
        rule.mainClock.autoAdvance = true
        rule.onNodeWithTag("more").performClick().assertIsSelected()
        rule.onNodeWithTag("chip_0").assertIsSelected()
        rule.onNodeWithTag("chip_3").assertIsNotSelected()
        rule.onNodeWithTag("a").assertIsSelected()
    }
}
