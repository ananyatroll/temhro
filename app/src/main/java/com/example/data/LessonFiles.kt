package com.example.data

import android.content.Context
import android.util.JsonReader
import org.json.JSONObject

/** Raise this after running tools/make_lessons.py, import_courses.py, repair_lessons.py and place_lessons.py, so phones take over the changed lessons. */
const val LESSONS_VERSION = 16

class Lessons(val notes: List<SubjectNote>, val questions: List<ExamQuestion>, val flashcards: List<Flashcard>)

/**
 * The lessons in assets/lessons: one file per set (such as Grade9Biology), made by tools/make_lessons.py
 * and tools/import_courses.py.
 * index.json tells which sets belong to a subject. They are read one subject at a time, because all of them
 * together are too much for the memory of a small phone.
 */
object LessonFiles {
    @Volatile private var index: Map<String, List<String>>? = null

    fun setsBySubject(context: Context): Map<String, List<String>> = index ?: run {
        val json = JSONObject(SecureAssets.open(context, "lessons/index.json").bufferedReader().use { it.readText() })
        json.keys().asSequence().associateWith { id -> json.getJSONArray(id).let { sets -> List(sets.length(), sets::getString) } }
    }.also { index = it }

    fun read(context: Context, subjectId: String): Lessons {
        val notes = ArrayList<SubjectNote>()
        val questions = ArrayList<ExamQuestion>()
        val flashcards = ArrayList<Flashcard>()
        for (set in setsBySubject(context)[subjectId].orEmpty()) {
            // The social stream has its own copy of the lessons both streams learn, such as maths and English
            val packageOfBoth = listOf("Grade" to "euee_", "Remedial" to "remedial_").firstOrNull { set.startsWith(it.first) }?.second
            val isCopy = packageOfBoth != null && subjectId.startsWith("${packageOfBoth}soc_") && setsBySubject(context).any { (id, sets) -> id.startsWith("${packageOfBoth}nat_") && set in sets }
            // The same course in another department. Every row needs its own id, or one course would take it from the other
            val isShared = isShared(subjectId, set)
            val prefix = if (isShared || subjectId.startsWith("coc_")) "${subjectId}__" else if (isCopy) "soc_" else ""
            JsonReader(SecureAssets.open(context, "lessons/$set.json").bufferedReader()).use { reader ->
                var level = ""
                var cardLevel = ""
                reader.beginObject()
                while (reader.hasNext()) when (reader.nextName()) {
                    "level" -> level = reader.nextString()
                    "cardLevel" -> cardLevel = reader.nextString()
                    "questions" -> reader.rows { (id, text, a, b, c, d, answer, explanation, unit) ->
                        questions += ExamQuestion(prefix + id, subjectId, text, a, b, c, d, answer, explanation, unit)
                    }
                    "cards" -> reader.rows { (id, front, back, unit) -> flashcards += Flashcard(prefix + id, subjectId, front, back, gradeLevel = cardLevel, unit = unit) }
                    "notes" -> reader.rows { (unit, title, content, id) ->
                        notes += SubjectNote(if (isCopy) socialNoteId(id) else prefix + id, subjectId, unit, title, content, level)
                    }
                    else -> reader.skipValue()
                }
                reader.endObject()
            }
        }
        return Lessons(notes, questions, flashcards)
    }

    /** A course that has no lessons of its own and shows those of the same course elsewhere (tools/share_courses.py). */
    fun isShared(subjectId: String, set: String) = COURSE_ID.matches(subjectId) && set != "Course_$subjectId"

    private val COURSE_ID = Regex("[a-z]+_y[2-5]_s[12]_.+")

    /** The ids the social copy always had, so what a student read or saved stays marked. */
    private fun socialNoteId(id: String): String = when {
        id.startsWith("lesson_") -> id.replaceFirst("lesson_", "lesson_soc_")
        "_nat_" in id -> id.replaceFirst("_nat_", "_soc_")
        else -> "${id}_soc"
    }

    private inline fun JsonReader.rows(use: (List<String>) -> Unit) {
        beginArray()
        while (hasNext()) {
            beginArray()
            val row = ArrayList<String>(9)
            while (hasNext()) row += nextString()
            endArray()
            use(row)
        }
        endArray()
    }

    private operator fun List<String>.component6() = get(5)
    private operator fun List<String>.component7() = get(6)
    private operator fun List<String>.component8() = get(7)
    private operator fun List<String>.component9() = get(8)
}
