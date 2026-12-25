package com.example.ui

import android.app.AlarmManager
import android.app.NotificationChannel
import android.app.NotificationManager
import android.app.PendingIntent
import android.content.Context
import android.content.Intent
import android.os.Build
import androidx.core.app.NotificationCompat
import java.util.Calendar

object NotificationHelper {
    const val CHANNEL_ID = "academic_motivation_channel"
    private const val CHANNEL_NAME = "Study reminders"
    private const val CHANNEL_DESC = "Daily reminders, your study timer, your exams and the end of the free trial."
    private const val TIMER_ID = 2001

    /** These run while the app is closed, so the language comes from the saved settings. */
    fun textsFor(context: Context): (String) -> String {
        val lang = context.getSharedPreferences("offline_study_local_cache", Context.MODE_PRIVATE).getString("user_selected_lang", "en") ?: "en"
        return { key -> TranslationManager.get(key, lang) }
    }

    fun createNotificationChannel(context: Context) {
        try {
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
                val importance = NotificationManager.IMPORTANCE_HIGH
                val channel = NotificationChannel(CHANNEL_ID, CHANNEL_NAME, importance).apply {
                    description = CHANNEL_DESC
                    enableLights(true)
                    enableVibration(true)
                    setShowBadge(true)
                    lockscreenVisibility = NotificationCompat.VISIBILITY_PUBLIC
                }
                val notificationManager = context.getSystemService(Context.NOTIFICATION_SERVICE) as? NotificationManager
                notificationManager?.createNotificationChannel(channel)
            }
        } catch (t: Throwable) {
            android.util.Log.e("NotificationHelper", "Error creating notification channel: ${t.message}", t)
        }
    }

    fun scheduleAlarmSafely(alarmManager: AlarmManager, triggerTime: Long, pendingIntent: PendingIntent) {
        try {
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) {
                alarmManager.setAndAllowWhileIdle(AlarmManager.RTC_WAKEUP, triggerTime, pendingIntent)
            } else {
                alarmManager.set(AlarmManager.RTC_WAKEUP, triggerTime, pendingIntent)
            }
        } catch (t: Throwable) {
            try {
                alarmManager.set(AlarmManager.RTC_WAKEUP, triggerTime, pendingIntent)
            } catch (ex: Throwable) {
                android.util.Log.e("NotificationHelper", "Failed to schedule alarm: ${ex.message}", ex)
            }
        }
    }

    private fun timerEndIntent(context: Context, title: String, text: String) = PendingIntent.getBroadcast(
        context,
        TIMER_ID,
        Intent(context, FreeTrialReceiver::class.java).putExtra("title", title).putExtra("msg", text).putExtra("id", TIMER_ID),
        PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
    )

    /** Tells the student the study timer is over, also when the app is closed. */
    fun scheduleTimerEnd(context: Context, endsAt: Long, title: String, text: String) {
        val alarmManager = context.getSystemService(Context.ALARM_SERVICE) as? AlarmManager ?: return
        scheduleAlarmSafely(alarmManager, endsAt, timerEndIntent(context, title, text))
    }

    fun cancelTimerEnd(context: Context) {
        (context.getSystemService(Context.ALARM_SERVICE) as? AlarmManager)?.cancel(timerEndIntent(context, "", ""))
    }

    /** The app is open, so there is no need to wait for the phone's alarm, which can be minutes late. */
    fun endTimerNow(context: Context) {
        val existing = PendingIntent.getBroadcast(
            context, TIMER_ID, Intent(context, FreeTrialReceiver::class.java), PendingIntent.FLAG_NO_CREATE or PendingIntent.FLAG_IMMUTABLE
        ) ?: return
        (context.getSystemService(Context.ALARM_SERVICE) as? AlarmManager)?.cancel(existing)
        try {
            existing.send()
        } catch (e: PendingIntent.CanceledException) {
            android.util.Log.w("NotificationHelper", "Timer notification was already sent", e)
        }
    }

    fun scheduleDailyStudyReminders(context: Context) {
        try {
            createNotificationChannel(context)
            val alarmManager = context.getSystemService(Context.ALARM_SERVICE) as? AlarmManager ?: return

            NoticeTime.entries.forEachIndexed { index, time ->
                val calendar = Calendar.getInstance().apply {
                    timeInMillis = System.currentTimeMillis()
                    set(Calendar.HOUR_OF_DAY, time.hour)
                    set(Calendar.MINUTE, 0)
                    set(Calendar.SECOND, 0)
                    set(Calendar.MILLISECOND, 0)
                    if (timeInMillis <= System.currentTimeMillis()) {
                        add(Calendar.DAY_OF_YEAR, 1)
                    }
                }

                val intent = Intent(context, FreeTrialReceiver::class.java).apply {
                    putExtra("time", time.name)
                    putExtra("id", 8000 + index)
                }
                val pendingIntent = PendingIntent.getBroadcast(
                    context,
                    8000 + index,
                    intent,
                    PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
                )

                scheduleAlarmSafely(alarmManager, calendar.timeInMillis, pendingIntent)
            }
        } catch (t: Throwable) {
            android.util.Log.e("NotificationHelper", "Error scheduling daily reminders: ${t.message}", t)
        }
    }

    fun scheduleFreeTrialNotifications(context: Context, activatedAtMillis: Long) {
        try {
            createNotificationChannel(context)
            val alarmManager = context.getSystemService(Context.ALARM_SERVICE) as? AlarmManager ?: return
            val trialDurationMillis = 72L * 3600L * 1000L
            val expiresAt = activatedAtMillis + trialDurationMillis

            val t = textsFor(context)
            val hoursLeft = listOf(48, 24, 5, 1)
            // An older version of the app planned eleven of these
            repeat(11) { index ->
                PendingIntent.getBroadcast(context, 5000 + index, Intent(context, FreeTrialReceiver::class.java), PendingIntent.FLAG_NO_CREATE or PendingIntent.FLAG_IMMUTABLE)?.let(alarmManager::cancel)
            }

            val now = System.currentTimeMillis()

            hoursLeft.forEachIndexed { index, hours ->
                val triggerTime = expiresAt - hours * 3_600_000L
                val timeLeft = t(if (hours == 1) "time_hour" else "time_hours").replace("{n}", "$hours")
                if (triggerTime > now) {
                    val intent = Intent(context, FreeTrialReceiver::class.java).apply {
                        putExtra("title", t("notice_trial_title").replace("{time}", timeLeft))
                        putExtra("msg", t(if (hours > 5) "notice_trial" else "notice_trial_last"))
                        putExtra("id", 5000 + index)
                    }
                    val pendingIntent = PendingIntent.getBroadcast(
                        context,
                        5000 + index,
                        intent,
                        PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
                    )
                    scheduleAlarmSafely(alarmManager, triggerTime, pendingIntent)
                }
            }
        } catch (t: Throwable) {
            android.util.Log.e("NotificationHelper", "Error scheduling free trial notifications: ${t.message}", t)
        }
    }
}
