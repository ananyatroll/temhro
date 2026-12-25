package com.example.ui

import android.content.SharedPreferences
import java.time.LocalDate

/** The days the student came to study, and what they did today. */
class StudyDays(val today: Long, val streak: Int, val longest: Int, val opened: Set<Long>, val notesToday: Int, val questionsToday: Int) {
    /** The next round number to look forward to. */
    val nextStep: Int get() = steps.firstOrNull { it > streak } ?: ((streak / 100 + 1) * 100)
    val isStep: Boolean get() = streak in steps || (streak > 0 && streak % 100 == 0)

    companion object {
        private val steps = listOf(3, 7, 14, 30, 50, 100)
        const val NOTES_GOAL = 1
        const val QUESTIONS_GOAL = 10

        /** The student's own day: in Ethiopia it starts three hours before the one in London. */
        fun today(): Long = LocalDate.now().toEpochDay()

        /** Counts today. A missed day starts the streak again. */
        fun open(prefs: SharedPreferences, today: Long = today()) {
            val last = prefs.getLong("user_last_active_epoch_day", -1L)
            // A day of difference is a flight to the west. More means that the phone's date was wrong before
            if (last == today || last == today + 1) return
            val before = prefs.getInt("user_daily_streak_count", 0)
            val streak = if (last == today - 1) before + 1 else if (last > today) before.coerceAtLeast(1) else 1
            // Older versions kept only the number, so the days before are worked out from it
            val opened = prefs.getStringSet("opened_days", null) ?: (0 until before.coerceAtMost(14)).map { "${last - it}" }.toSet()
            prefs.edit()
                .putLong("user_last_active_epoch_day", today)
                .putInt("user_daily_streak_count", streak)
                .putInt("longest_streak", maxOf(streak, before, prefs.getInt("longest_streak", 0)))
                .putStringSet("opened_days", opened.filter { it.toLong() in today - 13..today }.toSet() + "$today")
                .putInt("today_notes", 0).putInt("today_questions", 0)
                .apply()
        }

        /** [what] is "notes" or "questions". */
        fun count(prefs: SharedPreferences, what: String) {
            open(prefs) // it may be past midnight by now
            prefs.edit().putInt("today_$what", prefs.getInt("today_$what", 0) + 1).apply()
        }

        fun read(prefs: SharedPreferences, today: Long = today()): StudyDays {
            val last = prefs.getLong("user_last_active_epoch_day", -1L)
            val isToday = last == today || last == today + 1
            // After a missed day the streak is already gone
            val streak = if (isToday || last == today - 1) prefs.getInt("user_daily_streak_count", 0) else 0
            return StudyDays(
                today, streak, maxOf(streak, prefs.getInt("longest_streak", 0)), prefs.getStringSet("opened_days", emptySet()).orEmpty().map { it.toLong() }.toSet(),
                if (isToday) prefs.getInt("today_notes", 0) else 0, if (isToday) prefs.getInt("today_questions", 0) else 0
            )
        }
    }
}
