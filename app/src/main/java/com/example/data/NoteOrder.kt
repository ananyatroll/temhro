package com.example.data

private val UNIT = Regex("""(?:Unit|Chapter)\s*(\d+)""", RegexOption.IGNORE_CASE)

/** Orders notes by grade, then unit. The pages of a unit keep the order they come in, which is that of the lesson file. */
fun sortNotesByUnit(notes: List<SubjectNote>): List<SubjectNote> =
    notes.map { Triple(gradeNumber(it), unitNumber(it), it) }
        .sortedWith(compareBy({ it.first }, { it.second }))
        .map { it.third }

/** The grade choices of a subject's notes, in order. EUEE notes get no choice of their own: a grade shows only its own notes. */
fun gradeLevelsOf(notes: List<SubjectNote>): List<String> =
    notes.map { it.gradeLevel }.filter { it.startsWith("Grade ") }.distinct()
        .sortedBy { it.filter(Char::isDigit).toIntOrNull() ?: 0 }

/**
 * Only the notes of [grade]: Grade 9 notes are not mixed with Grade 10 or EUEE notes.
 * "All", and a grade this subject does not have (a filter left over from another subject), show every note.
 */
fun notesForGrade(notes: List<SubjectNote>, grade: String): List<SubjectNote> {
    if (grade.isBlank() || grade == "All") return notes
    return notes.filter { it.gradeLevel == grade }.ifEmpty { notes }
}

private fun gradeNumber(note: SubjectNote): Int = note.gradeLevel.filter(Char::isDigit).toIntOrNull() ?: 0

private fun unitNumber(note: SubjectNote): Int = UNIT.find(note.unit)?.groupValues?.get(1)?.toIntOrNull() ?: 99
