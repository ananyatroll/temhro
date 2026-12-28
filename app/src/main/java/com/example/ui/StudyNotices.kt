package com.example.ui

import android.content.Context
import com.example.data.EducationDao
import com.example.data.StudentCalendarEvent
import com.example.data.StudyLog
import com.example.data.Trend
import com.example.data.sortNotesByUnit
import com.example.data.trendOf
import com.example.ui.components.personal
import kotlinx.coroutines.flow.first
import java.time.Instant
import java.time.ZoneId

/** Where the student stopped. [next] is the first note they have not read; null when they read them all. */
class LastLesson(val subjectId: String, val subject: String, val topic: String, val next: String?)

/** What a reminder knows about the student. */
class NoticeFacts(
    val name: String, val goal: String, val days: StudyDays,
    /** 0 when the app was open today, 1 when that was yesterday. */
    val daysAway: Int = 0,
    val lesson: LastLesson? = null,
    /** The subject id, its name and the percent of the last weak result of this week. */
    val weakScore: Triple<String, String, Int>? = null,
    /** The next exam in the student's own calendar, and how many days are left. */
    val exam: Pair<String, Int>? = null,
    /** The result of yesterday beside the ones before it. */
    val change: ScoreChange? = null
)

/** [subjectId] is null for a model exam, which is about all subjects. */
class ScoreChange(val subject: String, val subjectId: String?, val trend: Trend, val percent: Int)

/** [subjectId] is the subject that a tap on the reminder opens. */
data class Notice(val title: String, val text: String, val subjectId: String? = null)

enum class NoticeTime(val hour: Int) { Morning(8), Afternoon(14), Evening(20) }

/** The words of a daily reminder, or null when there is nothing worth disturbing the student for. They are chosen when it is shown, so they are never out of date. */
fun dailyNotice(time: NoticeTime, day: Long, facts: NoticeFacts, t: (String) -> String): Notice? {
    val lesson = facts.lesson
    fun say(key: String) = personal(t(key), facts.name).replace("{goal}", facts.goal).replace("{n}", "${facts.days.streak}")
        .replace("{notes}", "${facts.days.notesToday}").replace("{questions}", "${facts.days.questionsToday}")
        .replace("{subject}", lesson?.subject.orEmpty()).replace("{topic}", lesson?.topic.orEmpty()).replace("{next}", lesson?.next.orEmpty())

    val (exam, daysLeft) = facts.exam ?: (null to 0)
    if (exam != null && time != NoticeTime.Afternoon && !(time == NoticeTime.Evening && daysLeft == 0)) { // by the evening it is over
        val title = t(when (daysLeft) { 0 -> "notice_exam_today"; 1 -> "notice_exam_tomorrow"; else -> "notice_exam_days" })
        return Notice(title.replace("{exam}", exam).replace("{n}", "$daysLeft"), t(if (daysLeft <= 1) "notice_exam_near" else "notice_exam"))
    }

    // Who has been away for long hears from the app once a day, and later only twice a week
    if (facts.daysAway >= 3) {
        if (time != NoticeTime.Evening || (facts.daysAway > 7 && facts.daysAway % 4 != 0)) return null
        if (lesson != null) return Notice(say("notice_away_title"), say("notice_away"), lesson.subjectId)
    }

    val hasStudied = facts.days.notesToday + facts.days.questionsToday > 0
    when (time) {
        NoticeTime.Morning -> if (lesson != null && Math.floorMod(day, 4L) != 3L) {
            return if (lesson.next != null) Notice(say("notice_next_title"), say("notice_next"), lesson.subjectId) else Notice(say("notice_all_read_title"), say("notice_all_read"), lesson.subjectId)
        }
        NoticeTime.Afternoon -> {
            // Told once, on the day after, also to who has studied: it is about their own work
            facts.change?.let { change ->
                val key = if (change.trend == Trend.Up) "notice_up" else "notice_down"
                return Notice(t("${key}_title").replace("{subject}", change.subject.ifEmpty { t("scores_exam") }).replace("{n}", "${change.percent}"), personal(t(key), facts.name), change.subjectId)
            }
            if (hasStudied) return null
            facts.weakScore?.let { (id, subject, percent) ->
                return Notice(t("notice_score_title").replace("{subject}", subject).replace("{n}", "$percent"), t("notice_score"), id)
            }
        }
        NoticeTime.Evening -> {
            if (facts.daysAway == 1 && facts.days.streak > 1) return Notice(say("notice_streak_title"), if (lesson?.next != null) say("notice_streak_next") else t("notice_streak"), lesson?.subjectId)
            if (hasStudied) return Notice(say("notice_today_title"), say("notice_today"))
        }
    }

    val part = time.name.lowercase()
    val turn = Math.floorMod(day, if (facts.goal.isNotBlank()) 4L else 3L)
    return if (turn == 3L) Notice(say("notice_goal_title"), t("notice_goal_$part")) else Notice(say("notice_${part}_title"), t("notice_${part}_${turn + 1}"))
}

suspend fun noticeFacts(context: Context, today: Long, events: List<StudentCalendarEvent>, dao: EducationDao): NoticeFacts {
    val saved = context.getSharedPreferences("offline_study_local_cache", Context.MODE_PRIVATE)
    val lastOpened = saved.getLong("user_last_active_epoch_day", -1L)
    val exam = events.filter { it.eventType == "Exam" && !it.isCompleted && it.dateEpochDay in today..today + 7 }.minByOrNull { it.dateEpochDay }
    val language = saved.getString("user_selected_lang", "en") ?: "en"
    val percent = saved.getInt("last_score_percent", 100)
    return NoticeFacts(
        name = saved.getString("student_name", "").orEmpty(),
        goal = TranslationManager.goalIn(saved.getString("student_goal", "").orEmpty(), language),
        days = StudyDays.read(saved, today),
        daysAway = if (lastOpened < 0) 0 else (today - lastOpened).toInt().coerceAtLeast(0),
        lesson = lastLesson(saved.getString("last_studied_subject_id", null), saved.getString("last_studied_note_id", null), saved.getStringSet("read_notes_ids", null).orEmpty(), dao),
        weakScore = if (percent < 60 && today - saved.getLong("last_score_day", 0L) <= 7)
            Triple(saved.getString("last_score_subject_id", "").orEmpty(), saved.getString("last_score_subject", "").orEmpty(), percent) else null,
        exam = exam?.let { it.title.ifBlank { it.subject } to (it.dateEpochDay - today).toInt() },
        change = scoreChange(StudyLog(context), today - 1)
    )
}

/** What happened on [day], when it was clearly better or worse than before. A model exam on paper says more than one subject. */
fun scoreChange(log: StudyLog, day: Long): ScoreChange? {
    fun change(subject: String, id: String?, percents: List<Int>) = trendOf(percents)?.takeIf { it != Trend.Steady }?.let { ScoreChange(subject, id, it, percents.last()) }
    val models = log.modelExams().filter { it.family != "uat" }
    models.lastOrNull()?.takeIf { it.day == day }?.let { newest -> change("", null, models.filter { it.family == newest.family }.map { it.average.toInt() })?.let { return it } }
    val exams = log.results().filter { it.kind == "exam" }
    val newest = exams.lastOrNull { Instant.ofEpochMilli(it.at).atZone(ZoneId.systemDefault()).toLocalDate().toEpochDay() == day } ?: return null
    return change(newest.subject, newest.subjectId, exams.filter { it.subjectId == newest.subjectId && it.at <= newest.at }.map { it.percent })
}

private suspend fun lastLesson(subjectId: String?, noteId: String?, read: Set<String>, dao: EducationDao): LastLesson? {
    val subject = dao.getSubjects().first().firstOrNull { it.id == subjectId } ?: return null
    val notes = sortNotesByUnit(dao.getNotesBySubjectDirect(subject.id))
    val at = notes.indexOfFirst { it.id == noteId }
    if (at < 0) return null
    val next = (notes.drop(at + 1) + notes.take(at)).firstOrNull { it.id !in read }
    fun short(title: String) = if (title.length > 60) title.take(59).trimEnd() + "…" else title
    return LastLesson(subject.id, subject.name.substringBefore(" – "), short(notes[at].title), next?.let { short(it.title) })
}
