package com.example.ui

import kotlinx.coroutines.launch
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.CoroutineScope
import java.time.LocalDate
import com.example.data.AppDatabase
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
                return
            }

            val id = intent.getIntExtra("id", 5000)
            val time = NoticeTime.entries.firstOrNull { it.name == intent.getStringExtra("time") }
            if (time == null) {
                show(context, id, intent.getStringExtra("title") ?: "Temhiro", intent.getStringExtra("msg") ?: return)
                return
            }
            NotificationHelper.scheduleDailyStudyReminders(context) // the next one
            val result = goAsync()
            CoroutineScope(Dispatchers.IO).launch {
                try {
                    val today = LocalDate.now().toEpochDay()
                    val events = try { AppDatabase.getDatabase(context).studentToolsDao().getAllCalendarEvents().first() } catch (e: Exception) { emptyList() }
                    val (title, msg) = dailyNotice(time, today, noticeFacts(context, today, events), NotificationHelper.textsFor(context))
                    show(context, id, title, msg)
                } finally {
                    result?.finish()
                }
            }
        } catch (t: Throwable) {
            android.util.Log.e("FreeTrialReceiver", "Error in onReceive: ${t.message}", t)
        }
    }

    private fun show(context: Context, id: Int, title: String, msg: String) {
        try {
            NotificationHelper.createNotificationChannel(context)

            val mainIntent = Intent(context, MainActivity::class.java).apply {
                flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_SINGLE_TOP // keeps the page the student was on
            }
            val pendingIntent = PendingIntent.getActivity(
                context,
                id,
                mainIntent,
                PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
            )

            val builder = NotificationCompat.Builder(context, NotificationHelper.CHANNEL_ID)
                .setSmallIcon(R.drawable.ic_notice)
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
