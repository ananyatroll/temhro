package com.example

import com.example.data.ExamQuestion
import com.example.data.SavedExam
import com.example.data.examSizes
import com.example.data.newFirst
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [36])
class QuestionsTest {
  private val questions = List(30) { ExamQuestion("q$it", "s", "$it?", "a", "b", "c", "d", "A", "") }

  @Test
  fun newQuestionsComeBeforeTheOnesAlreadySeen() {
    val seen = questions.take(12).map { it.id }.toSet()
    val next = newFirst(questions, seen).map { it.id }
    assertEquals(questions.map { it.id }.toSet(), next.toSet())
    assertTrue(next.take(18).none { it in seen })
    assertTrue("Always the same first question", List(20) { newFirst(questions, seen).first().id }.toSet().size > 3)
  }

  @Test
  fun anExamIsNeverLongerThanWhatThereIs() {
    assertEquals(listOf(20, 50, 100), examSizes(750))
    assertEquals(listOf(20), examSizes(49))
    assertEquals(listOf(7), examSizes(7))
  }

  @Test
  fun anExamInProgressComesBackTheSame() {
    val exam = SavedExam("biology", 123456789012L, listOf("q2", "q1"), mapOf("q1" to "C"), setOf("q2"), 1)
    assertEquals(exam, SavedExam.from(exam.toJson()))
    assertNull(SavedExam.from("not an exam"))
  }
}
