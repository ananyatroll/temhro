package com.example.data

import org.junit.Assert.assertEquals
import org.junit.Test

class NoteOrderTest {

    private fun note(id: String, unit: String, title: String) =
        SubjectNote(id = id, subjectId = "bio", title = title, content = "", unit = unit)

    @Test
    fun ordersByUnitAndKeepsThePagesOfAUnitInTheirOrder() {
        val notes = listOf(
            note("u10", "Unit 10: Heat", "Heat"),
            note("u2 first", "Unit 2: Cells", "Tissues"),
            note("u1", "Unit 1: Biology", "Methods"),
            note("u2 second", "Unit 2: Cells", "2.1 Cells")
        )
        assertEquals(listOf("u1", "u2 first", "u2 second", "u10"), sortNotesByUnit(notes).map { it.id })
    }
}
