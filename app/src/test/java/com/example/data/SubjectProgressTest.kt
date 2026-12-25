package com.example.data

import org.junit.Assert.assertEquals
import org.junit.Test

class SubjectProgressTest {

    @Test
    fun combinesNotesQuestionsAndFlashcards() {
        val progress = computeSubjectProgress(
            notes = listOf(ItemKey("n1", "bio"), ItemKey("n2", "bio"), ItemKey("n3", "chem")),
            questions = listOf(ItemKey("q1", "bio"), ItemKey("q2", "bio")),
            flashcards = (1..4).map { ItemKey("c$it", "bio") } + ItemKey("c5", "civics"),
            completedSubjects = setOf("chem", "history"),
            readNotes = setOf("n1", "unknown"),
            answeredQuestions = setOf("q2"),
            knownCards = setOf("c1", "c3", "gone")
        )

        assertEquals(0.5f, progress["bio"])
        assertEquals(1f, progress["chem"])
        assertEquals(1f, progress["history"])
        assertEquals(0f, progress["civics"])
        assertEquals(4, progress.size)
    }
}
