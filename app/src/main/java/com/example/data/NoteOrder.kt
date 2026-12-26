package com.example.data

private val UNIT = Regex("""(?:Unit|Chapter)\s*(\d+)""", RegexOption.IGNORE_CASE)

/** Orders notes by grade, then unit. The pages of a unit keep the order they come in, which is that of the lesson file. */
fun sortNotesByUnit(notes: List<SubjectNote>): List<SubjectNote> =
    notes.map { Triple(gradeNumber(it), unitNumber(it), it) }
        .sortedWith(compareBy({ it.first }, { it.second }))
        .map { it.third }

private fun gradeNumber(note: SubjectNote): Int = note.gradeLevel.filter(Char::isDigit).toIntOrNull() ?: 0

private fun unitNumber(note: SubjectNote): Int = UNIT.find(note.unit)?.groupValues?.get(1)?.toIntOrNull() ?: 99
