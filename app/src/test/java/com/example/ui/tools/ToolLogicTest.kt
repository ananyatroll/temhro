package com.example.ui.tools

import com.example.data.GradeAssessment
import com.example.data.GradeCourse
import com.example.data.StudentCalendarEvent
import com.example.ui.TranslationManager
import com.example.ui.screens.numberFrom
import com.example.ui.tools.grades.GradeCalculator
import com.example.ui.tools.planner.WeeklyPlannerEngine
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test
import java.time.LocalDate
import java.time.LocalTime

class ToolLogicTest {
  private val today = LocalDate.of(2026, 12, 29)

  @Test
  fun timerKeepsTheRightTimeAcrossPauses() {
    val running = FocusTimer("Biology", 25).start(1_000L)
    assertEquals(20 * 60_000L, running.leftAt(1_000L + 5 * 60_000L))
    val paused = running.pause(1_000L + 5 * 60_000L)
    assertEquals(20 * 60_000L, paused.leftAt(999_999_999L))
    val again = paused.start(50_000_000L)
    assertFalse(again.isDone(50_000_000L + 20 * 60_000L - 1))
    assertTrue(again.isDone(50_000_000L + 20 * 60_000L))
    assertEquals("25:00", clockText(25 * 60_000L))
    assertEquals("00:01", clockText(1L))
    assertEquals("00:00", clockText(0L))
  }

  @Test
  fun planUsesExactlyTheChosenTime() {
    val subjects = listOf("Biology", "Physics", "Maths")
    for (minutes in listOf(60, 120, 180, 240)) {
      val plan = WeeklyPlannerEngine.plan(subjects, emptySet(), minutes, LocalTime.of(19, 0), emptyList(), today)
      assertEquals((0L..6L).map { today.plusDays(it) }, plan.map { it.date })
      plan.forEach { day ->
        assertEquals(minutes, day.blocks.sumOf { it.minutes })
        assertEquals(LocalTime.of(19, 0), day.blocks.first().start)
        day.blocks.zipWithNext().forEach { (a, b) ->
          assertEquals(a.start.plusMinutes(a.minutes + 10L), b.start)
          assertTrue(a.subject != b.subject && b.start > a.start)
        }
      }
    }
    assertTrue(WeeklyPlannerEngine.plan(emptyList(), emptySet(), 60, LocalTime.NOON, emptyList(), today).isEmpty())
  }

  @Test
  fun hardSubjectsAndExamsGetMoreTime() {
    val subjects = listOf("Biology", "Physics", "Maths")
    fun time(weak: Set<String>, events: List<StudentCalendarEvent>) =
      WeeklyPlannerEngine.plan(subjects, weak, 120, LocalTime.of(6, 0), events, today).flatMap { it.blocks }.groupBy { it.subject }.mapValues { (_, b) -> b.sumOf { it.minutes } }
    val weak = time(setOf("Physics"), emptyList())
    assertTrue(weak.getValue("Physics") > weak.getValue("Biology"))
    val exam = StudentCalendarEvent(title = "Exam", subject = "Maths", eventType = "Exam", dateEpochDay = today.plusDays(5).toEpochDay())
    val withExam = time(emptySet(), listOf(exam))
    assertTrue(withExam.getValue("Maths") > withExam.getValue("Biology"))
  }

  private fun course(id: String, credits: Int = 3) = GradeCourse(id = id, courseName = id, creditHours = credits, targetGradePct = 85.0)
  private fun score(course: String, weight: Double, score: Double, max: Double) =
    GradeAssessment(id = "$course$weight", courseId = course, assessmentName = "Test", weightPercent = weight, score = score, maxScore = max)

  @Test
  fun gradesAddUp() {
    val grades = GradeCalculator.analyze(course("a"), listOf(score("a", 20.0, 15.0, 20.0), score("a", 30.0, 27.0, 30.0), score("b", 50.0, 0.0, 10.0)))
    assertEquals(50.0, grades.doneWeight, 0.001)
    assertEquals(42.0, grades.points, 0.001)
    assertEquals(84.0, grades.average!!, 0.001)
    assertEquals(86.0, grades.needed!!, 0.001)
    assertEquals(92.0, grades.finalWith(100.0), 0.001)
    val full = GradeCalculator.analyze(course("a"), listOf(score("a", 100.0, 8.0, 10.0)))
    assertNull(full.needed)
    assertEquals("A-", GradeCalculator.letter(80.0))
    assertEquals("C-", GradeCalculator.letter(47.0))
    assertEquals("F", GradeCalculator.letter(39.9))
  }

  @Test
  fun courseWithoutScoresIsNotAnF() {
    val courses = listOf(course("a", 4), course("b", 2), course("empty", 3))
    val gpa = GradeCalculator.gpa(courses, listOf(score("a", 10.0, 9.0, 10.0), score("b", 10.0, 5.0, 10.0)))
    assertEquals((4 * 4.0 + 2 * 2.0) / 6, gpa!!, 0.001)
    assertNull(GradeCalculator.gpa(courses, emptyList()))
  }

  @Test
  fun numbersAreReadTheWayStudentsTypeThem() {
    assertEquals(12.5, numberFrom(" 12,5 ")!!, 0.0)
    assertNull(numberFrom("abc"))
    assertNull(numberFrom("NaN"))
  }

  @Test
  fun blanksInTextsAreTheSameInEveryLanguage() {
    val blank = Regex("""\{\w+\}""")
    for (key in listOf("grades_need", "grades_too_far", "grades_final", "calendar_next_exam", "timer_week", "tools_streak", "tools_trial", "day_in_n")) {
      val english = blank.findAll(TranslationManager.get(key, "en")).map { it.value }.toSet()
      assertTrue(english.isNotEmpty())
      for (lang in listOf("am", "om", "ti", "so")) {
        assertEquals("$key in $lang", english, blank.findAll(TranslationManager.get(key, lang)).map { it.value }.toSet())
      }
    }
  }
}
