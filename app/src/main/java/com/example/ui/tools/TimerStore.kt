package com.example.ui.tools

import android.content.Context
import android.content.SharedPreferences
import com.example.ui.NotificationHelper
import com.example.ui.widgets.StudyWidgets

/** The one study timer. The app and the widget on the home screen both start and stop this one. */
object TimerStore {
    fun prefs(context: Context): SharedPreferences = context.getSharedPreferences("offline_study_local_cache", Context.MODE_PRIVATE)

    fun read(prefs: SharedPreferences) = FocusTimer(
        subject = prefs.getString("timer_subject", "") ?: "",
        minutes = prefs.getInt("timer_minutes", 25),
        leftMs = prefs.getLong("timer_left", 25 * 60_000L),
        endsAt = prefs.getLong("timer_ends_at", 0L).takeIf { it > 0L }
    )

    fun write(context: Context, timer: FocusTimer): FocusTimer {
        prefs(context).edit()
            .putString("timer_subject", timer.subject)
            .putInt("timer_minutes", timer.minutes)
            .putLong("timer_left", timer.leftMs)
            .putLong("timer_ends_at", timer.endsAt ?: 0L)
            .apply()
        StudyWidgets.refreshTimer(context)
        return timer
    }

    fun start(context: Context): FocusTimer {
        val timer = write(context, read(prefs(context)).start(System.currentTimeMillis()))
        val t = NotificationHelper.textsFor(context)
        NotificationHelper.scheduleTimerEnd(context, timer.endsAt!!, t("timer_done"), t("timer_done_note").replace("{n}", "${timer.minutes}"))
        return timer
    }

    fun pause(context: Context): FocusTimer {
        NotificationHelper.cancelTimerEnd(context)
        return write(context, read(prefs(context)).pause(System.currentTimeMillis()))
    }

    fun reset(context: Context): FocusTimer {
        NotificationHelper.cancelTimerEnd(context)
        return write(context, read(prefs(context)).reset())
    }
}
