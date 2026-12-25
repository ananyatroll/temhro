package com.example.data

/** Row projections that let progress be computed without loading note, question or card text. */
data class ItemKey(val id: String, val subjectId: String)

/**
 * How far (0..1) a student is in each subject: the notes, the questions and the cards count the same. A subject has
 * thousands of questions and few notes, so counted one by one, reading all notes would not show.
 */
fun computeSubjectProgress(
    notes: List<ItemKey>,
    questions: List<ItemKey>,
    flashcards: List<ItemKey>,
    completedSubjects: Set<String>,
    readNotes: Set<String>,
    answeredQuestions: Set<String>,
    knownCards: Set<String>
): Map<String, Float> {
    val parts = HashMap<String, MutableList<Float>>()
    fun count(items: List<ItemKey>, done: Set<String>) {
        for ((subjectId, own) in items.groupBy { it.subjectId }) parts.getOrPut(subjectId, ::ArrayList) += own.count { it.id in done }.toFloat() / own.size
    }
    count(notes, readNotes)
    count(questions, answeredQuestions)
    count(flashcards, knownCards)

    return parts.mapValues { (_, shares) -> shares.average().toFloat().coerceIn(0f, 1f) } + completedSubjects.associateWith { 1f }
}
