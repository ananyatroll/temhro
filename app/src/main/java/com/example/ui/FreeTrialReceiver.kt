package com.example.ui

import android.graphics.BitmapFactory
import kotlinx.coroutines.launch
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.CoroutineScope
import java.time.LocalDate
import com.example.data.AppDatabase
import com.example.data.StudentToolsRepository
import com.example.ui.tools.TimerStore
import com.example.R
import android.app.NotificationManager
import android.app.PendingIntent
import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import androidx.core.app.NotificationCompat
import com.example.MainActivity

class FreeTrialReceiver : BroadcastReceiver() {
    override fun onReceive(context: Context, intent: Intent) {
        try {
            val action = intent.action
            if (action == Intent.ACTION_BOOT_COMPLETED || action == Intent.ACTION_MY_PACKAGE_REPLACED) {
                val prefs = context.getSharedPreferences("offline_study_local_cache", Context.MODE_PRIVATE)
                val activatedAt = prefs.getLong("free_trial_activated_at", 0L)
                if (activatedAt > 0L) {
                    NotificationHelper.scheduleFreeTrialNotifications(context, activatedAt)
                }
                NotificationHelper.scheduleDailyStudyReminders(context)
                val timerEndsAt = prefs.getLong("timer_ends_at", 0L)
                if (timerEndsAt > System.currentTimeMillis()) {
                    val t = NotificationHelper.textsFor(context)
                    NotificationHelper.scheduleTimerEnd(context, timerEndsAt, t("timer_done"), t("timer_done_note").replace("{n}", "${prefs.getInt("timer_minutes", 25)}"))
                }
                return
            }

            val id = intent.getIntExtra("id", 5000)
            if (!endTimer(context)) com.example.ui.widgets.StudyWidgets.refresh(context) // a new part of the day begins
            // The words are made now, in the language the student uses today
            val hours = intent.getIntExtra("trial_hours", 0)
            if (hours > 0) {
                val t = NotificationHelper.textsFor(context)
                val left = t(if (hours == 1) "time_hour" else "time_hours").replace("{n}", "$hours")
                inBackground {
                    // Who has paid in the meantime has nothing that locks
                    if (AppDatabase.getDatabase(context).educationDao().getUserProgressDirect()?.paymentStatus != "approved")
                        show(context, id, t("notice_trial_title").replace("{time}", left), t(if (hours > 5) "notice_trial" else "notice_trial_last"))
                }
                return
            }
            val time = NoticeTime.entries.firstOrNull { it.name == intent.getStringExtra("time") }
            if (time == null) {
                show(context, id, intent.getStringExtra("title") ?: "Temhiro", intent.getStringExtra("msg") ?: return)
                return
            }
            NotificationHelper.scheduleDailyStudyReminders(context) // the next one
            inBackground {
                val today = LocalDate.now().toEpochDay()
                val database = AppDatabase.getDatabase(context)
                val events = try { database.studentToolsDao().getAllCalendarEvents().first() } catch (e: Exception) { emptyList() }
                val facts = noticeFacts(context, today, events, database.educationDao())
                dailyNotice(time, today, facts, NotificationHelper.textsFor(context))?.let { show(context, id, it.title, it.text, it.subjectId) }
            }
        } catch (t: Throwable) {
            android.util.Log.e("FreeTrialReceiver", "Error in onReceive: ${t.message}", t)
        }
    }

    /** The app may be closed: the time counts now, and the timer goes back to its start in the app and on the widget. */
    private fun endTimer(context: Context): Boolean {
        val timer = TimerStore.read(TimerStore.prefs(context))
        if (!timer.isDone(System.currentTimeMillis())) return false
        inBackground {
            StudentToolsRepository(AppDatabase.getDatabase(context).studentToolsDao()).logStudySession(timer.subject, timer.minutes, timer.endsAt!!)
            TimerStore.reset(context)
            com.example.ui.widgets.StudyWidgets.refresh(context)
        }
        return true
    }

    private fun inBackground(work: suspend () -> Unit) {
        val result = goAsync()
        CoroutineScope(Dispatchers.IO).launch {
            try {
                work()
            } catch (e: Exception) { // no reminder is better than "the app has stopped"
                android.util.Log.e("FreeTrialReceiver", "Reminder not shown", e)
            } finally {
                result?.finish()
            }
        }
    }

    private fun show(context: Context, id: Int, title: String, msg: String, subjectId: String? = null) {
        try {
            NotificationHelper.createNotificationChannel(context)

            val mainIntent = Intent(context, MainActivity::class.java).apply {
                flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_SINGLE_TOP // keeps the page the student was on
                putExtra("subject", subjectId)
            }
            val pendingIntent = PendingIntent.getActivity(
                context,
                id,
                mainIntent,
                PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
            )

            val builder = NotificationCompat.Builder(context, NotificationHelper.CHANNEL_ID)
                .setSmallIcon(R.drawable.ic_notice)
                .setLargeIcon(BitmapFactory.decodeResource(context.resources, R.drawable.img_app_icon))
                .setColor(0xFF047857.toInt())
                .setContentTitle(title)
                .setContentText(msg)
                .setStyle(NotificationCompat.BigTextStyle().bigText(msg))
                .setPriority(NotificationCompat.PRIORITY_HIGH)
                .setDefaults(NotificationCompat.DEFAULT_ALL)
                .setVisibility(NotificationCompat.VISIBILITY_PUBLIC)
                .setContentIntent(pendingIntent)
                .setAutoCancel(true)

            val notificationManager = context.getSystemService(Context.NOTIFICATION_SERVICE) as? NotificationManager
            notificationManager?.notify(id, builder.build())
        } catch (t: Throwable) {
            android.util.Log.e("FreeTrialReceiver", "Error showing a notification: ${t.message}", t)
        }
    }
}
