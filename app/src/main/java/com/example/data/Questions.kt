package com.example.data

import org.json.JSONArray
import org.json.JSONObject
import kotlin.random.Random

/**
 * Only the questions of [grade]. Most subjects are not split into grades: then every question fits.
 * A split subject asked for a grade it does not have gives none, never the other grades mixed in.
 */
fun questionsOfGrade(questions: List<ExamQuestion>, grade: String): List<ExamQuestion> = when {
    grade.isBlank() || grade == "All" -> questions
    questions.any { it.grade == grade } -> questions.filter { it.grade == grade }
    questions.distinctBy { it.grade }.size <= 1 -> questions
    else -> emptyList()
}

/** The grade to practise: a grade chosen in another subject that this one does not have means all of this subject. */
fun gradeToPractise(questions: List<ExamQuestion>, grade: String): String {
    val grades = questions.mapTo(HashSet()) { it.grade }
    return if (grade in grades || grades.size <= 1) grade else "All"
}

fun questionsOfUnit(questions: List<ExamQuestion>, unit: String): List<ExamQuestion> =
    if (unit == "All") questions else unitKey(unit).let { key -> questions.filter { unitKey(it.unit) == key } }

/** New questions first, so none comes back before all have had their turn. */
fun newFirst(questions: List<ExamQuestion>, seen: Set<String>, random: Random = Random.Default): List<ExamQuestion> {
    val (old, new) = questions.partition { it.id in seen }
    return new.shuffled(random) + old.shuffled(random)
}

/** How long an exam can be. A chapter with fewer questions gives one exam with all of them. */
fun examSizes(available: Int): List<Int> = listOf(20, 50, 100).filter { it <= available }.ifEmpty { listOf(available).filter { it > 0 } }

/** The one exam of a department has as many questions as the real one. */
const val EXIT_EXAM_QUESTIONS = 100

/**
 * One exam from all [units]: every course has the same number of questions in it. The questions are sorted by unit, so a unit gets as many as it has courses.
 * A unit with too few gives what it has, and the others make up for it.
 */
fun examOfAllCourses(questions: List<ExamQuestion>, units: List<ExitUnit>, size: Int, seen: Set<String>, random: Random = Random.Default): List<ExamQuestion> {
    val courses = units.associate { unitKey(it.name) to it.courses.size }
    val left = questions.groupBy { unitKey(it.unit) }.mapValuesTo(LinkedHashMap()) { (_, own) -> ArrayDeque(newFirst(own, seen, random)) }
    val taken = HashMap<String, Int>()
    val exam = ArrayList<ExamQuestion>(size)
    while (exam.size < size) {
        // Always the unit that is furthest behind its share
        val next = left.entries.filter { it.value.isNotEmpty() }.minByOrNull { (unit, _) -> ((taken[unit] ?: 0) + 1.0) / (courses[unit] ?: 1) } ?: break
        exam += next.value.removeFirst()
        taken[next.key] = (taken[next.key] ?: 0) + 1
    }
    return exam.shuffled(random)
}

/** A minute and a half for each question, on one clock. */
fun examSeconds(questions: Int): Int = questions * 90

/** An exam in progress, kept on the phone so a call or an empty battery does not end it. */
data class SavedExam(val subjectId: String, val endsAt: Long, val questionIds: List<String>, val answers: Map<String, String>, val flags: Set<String>, val index: Int) {
    fun toJson(): String = JSONObject()
        .put("subject", subjectId).put("ends", endsAt).put("index", index)
        .put("questions", JSONArray(questionIds)).put("answers", JSONObject(answers)).put("flags", JSONArray(flags))
        .toString()

    companion object {
        fun from(json: String): SavedExam? = runCatching {
            val saved = JSONObject(json)
            fun list(key: String) = saved.getJSONArray(key).let { all -> List(all.length(), all::getString) }
            val answers = saved.getJSONObject("answers")
            SavedExam(
                saved.getString("subject"), saved.getLong("ends"), list("questions"),
                answers.keys().asSequence().associateWith(answers::getString), list("flags").toSet(), saved.getInt("index")
            )
        }.getOrNull()
    }
}
