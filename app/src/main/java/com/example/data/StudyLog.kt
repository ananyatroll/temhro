package com.example.data

import android.content.Context
import android.content.SharedPreferences
import org.json.JSONArray
import org.json.JSONObject
import java.io.File
import java.util.UUID

/** One exam or practice, or what was read or turned over in one course on one day. */
data class StudyResult(
    val id: String = UUID.randomUUID().toString(),
    val at: Long,
    /** "exam", "practice", "notes" or "cards". */
    val kind: String,
    val subjectId: String,
    val subject: String,
    /** Right answers, or the cards the student knew. */
    val right: Int = 0,
    /** Questions, cards, or notes that were opened. */
    val total: Int = 0,
    /** Questions of an exam that were left open. */
    val open: Int = 0,
    val seconds: Int = 0
) {
    val percent: Int get() = if (total > 0) right * 100 / total else 0
    val wrong: Int get() = (total - right - open).coerceAtLeast(0)
}

/** The answers of one exam or practice, to look at them again. */
class AnswerSheet(val questionIds: List<String>, val answers: Map<String, String>)

/** What a student did on one day. */
data class StudyDay(val seconds: Int = 0, val notes: Int = 0, val questions: Int = 0, val cards: Int = 0, val timerMinutes: Int = 0) {
    /** The timer often runs while the student reads in the app, so the two are not added up. */
    val minutes: Int get() = maxOf(seconds / 60, timerMinutes)

    /** 0 for nothing to 4 for a very full day: how dark its square on the study map is. */
    val level: Int get() {
        val work = minutes + notes * 3 + questions / 2 + cards / 3
        return when {
            work >= 60 -> 4
            work >= 30 -> 3
            work >= 10 -> 2
            work > 0 || seconds > 0 || questions > 0 || cards > 0 -> 1
            else -> 0
        }
    }
}

/** Where the student stopped in the notes, the questions or the cards of one course. [kind] is "notes", "questions" or "cards". */
data class StudyPlace(val subjectId: String, val kind: String, val number: Int, val itemId: String = "", val unit: String = "All", val grade: String = "All", val order: Int = 0, val scroll: Float = 0f, val at: Long = 0L) {
    val key: String get() = keyOf(subjectId, kind)

    companion object {
        fun keyOf(subjectId: String, kind: String) = "$subjectId|$kind"
    }
}

/** One model exam a student took on paper: a mark for each subject. A subject they did not take is not in [marks]. */
data class ModelExam(val id: String = UUID.randomUUID().toString(), val family: String, val day: Long, val marks: Map<String, Int>) {
    val total: Int get() = marks.values.sum()
    val average: Double get() = if (marks.isEmpty()) 0.0 else marks.values.average()
}

/** When a course of the grade book was taken, and its final letter when the student already has it. */
data class CourseTerm(val year: Int = 0, val semester: Int = 0, val letter: String? = null)

enum class Trend { Up, Down, Steady }

/** The newest result beside the three before it. Null while there is only one. */
fun trendOf(percents: List<Int>): Trend? {
    if (percents.size < 2) return null
    val before = percents.dropLast(1).takeLast(3).average()
    val change = percents.last() - before
    return if (change >= 3) Trend.Up else if (change <= -3) Trend.Down else Trend.Steady
}

/** ESSLCE counts for half and the entrance test of the university for the other half. */
fun uatTotal(esslceOf600: Int, uatOf100: Int): Double = esslceOf600.coerceIn(0, 600) / 600.0 * 50 + uatOf100.coerceIn(0, 100) / 100.0 * 50

/**
 * Everything the student did, kept beside the database: the database is made anew when its tables change, and this must outlive that.
 * Small settings files, one for each kind of thing, so the one that is written often stays small.
 */
class StudyLog(private val context: Context) {
    private fun file(name: String): SharedPreferences = context.getSharedPreferences("study_log_$name", Context.MODE_PRIVATE)
    private val dayFile get() = file("days")
    private val resultFile get() = file("results")
    private val placeFile get() = file("places")
    private val markFile get() = file("marks")

    // Days

    fun days(): Map<Long, StudyDay> = dayFile.all.mapNotNull { (key, value) ->
        val day = key.toLongOrNull() ?: return@mapNotNull null
        val n = (value as? String)?.split(",")?.map { it.toIntOrNull() ?: 0 }?.takeIf { it.size == 5 } ?: return@mapNotNull null
        day to StudyDay(n[0], n[1], n[2], n[3], n[4])
    }.toMap()

    fun count(day: Long, seconds: Int = 0, notes: Int = 0, questions: Int = 0, cards: Int = 0) = synchronized(lock) {
        val now = days()[day] ?: StudyDay()
        val new = now.copy(seconds = now.seconds + seconds, notes = now.notes + notes, questions = now.questions + questions, cards = now.cards + cards)
        val edit = dayFile.edit().putString("$day", new.run { "${this.seconds},${this.notes},${this.questions},${this.cards},$timerMinutes" })
        // A little more than a year is all the map can ever show
        dayFile.all.keys.filter { (it.toLongOrNull() ?: 0L) < day - 400 }.forEach(edit::remove)
        edit.apply()
    }

    // Results

    /** The oldest first. */
    fun results(): List<StudyResult> = list(resultFile, "results") {
        StudyResult(
            it.getString("id"), it.getLong("at"), it.getString("kind"), it.getString("subjectId"), it.getString("subject"),
            it.optInt("right"), it.optInt("total"), it.optInt("open"), it.optInt("seconds")
        )
    }

    private fun keep(results: List<StudyResult>) {
        val kept = results.takeLast(MOST_RESULTS)
        resultFile.edit().putString("results", JSONArray(kept.map {
            JSONObject().put("id", it.id).put("at", it.at).put("kind", it.kind).put("subjectId", it.subjectId).put("subject", it.subject)
                .put("right", it.right).put("total", it.total).put("open", it.open).put("seconds", it.seconds)
        }).toString()).apply()
    }

    /** A practice that goes on later is still the same one: its new result takes the place of the old. */
    fun add(result: StudyResult, sheet: AnswerSheet? = null) = synchronized(lock) {
        keep(results().filter { it.id != result.id } + result)
        if (sheet != null) saveSheet(result.id, sheet)
    }

    /** Reading and cards of one course on one day are one line of the history, not one for every page. */
    fun addToDay(result: StudyResult, isSameDay: (Long) -> Boolean) = synchronized(lock) {
        val all = results()
        val at = all.indexOfLast { it.kind == result.kind && it.subjectId == result.subjectId && isSameDay(it.at) }
        if (at < 0) return@synchronized keep(all + result)
        val old = all[at]
        keep(all.filterIndexed { index, _ -> index != at } + old.copy(at = result.at, right = old.right + result.right, total = old.total + result.total, seconds = old.seconds + result.seconds))
    }

    private val sheets get() = File(context.filesDir, "answer_sheets")

    private fun saveSheet(id: String, sheet: AnswerSheet) {
        val folder = sheets.apply { mkdirs() }
        File(folder, "$id.json").writeText(JSONObject().put("questions", JSONArray(sheet.questionIds)).put("answers", JSONObject(sheet.answers)).toString())
        // The answers of a hundred exams are kept; the results themselves stay longer
        folder.listFiles().orEmpty().sortedByDescending { it.lastModified() }.drop(MOST_SHEETS).forEach { it.delete() }
    }

    fun hasSheet(id: String): Boolean = File(sheets, "$id.json").exists()

    fun sheet(id: String): AnswerSheet? = runCatching {
        val saved = JSONObject(File(sheets, "$id.json").readText())
        val answers = saved.getJSONObject("answers")
        AnswerSheet(saved.getJSONArray("questions").let { all -> List(all.length(), all::getString) }, answers.keys().asSequence().associateWith(answers::getString))
    }.getOrNull()

    // Places

    /** By [StudyPlace.key]. */
    fun places(): Map<String, StudyPlace> = placeFile.all.mapNotNull { (key, value) ->
        runCatching {
            val saved = JSONObject(value as String)
            key to StudyPlace(
                key.substringBeforeLast('|'), saved.getString("kind"), saved.getInt("number"), saved.optString("item"), saved.optString("unit", "All"), saved.optString("grade", "All"),
                saved.optInt("order"), saved.optDouble("scroll", 0.0).toFloat(), saved.optLong("at")
            )
        }.getOrNull()
    }.toMap()

    fun stopAt(place: StudyPlace) = placeFile.edit().putString(
        place.key,
        JSONObject().put("kind", place.kind).put("number", place.number).put("item", place.itemId).put("unit", place.unit).put("grade", place.grade)
            .put("order", place.order).put("scroll", place.scroll.toDouble()).put("at", place.at).toString()
    ).apply()

    fun forgetPlace(key: String) = placeFile.edit().remove(key).apply()

    private val sittings get() = File(context.filesDir, "practice_places")

    /** The practice the student is in the middle of, with its answers. */
    fun savePractice(practice: SavedExam) {
        sittings.mkdirs()
        val file = File(sittings, "${practice.subjectId}.json")
        val fresh = File(sittings, "${practice.subjectId}.new")
        fresh.writeText(practice.toJson())
        fresh.renameTo(file) // the phone can go off in the middle of writing
    }

    fun practiceOf(subjectId: String): SavedExam? = runCatching { SavedExam.from(File(sittings, "$subjectId.json").readText()) }.getOrNull()

    fun forgetPractice(subjectId: String) { File(sittings, "$subjectId.json").delete() }

    // Marks

    /** The oldest first. */
    fun modelExams(): List<ModelExam> = list(markFile, "models") {
        val marks = it.getJSONObject("marks")
        ModelExam(it.getString("id"), it.getString("family"), it.getLong("day"), marks.keys().asSequence().associateWith(marks::getInt))
    }

    fun saveModelExams(exams: List<ModelExam>) = markFile.edit().putString("models", JSONArray(exams.map {
        JSONObject().put("id", it.id).put("family", it.family).put("day", it.day).put("marks", JSONObject(it.marks as Map<*, *>))
    }).toString()).apply()

    fun terms(): Map<String, CourseTerm> = runCatching {
        val saved = JSONObject(markFile.getString("terms", "{}")!!)
        saved.keys().asSequence().associateWith { id -> saved.getJSONObject(id).let { CourseTerm(it.optInt("year"), it.optInt("semester"), it.optString("letter").ifEmpty { null }) } }
    }.getOrDefault(emptyMap())

    fun saveTerms(terms: Map<String, CourseTerm>) = markFile.edit().putString("terms", JSONObject().apply {
        terms.forEach { (id, term) -> put(id, JSONObject().put("year", term.year).put("semester", term.semester).put("letter", term.letter.orEmpty())) }
    }.toString()).apply()

    private fun <T : Any> list(file: SharedPreferences, key: String, read: (JSONObject) -> T): List<T> = runCatching {
        val all = JSONArray(file.getString(key, "[]"))
        (0 until all.length()).mapNotNull { at -> runCatching { read(all.getJSONObject(at)) }.getOrNull() }
    }.getOrDefault(emptyList())

    companion object {
        private const val MOST_RESULTS = 1500
        private const val MOST_SHEETS = 100
        private val lock = Any()

        /** Adds the minutes of the study timer, which are in the database since long before this log. */
        fun withTimer(days: Map<Long, StudyDay>, sessions: List<StudySessionLog>): Map<Long, StudyDay> {
            val zone = java.time.ZoneId.systemDefault()
            val minutes = sessions.groupBy { java.time.Instant.ofEpochMilli(it.timestamp).atZone(zone).toLocalDate().toEpochDay() }.mapValues { (_, all) -> all.sumOf { it.durationMinutes } }
            return (days.keys + minutes.keys).associateWith { day -> (days[day] ?: StudyDay()).copy(timerMinutes = minutes[day] ?: 0) }
        }
    }
}
