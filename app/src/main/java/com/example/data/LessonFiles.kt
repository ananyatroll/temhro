package com.example.data

import android.content.Context
import android.util.JsonReader
import org.json.JSONObject

/** Raise this after running tools/make_lessons.py, so phones take over the changed lessons. */
const val LESSONS_VERSION = 1

/** Notes written as a short version of a freshman course; the full book has its own level. */
const val SHORT_NOTES = "Short notes"

class Lessons(val notes: List<SubjectNote>, val questions: List<ExamQuestion>, val flashcards: List<Flashcard>)

/**
 * The lessons in assets/lessons: one file per set (such as Grade9Biology), made by tools/make_lessons.py.
 * index.json tells which sets belong to a subject. They are read one subject at a time, because all of them
 * together are too much for the memory of a small phone.
 */
object LessonFiles {
    @Volatile private var index: Map<String, List<String>>? = null

    fun setsBySubject(context: Context): Map<String, List<String>> = index ?: run {
        val json = JSONObject(context.assets.open("lessons/index.json").bufferedReader().use { it.readText() })
        json.keys().asSequence().associateWith { id -> json.getJSONArray(id).let { sets -> List(sets.length(), sets::getString) } }
    }.also { index = it }

    fun read(context: Context, subjectId: String): Lessons {
        val notes = ArrayList<SubjectNote>()
        val questions = ArrayList<ExamQuestion>()
        val flashcards = ArrayList<Flashcard>()
        for (set in setsBySubject(context)[subjectId].orEmpty()) {
            // The social stream has its own copy of the Grade 9-12 maths and English lessons
            val prefix = if (set.startsWith("Grade") && subjectId.startsWith("euee_soc_") && setsBySubject(context).any { (id, sets) -> id.startsWith("euee_nat_") && set in sets }) "soc_" else ""
            JsonReader(context.assets.open("lessons/$set.json").bufferedReader()).use { reader ->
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
                    "notes" -> {
                        var number = 0
                        reader.rows { (unit, title, content) ->
                            number++
                            notes += SubjectNote("lesson_${prefix}${set}_$number", subjectId, unit, title, content, level)
                        }
                    }
                    else -> reader.skipValue()
                }
                reader.endObject()
            }
        }
        return Lessons(notes, questions, flashcards)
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
