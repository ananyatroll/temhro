package com.example.ui.widgets

import android.app.PendingIntent
import android.appwidget.AppWidgetManager
import android.appwidget.AppWidgetProvider
import android.content.BroadcastReceiver
import android.content.ComponentName
import android.content.Context
import android.content.Intent
import android.os.Build
import android.os.Bundle
import android.os.SystemClock
import android.view.View
import android.widget.RemoteViews
import com.example.MainActivity
import com.example.R
import com.example.data.AppDatabase
import com.example.data.StudentToolsRepository
import com.example.ui.NotificationHelper
import com.example.ui.NoticeFacts
import com.example.ui.StudyDays
import com.example.ui.components.widgetBackdrop
import com.example.ui.noticeFacts
import com.example.ui.tools.TimerStore
import com.example.ui.tools.clockText
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch

/** The study timer on the home screen of the phone. */
class TimerWidget : AppWidgetProvider() {
    override fun onUpdate(context: Context, manager: AppWidgetManager, ids: IntArray) = StudyWidgets.refreshTimer(context)
    override fun onAppWidgetOptionsChanged(context: Context, manager: AppWidgetManager, id: Int, options: Bundle) = StudyWidgets.refreshTimer(context)

    override fun onReceive(context: Context, intent: Intent) {
        when (intent.action) {
            StudyWidgets.START -> {
                val timer = TimerStore.read(TimerStore.prefs(context))
                if (!timer.isDone(System.currentTimeMillis())) TimerStore.start(context)
                // It ended while the app was closed: that time counts before a new one starts
                else work(context) {
                    StudentToolsRepository(AppDatabase.getDatabase(context).studentToolsDao()).logStudySession(timer.subject, timer.minutes, timer.endsAt!!)
                    TimerStore.reset(context)
                    TimerStore.start(context)
                }
            }
            StudyWidgets.PAUSE -> if (!TimerStore.read(TimerStore.prefs(context)).isDone(System.currentTimeMillis())) TimerStore.pause(context)
            StudyWidgets.RESET -> if (!TimerStore.read(TimerStore.prefs(context)).isDone(System.currentTimeMillis())) TimerStore.reset(context)
            else -> super.onReceive(context, intent)
        }
    }
}

/** The day of the student on the home screen of the phone: the streak, what is done today, and what comes next. */
class TodayWidget : AppWidgetProvider() {
    override fun onUpdate(context: Context, manager: AppWidgetManager, ids: IntArray) = work(context) { StudyWidgets.drawToday(context) }
    override fun onAppWidgetOptionsChanged(context: Context, manager: AppWidgetManager, id: Int, options: Bundle) = work(context) { StudyWidgets.drawToday(context) }
}

private fun BroadcastReceiver.work(context: Context, job: suspend () -> Unit) {
    val result: BroadcastReceiver.PendingResult? = goAsync()
    CoroutineScope(Dispatchers.IO).launch {
        try {
            job()
        } catch (e: Exception) { // an old picture is better than "the app has stopped"
            android.util.Log.e("StudyWidgets", "Widget of ${context.packageName} not updated", e)
        } finally {
            result?.finish()
        }
    }
}

object StudyWidgets {
    const val START = "com.example.widget.START"
    const val PAUSE = "com.example.widget.PAUSE"
    const val RESET = "com.example.widget.RESET"

    private fun ids(context: Context, widget: Class<*>): IntArray =
        AppWidgetManager.getInstance(context)?.getAppWidgetIds(ComponentName(context, widget)) ?: IntArray(0) // some phones have no widgets

    fun refresh(context: Context) {
        refreshTimer(context)
        if (runCatching { ids(context, TodayWidget::class.java).isEmpty() }.getOrDefault(true)) return
        CoroutineScope(Dispatchers.IO).launch { runCatching { drawToday(context) } }
    }

    fun refreshTimer(context: Context) {
        runCatching { ids(context, TimerWidget::class.java).forEach { id -> AppWidgetManager.getInstance(context).updateAppWidget(id, timerViews(context, sizeOf(context, id))) } }
    }

    suspend fun drawToday(context: Context) {
        val ids = ids(context, TodayWidget::class.java)
        if (ids.isEmpty()) return
        val database = AppDatabase.getDatabase(context)
        val facts = noticeFacts(context, StudyDays.today(), database.studentToolsDao().getAllCalendarEvents().first(), database.educationDao())
        ids.forEach { id -> AppWidgetManager.getInstance(context).updateAppWidget(id, todayViews(context, facts, sizeOf(context, id))) }
    }

    /** Asks the phone to put a widget on its home screen. False when the student has to do it by hand. */
    fun offer(context: Context, widget: Class<*>): Boolean {
        val manager = AppWidgetManager.getInstance(context) ?: return false
        return Build.VERSION.SDK_INT >= Build.VERSION_CODES.O && manager.isRequestPinAppWidgetSupported && manager.requestPinAppWidget(ComponentName(context, widget), null, null)
    }

    private fun sizeOf(context: Context, id: Int): Pair<Int, Int> {
        val options = AppWidgetManager.getInstance(context).getAppWidgetOptions(id)
        return options.getInt(AppWidgetManager.OPTION_APPWIDGET_MIN_WIDTH) to options.getInt(AppWidgetManager.OPTION_APPWIDGET_MAX_HEIGHT)
    }

    private fun RemoteViews.dress(context: Context, size: Pair<Int, Int>, inks: List<Int>, mutedInks: List<Int>): Boolean {
        val isDark = TimerStore.prefs(context).getBoolean("user_is_dark_theme", false)
        val density = context.resources.displayMetrics.density
        val (width, height) = size.let { (w, h) -> (if (w > 0) w else 250) to (if (h > 0) h else 130) }
        setImageViewBitmap(R.id.widget_back, widgetBackdrop((width * density).toInt(), (height * density).toInt(), isDark, 24 * density))
        inks.forEach { setTextColor(it, if (isDark) 0xFFF8FAFC.toInt() else 0xFF0F172A.toInt()) }
        mutedInks.forEach { setTextColor(it, if (isDark) 0xFFABB8CA.toInt() else 0xFF475569.toInt()) }
        return isDark
    }

    private fun open(context: Context, code: Int, extra: String?, value: String?): PendingIntent = PendingIntent.getActivity(
        context, code,
        Intent(context, MainActivity::class.java).setFlags(Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_SINGLE_TOP).apply { if (extra != null) putExtra(extra, value) },
        PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
    )

    private fun tell(context: Context, code: Int, action: String): PendingIntent =
        PendingIntent.getBroadcast(context, code, Intent(context, TimerWidget::class.java).setAction(action), PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE)

    fun timerViews(context: Context, size: Pair<Int, Int> = 0 to 0): RemoteViews {
        val t = NotificationHelper.textsFor(context)
        val now = System.currentTimeMillis()
        val timer = TimerStore.read(TimerStore.prefs(context)).let { if (it.isDone(now)) it.reset() else it }
        return RemoteViews(context.packageName, R.layout.widget_timer).apply {
            val isDark = dress(context, size, listOf(R.id.widget_clock, R.id.widget_clock_still), listOf(R.id.widget_title))
            setViewVisibility(R.id.widget_title, if (size.second in 1..129) View.GONE else View.VISIBLE) // the smallest size keeps the clock and the button
            setTextViewText(R.id.widget_title, timer.subject.ifEmpty { t("timer_title") })
            // The phone counts by itself, so nothing has to wake up for each second
            setViewVisibility(R.id.widget_clock, if (timer.isRunning) View.VISIBLE else View.GONE)
            setViewVisibility(R.id.widget_clock_still, if (timer.isRunning) View.GONE else View.VISIBLE)
            setChronometerCountDown(R.id.widget_clock, true)
            setChronometer(R.id.widget_clock, SystemClock.elapsedRealtime() + timer.leftAt(now), null, timer.isRunning)
            setTextViewText(R.id.widget_clock_still, clockText(timer.leftAt(now)))
            setTextViewText(R.id.widget_button, t(if (timer.isRunning) "timer_pause_btn" else if (timer.isStarted) "timer_resume" else "timer_start"))
            setOnClickPendingIntent(R.id.widget_button, if (timer.isRunning) tell(context, 7002, PAUSE) else tell(context, 7001, START))
            setViewVisibility(R.id.widget_reset, if (timer.isStarted) View.VISIBLE else View.GONE)
            setInt(R.id.widget_reset, "setColorFilter", if (isDark) 0xFFF8FAFC.toInt() else 0xFF0F172A.toInt())
            setContentDescription(R.id.widget_reset, t("timer_reset"))
            setOnClickPendingIntent(R.id.widget_reset, tell(context, 7003, RESET))
            setOnClickPendingIntent(android.R.id.background, open(context, 7004, "tool", "timer_tasks"))
        }
    }

    fun todayViews(context: Context, facts: NoticeFacts, size: Pair<Int, Int> = 0 to 0): RemoteViews {
        val t = NotificationHelper.textsFor(context)
        val days = facts.days
        return RemoteViews(context.packageName, R.layout.widget_today).apply {
            dress(context, size, listOf(R.id.widget_streak, R.id.widget_note, R.id.widget_questions), listOf(R.id.widget_streak_label, R.id.widget_next, R.id.widget_count))
            setTextViewText(R.id.widget_streak, "${days.streak}")
            setTextViewText(R.id.widget_streak_label, t("streak_label"))
            fun mark(isDone: Boolean) = if (isDone) R.drawable.widget_done else R.drawable.widget_open
            setTextViewText(R.id.widget_note, t("streak_goal_note"))
            setTextViewCompoundDrawables(R.id.widget_note, mark(days.notesToday >= StudyDays.NOTES_GOAL), 0, 0, 0)
            setTextViewText(R.id.widget_questions, t("streak_goal_questions").replace("{n}", "${StudyDays.QUESTIONS_GOAL}"))
            setTextViewCompoundDrawables(R.id.widget_questions, mark(days.questionsToday >= StudyDays.QUESTIONS_GOAL), 0, 0, 0)
            setTextViewText(R.id.widget_count, "${days.questionsToday.coerceAtMost(StudyDays.QUESTIONS_GOAL)}/${StudyDays.QUESTIONS_GOAL}")
            val next = facts.exam?.let { (exam, left) ->
                t(when (left) { 0 -> "notice_exam_today"; 1 -> "notice_exam_tomorrow"; else -> "notice_exam_days" }).replace("{exam}", exam).replace("{n}", "$left")
            } ?: facts.lesson?.let { it.next ?: it.subject }
            setViewVisibility(R.id.widget_next, if (next == null) View.GONE else View.VISIBLE)
            setTextViewText(R.id.widget_next, next.orEmpty())
            setContentDescription(R.id.widget_study, t("streak_study"))
            setOnClickPendingIntent(R.id.widget_study, open(context, 7005, "subject", facts.lesson?.subjectId))
            setOnClickPendingIntent(android.R.id.background, open(context, 7006, null, null))
        }
    }
}
