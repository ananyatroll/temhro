package com.example.data

import org.junit.Assert.assertEquals
import org.junit.Test

class NoteOrderTest {

    private fun note(id: String, unit: String, title: String) =
        SubjectNote(id = id, subjectId = "bio", title = title, content = "", unit = unit)

    @Test
    fun ordersByUnitThenSectionAndKeepsUnnumberedLast() {
        val notes = listOf(
            note("none", "", "Glossary"),
            note("u2s1", "Unit 2", "Section 2.1 Cells"),
            note("u1s2", "Chapter 1", "1.2 Methods"),
            note("u1s1", "Chapter 1", "1.1 Introduction"),
            note("u3", "", "Section 3.1 Genetics")
        )
        assertEquals(listOf("u1s1", "u1s2", "u2s1", "u3", "none"), sortNotesByUnitAndSection(notes).map { it.id })
    }
}
