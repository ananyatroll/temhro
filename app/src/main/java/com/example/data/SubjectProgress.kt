package com.example.data

/** Row projections that let progress be computed without loading note, question or card text. */
data class ItemKey(val id: String, val subjectId: String)

data class FlashcardTotals(val subjectId: String, val total: Int, val known: Int)

/** Fraction (0..1) of each subject's notes, questions and flashcards the student has used. */
fun computeSubjectProgress(
    notes: List<ItemKey>,
    questions: List<ItemKey>,
    flashcards: List<FlashcardTotals>,
    completedSubjects: Set<String>,
    readNotes: Set<String>,
    answeredQuestions: Set<String>
): Map<String, Float> {
    val total = HashMap<String, Int>()
    val used = HashMap<String, Int>()

    fun count(items: List<ItemKey>, done: Set<String>) {
        for (item in items) {
            total.merge(item.subjectId, 1, Int::plus)
            if (item.id in done) used.merge(item.subjectId, 1, Int::plus)
        }
    }
    count(notes, readNotes)
    count(questions, answeredQuestions)
    for (cards in flashcards) {
        total.merge(cards.subjectId, cards.total, Int::plus)
        used.merge(cards.subjectId, cards.known, Int::plus)
    }

    val progress = HashMap<String, Float>()
    for ((subjectId, count) in total) {
        progress[subjectId] = ((used[subjectId] ?: 0).toFloat() / count).coerceIn(0f, 1f)
    }
    for (subjectId in completedSubjects) progress[subjectId] = 1f
    return progress
}
