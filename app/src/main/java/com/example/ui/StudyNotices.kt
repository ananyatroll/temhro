package com.example.ui

import android.content.Context
import com.example.data.StudentCalendarEvent
import com.example.ui.components.personal

/** What a reminder knows about the student. */
class NoticeFacts(
    val name: String, val goal: String, val streak: Int, val openedToday: Boolean,
    /** The next exam in the student's own calendar, and how many days are left. */
    val exam: Pair<String, Int>? = null
)

enum class NoticeTime(val hour: Int) { Morning(8), Afternoon(14), Evening(20) }

/** The title and the words of a daily reminder. They are chosen when it is shown, so they are never out of date. */
fun dailyNotice(time: NoticeTime, day: Long, facts: NoticeFacts, t: (String) -> String): Pair<String, String> {
    fun say(key: String) = personal(t(key), facts.name).replace("{goal}", facts.goal).replace("{n}", "${facts.streak}")

    val (exam, daysLeft) = facts.exam ?: (null to 0)
    if (exam != null && time != NoticeTime.Afternoon) {
        val title = t(when (daysLeft) { 0 -> "notice_exam_today"; 1 -> "notice_exam_tomorrow"; else -> "notice_exam_days" })
        return title.replace("{exam}", exam).replace("{n}", "$daysLeft") to t(if (daysLeft <= 1) "notice_exam_near" else "notice_exam")
    }
    if (time == NoticeTime.Evening && facts.streak > 1) {
        return if (facts.openedToday) say("notice_streak_safe_title") to t("notice_streak_safe") else say("notice_streak_title") to t("notice_streak")
    }
    val part = time.name.lowercase()
    val hasGoal = facts.goal.isNotBlank()
    val turn = Math.floorMod(day, if (hasGoal) 4L else 3L)
    return if (turn == 3L) say("notice_goal_title") to t("notice_goal_$part") else say("notice_${part}_title") to t("notice_${part}_${turn + 1}")
}

fun noticeFacts(context: Context, today: Long, events: List<StudentCalendarEvent>): NoticeFacts {
    val saved = context.getSharedPreferences("offline_study_local_cache", Context.MODE_PRIVATE)
    val lastOpened = saved.getLong("user_last_active_epoch_day", -1L)
    val exam = events.filter { it.eventType == "Exam" && !it.isCompleted && it.dateEpochDay in today..today + 7 }.minByOrNull { it.dateEpochDay }
    return NoticeFacts(
        name = saved.getString("student_name", "").orEmpty(),
        goal = saved.getString("student_goal", "").orEmpty(),
        // After a missed day the streak is already gone
        streak = if (lastOpened >= today - 1) saved.getInt("user_daily_streak_count", 1) else 0,
        openedToday = lastOpened == today,
        exam = exam?.let { it.title.ifBlank { it.subject } to (it.dateEpochDay - today).toInt() }
    )
}
