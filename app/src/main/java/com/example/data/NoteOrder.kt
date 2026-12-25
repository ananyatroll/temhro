package com.example.data

private val UNIT = Regex("""(?:Unit|Chapter)\s*(\d+)""", RegexOption.IGNORE_CASE)
private val SECTION_PAIR = Regex("""(?:Section|Sec\.?|Sections)\s*(\d+)\.(\d+)""", RegexOption.IGNORE_CASE)
private val NUMBER_PAIR = Regex("""\b(\d+)\.(\d+)\b""")
private val SECTION = Regex("""(?:Section|Sec\.?|Sections)\s*(\d+(?:\.\d+)?)""", RegexOption.IGNORE_CASE)
private val DECIMAL = Regex("""\b(\d+\.\d+)\b""")

private class NoteKey(val note: SubjectNote, val unit: Int, val section: Int)

/** Orders notes by unit, then section. Numbers are parsed once per note, not once per comparison. */
fun sortNotesByUnitAndSection(notes: List<SubjectNote>): List<SubjectNote> =
    notes.map { NoteKey(it, unitNumber(it), sectionNumber(it)) }
        .sortedWith(compareBy<NoteKey> { gradeNumber(it.note) }.thenBy { it.note.gradeLevel == SHORT_NOTES }.thenBy { it.unit }.thenBy { it.section })
        .map { it.note }

private fun gradeNumber(note: SubjectNote): Int = note.gradeLevel.filter(Char::isDigit).toIntOrNull() ?: 0

private fun unitNumber(note: SubjectNote): Int {
    UNIT.find(note.unit)?.groupValues?.get(1)?.toIntOrNull()?.let { return it }
    for (text in listOf(note.title, note.unit)) {
        val match = SECTION_PAIR.find(text) ?: NUMBER_PAIR.find(text)
        match?.groupValues?.get(1)?.toIntOrNull()?.let { return it }
    }
    return 99
}

/** 2.10 comes after 2.9, so the two numbers are not one decimal number. */
private fun sectionNumber(note: SubjectNote): Int {
    val match = SECTION.find(note.title) ?: DECIMAL.find(note.title)
        ?: SECTION.find(note.unit) ?: DECIMAL.find(note.unit)
    val numbers = match?.groupValues?.get(1)?.split('.')?.map { it.toIntOrNull() ?: 0 } ?: return 0
    return numbers[0] * 1000 + (numbers.getOrNull(1) ?: 0)
}
