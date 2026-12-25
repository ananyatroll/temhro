package com.example

import com.example.data.SubjectNote
import com.example.data.sortNotesByUnitAndSection
import com.example.ui.NoticeFacts
import com.example.ui.NoticeTime
import com.example.ui.StudyDays
import com.example.ui.TranslationManager
import com.example.ui.dailyNotice
import com.example.ui.tools.math.formulaFrom
import com.example.ui.tools.planner.WeeklyPlannerEngine
import com.example.ui.tools.ui.MarkdownBlock
import com.example.ui.tools.ui.parseMarkdownBlocks
import com.example.ui.tools.ui.parseMarkdownInline
import com.example.ui.tools.ui.sanitizeMarkdownText
import androidx.compose.ui.graphics.Color
import androidx.test.core.app.ApplicationProvider
import java.io.File
import java.time.LocalDate
import java.time.LocalTime
import kotlin.math.cos
import kotlin.math.sin
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config

/** Mistakes that were in the app once. */
@RunWith(RobolectricTestRunner::class)
@Config(sdk = [36])
class FixedMistakesTest {
  private fun shown(text: String) = parseMarkdownInline(text, Color.Black, Color.Green, false).text

  @Test
  fun namesAndSumsKeepTheirSigns() {
    assertEquals("a_n + b_n = is_even", shown("a_n + b_n = is_even"))
    assertEquals("2 * 3 = 6 and 2*x*y", shown("2 * 3 = 6 and 2*x*y"))
    assertTrue("__name__" in shown("if `__name__` here"))
    assertEquals("bold, slanted and also slanted", shown("**bold**, *slanted* and _also slanted_"))
    assertEquals("After want, hope: rapid = swift.", shown("After *want, hope*: *rapid* = *swift*."))
  }

  @Test
  fun aTableKeepsItsEmptyCellsAndLosesEmptyColumns() {
    val table = parseMarkdownBlocks("| | Demand | | Supply |\n|---|---|---|---|\n| 2006 | 46,200 | | |\n| | | | |\n| 2007 | | | 52,000 |").single() as MarkdownBlock.Table
    assertEquals(listOf("", "Demand", "Supply"), table.headers)
    assertEquals(listOf(listOf("2006", "46,200", ""), listOf("2007", "", "52,000")), table.rows)
  }

  @Test
  fun aSentenceThatBecameATableIsASentenceAgain() {
    val lines = "| It | can | distort |  | critical | thinking | in |\n|---|---|---|---|---|---|---|\n| many | ways. |  |  |  |  |  |\n| ïƒ˜ Two | of | the | most |  | important | types |"
    assertEquals(listOf(MarkdownBlock.Paragraph("It can distort critical thinking in many ways."), MarkdownBlock.BulletItem("Two of the most important types")), parseMarkdownBlocks(lines))
  }

  @Test
  fun aSentenceCutAtTheEndOfTheLineGoesOn() {
    val text = "•  Metaphysics is derived from the Greek words that mean\nbeyond and physics.\n\n➢\n| It | is | also |\nExamples\nfirst\n```\nfor x in all_of_the_long_names\nprint\n```"
    assertEquals(
      listOf(
        MarkdownBlock.BulletItem("Metaphysics is derived from the Greek words that mean beyond and physics."), MarkdownBlock.BulletItem("It is also"),
        MarkdownBlock.Paragraph("Examples"), MarkdownBlock.Paragraph("first"), MarkdownBlock.CodeBlock("", "for x in all_of_the_long_names\nprint")
      ),
      parseMarkdownBlocks(text)
    )
  }

  @Test
  fun brokenLettersAreReadable() {
    assertEquals("x ≤ 5 − 2, “yes” and 25°C, café", sanitizeMarkdownText("x â‰¤ 5 âˆ’ 2, â€œyesâ€\u009d and 25Â°C, cafÃ©"))
    assertEquals("δ > 0", sanitizeMarkdownText("\uF064 \uF03E 0"))
    assertEquals("ትምህርት ቤት", sanitizeMarkdownText("ትምህርት ቤት"))
    val rest = Regex("[\uE000-\uF8FF]|â€|âˆ|ïƒ|ï‚|\\(cid:")
    for (file in File("src/main/assets/freshman_notes").listFiles()!!) {
      val found = rest.findAll(sanitizeMarkdownText(file.readText())).map { it.value }.toList()
      assertTrue("${file.name} $found", found.size <= 2)
    }
  }

  @Test
  fun sectionTenComesAfterSectionNine() {
    val notes = listOf("2.10", "2.9", "2.1").map { SubjectNote(id = it, subjectId = "bio", title = "$it Cells", content = "", unit = "Unit 2") }
    assertEquals(listOf("2.1", "2.9", "2.10"), sortNotesByUnitAndSection(notes).map { it.id })
  }

  @Test
  fun aFunctionWithoutBracketsTakesTheWholeProduct() {
    assertEquals(sin(6.0), formulaFrom("sin 2x", inDegrees = false)!!.at(3.0), 1e-12)
    assertEquals(cos(3.0) + 1, formulaFrom("cos x + 1", inDegrees = false)!!.at(3.0), 1e-12)
  }

  @Test
  fun thePlanEndsBeforeMidnight() {
    val plan = WeeklyPlannerEngine.plan(listOf("Biology", "Physics"), emptySet(), 240, LocalTime.of(21, 0), emptyList(), LocalDate.of(2026, 1, 5))
    for (day in plan) for (block in day.blocks) {
      assertTrue(block.start >= LocalTime.of(21, 0))
      assertTrue(block.start.toSecondOfDay() / 60 + block.minutes <= 24 * 60)
    }
  }

  @Test
  fun aWrongDateOnThePhoneDoesNotStopTheStreak() {
    val prefs = ApplicationProvider.getApplicationContext<android.app.Application>().getSharedPreferences("wrong_date", 0)
    StudyDays.open(prefs, 100); StudyDays.open(prefs, 101)
    StudyDays.open(prefs, 5000)
    StudyDays.open(prefs, 102)
    val streak = StudyDays.read(prefs, 102).streak
    assertTrue("$streak", streak >= 1)
    StudyDays.open(prefs, 103)
    assertEquals(streak + 1, StudyDays.read(prefs, 103).streak)
  }

  @Test
  fun inTheEveningTheExamOfTodayIsOver() {
    val facts = NoticeFacts("Abebe", "Pass", StudyDays(0, 3, 3, emptySet(), 0, 0), exam = "Physics final" to 0)
    val t = { key: String -> TranslationManager.get(key, "en") }
    assertTrue(dailyNotice(NoticeTime.Morning, 0, facts, t).toString().contains("Physics final"))
    for (day in 0L..20L) assertFalse(dailyNotice(NoticeTime.Evening, day, facts, t).toString().contains("Physics final"))
  }
}
