package com.example

import android.app.Application
import android.graphics.Bitmap
import android.graphics.Canvas
import android.view.View
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material3.Text
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Rect
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.platform.LocalView
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.semantics.SemanticsActions
import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.assertTextEquals
import androidx.compose.ui.test.click
import androidx.compose.ui.test.getBoundsInRoot
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.performClick
import androidx.compose.ui.test.performSemanticsAction
import androidx.compose.ui.test.performTouchInput
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.unit.dp
import androidx.test.core.app.ApplicationProvider
import com.example.data.ProductCatalog
import com.example.data.departmentCurriculum
import com.example.ui.components.ContextMenu
import com.example.ui.components.LiquidSlider
import com.example.ui.components.LiquidText
import com.example.ui.components.MathBubble
import com.example.ui.components.MenuAction
import com.example.ui.components.PopupCard
import com.example.ui.components.PrimaryButton
import com.example.ui.components.QuietButton
import com.example.ui.components.TappedCard
import com.example.ui.components.closing
import com.example.ui.components.needsCalculator
import com.example.ui.components.pourPath
import com.example.ui.screens.Paged
import com.example.ui.theme.MyApplicationTheme
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNotEquals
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
class LiquidMotionTest {
    @get:Rule val rule = createComposeRule()

    private lateinit var view: View

    /** What is drawn at this button and around it. */
    private fun picture(tag: String): Int {
        val place = rule.onNodeWithTag(tag, useUnmergedTree = true).fetchSemanticsNode().boundsInRoot.inflate(16f)
        val page = Bitmap.createBitmap(view.width, view.height, Bitmap.Config.ARGB_8888)
        rule.runOnUiThread { view.draw(Canvas(page)) }
        val pixels = IntArray(place.width.toInt() * place.height.toInt())
        page.getPixels(pixels, 0, place.width.toInt(), place.left.toInt(), place.top.toInt(), place.width.toInt(), place.height.toInt())
        return pixels.contentHashCode()
    }

    @Test
    fun `only the button that is pressed moves`() {
        var page by mutableStateOf(5)
        rule.setContent { view = LocalView.current; MyApplicationTheme { Paged(page, 20, true, { it }, { page = it }) { Box(Modifier.size(1.dp)) } } }
        rule.waitForIdle()
        for (button in listOf("doc_next", "doc_prev")) {
            val still = listOf("doc_next", "doc_prev", "doc_page").filter { it != button }
            val places = still.map { rule.onNodeWithTag(it).getBoundsInRoot() }
            val other = still.first { it != "doc_page" }
            val look = picture(other)
            rule.mainClock.autoAdvance = false
            rule.onNodeWithTag(button).performTouchInput { down(center) }
            val own = picture(button)
            repeat(12) { rule.mainClock.advanceTimeByFrame(); assertEquals(look, picture(other)) }
            assertNotEquals(own, picture(button))
            rule.onNodeWithTag(button).performTouchInput { up() }
            repeat(40) {
                rule.mainClock.advanceTimeByFrame()
                assertEquals(places, still.map { rule.onNodeWithTag(it).getBoundsInRoot() })
                assertEquals(look, picture(other))
            }
            rule.mainClock.autoAdvance = true
            rule.waitForIdle()
        }
        assertEquals(5, page)
    }

    @Test
    fun `water starts as the button and ends as the popup`() {
        val button = Rect(20f, 700f, 120f, 760f)
        val popup = Rect(0f, 0f, 400f, 500f)
        fun edge(front: Float, end: Float) = pourPath(button, popup, front, end, 40f, 0f, 0f).getBounds()
        assertEquals(button.left, edge(0f, 0f).left, 1f); assertEquals(button.bottom, edge(0f, 0f).bottom, 1f)
        assertEquals(popup.right, edge(1f, 1f).right, 1f); assertEquals(popup.top, edge(1f, 1f).top, 1f)
        // On the way it still hangs on the button
        assertTrue(edge(0.8f, 0.2f).run { top < 200f && bottom > 650f })
    }

    @Test
    fun `a popup runs back before it is gone and closes once`() {
        var isOpen by mutableStateOf(true)
        var closed = 0
        rule.setContent { MyApplicationTheme { if (isOpen) PopupCard({ closed++; isOpen = false }) { Text("Words", Modifier.testTag("words")); QuietButton("Close", "close", onClick = closing { closed++; isOpen = false }) } } }
        rule.onNodeWithTag("words").assertIsDisplayed()
        rule.mainClock.autoAdvance = false
        rule.onNodeWithTag("close").performClick()
        rule.onNodeWithTag("close").performClick()
        rule.mainClock.advanceTimeBy(100)
        assertTrue(isOpen)
        rule.mainClock.autoAdvance = true
        rule.waitForIdle()
        assertFalse(isOpen)
        assertEquals(1, closed)
    }

    @Test
    fun `a menu does what was chosen`() {
        var isOpen by mutableStateOf(false)
        var edits = 0
        rule.setContent { MyApplicationTheme { Box {
            PrimaryButton("More", null, "more") { isOpen = true }
            ContextMenu(isOpen, { isOpen = false }, listOf(MenuAction(Icons.Default.Edit, "Edit", "edit") { edits++ }))
        } } }
        rule.onNodeWithTag("more").performClick()
        rule.onNodeWithTag("edit").assertIsDisplayed().performClick()
        rule.waitForIdle()
        assertEquals(1, edits)
        assertFalse(isOpen)
    }

    @Test
    fun `what a menu opens comes out of the button of the menu`() {
        var isOpen by mutableStateOf(false)
        var from: Rect? = null
        rule.setContent { MyApplicationTheme { Column {
            Box(Modifier.size(80.dp))
            Box { PrimaryButton("More", null, "more") { isOpen = true }; ContextMenu(isOpen, { isOpen = false }, listOf(MenuAction(Icons.Default.Edit, "Edit", "edit") { from = TappedCard.recent() })) }
        } } }
        val button = rule.onNodeWithTag("more").fetchSemanticsNode().boundsInRoot
        rule.onNodeWithTag("more").performClick()
        assertTrue(TappedCard.bounds!!.contains(button.center))
        rule.onNodeWithTag("edit").performClick()
        rule.waitForIdle()
        assertTrue(from!!.contains(button.center))
    }

    @Test
    fun `the slider follows a tap, a finger and a screen reader`() {
        var value by mutableFloatStateOf(25f)
        var done = 0
        rule.setContent { MyApplicationTheme { LiquidSlider(value, { value = it }, 5f..90f, "Length", Modifier.testTag("slider"), steps = 16) { done++ } } }
        rule.onNodeWithTag("slider").performTouchInput { click(centerRight) }
        assertEquals(90f, value, 0.01f)
        rule.onNodeWithTag("slider").performTouchInput { down(centerRight); moveTo(center, 100); moveTo(centerLeft, 100); up() }
        assertEquals(5f, value, 0.01f)
        rule.onNodeWithTag("slider").performSemanticsAction(SemanticsActions.SetProgress) { it(41f) }
        assertEquals(40f, value, 0.01f)
        assertEquals(3, done)
    }

    @Test
    fun `liquid words end up as the words`() {
        var words by mutableStateOf("12")
        rule.setContent { MyApplicationTheme { LiquidText(words, TextStyle.Default, Modifier.testTag("words")) } }
        for (next in listOf("123", "", "= 0.5", "No answer")) { words = next; rule.waitForIdle(); rule.onNodeWithTag("words").assertTextEquals(next) }
    }

    @Test
    fun `the bubble opens, keeps and can be dragged to the other side`() {
        ApplicationProvider.getApplicationContext<Application>().getSharedPreferences("calculator", 0).edit().clear().commit()
        rule.setContent { MyApplicationTheme { MathBubble("Calculator") { onClose -> PrimaryButton("Close", null, "inside", onClick = onClose) } } }
        val right = rule.onNodeWithTag("math_bubble").getBoundsInRoot()
        assertTrue(right.left > 250.dp)
        rule.onNodeWithTag("math_bubble").performTouchInput { down(center); repeat(10) { moveBy(Offset(-50f, -20f), 16) }; up() }
        rule.waitForIdle()
        val left = rule.onNodeWithTag("math_bubble").getBoundsInRoot()
        assertTrue("$left", left.left < 20.dp && left.top < right.top)
        rule.onNodeWithTag("inside").assertDoesNotExist()
        rule.onNodeWithTag("math_bubble").performClick()
        rule.onNodeWithTag("inside").assertIsDisplayed().performClick()
        rule.waitForIdle()
        rule.onNodeWithTag("inside").assertDoesNotExist()
    }

    @Test
    fun `courses with sums get the calculator and the others do not`() {
        for (name in listOf("Mathematics", "Physics", "Economics", "Microeconomics", "Business Statistics I", "Fundamental of Accounting I", "Applied Mathematics I – Math 1041")) assertTrue(name, needsCalculator(name))
        for (name in listOf("English", "History", "Biology", "Moral and Civics Education – MCiE 1012", "Anthropology", "Business Communication")) assertFalse(name, needsCalculator(name))
        println("COUNTING " + ProductCatalog.departmentNames.values.flatMap { d -> departmentCurriculum(d).flatMap { it.second }.flatMap { it.second } }.map { it.name }.distinct().filter(::needsCalculator))
    }
}
