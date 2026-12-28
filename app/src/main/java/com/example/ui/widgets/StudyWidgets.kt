package com.example.ui.widgets

import android.graphics.Bitmap
import android.graphics.Canvas
import androidx.compose.ui.graphics.toArgb
import com.example.data.StudyDay
import com.example.data.StudyLog
import com.example.ui.components.mapColors
import android.app.AlarmManager
import android.app.PendingIntent
import android.appwidget.AppWidgetManager
import android.appwidget.AppWidgetProvider
import android.content.BroadcastReceiver
import android.content.ComponentName
import android.content.Context
import android.content.Intent
import android.graphics.Paint
import android.net.Uri
import android.os.Build
import android.os.Bundle
import android.os.SystemClock
import android.view.View
import android.widget.RemoteViews
import com.example.MainActivity
import com.example.R
import com.example.data.AppDatabase
import com.example.data.StudentToolsRepository
import com.example.data.StudyTask
import com.example.ui.NotificationHelper
import com.example.ui.LastLesson
import com.example.ui.StudyDays
import com.example.ui.components.widgetBackdrop
import com.example.ui.noticeFacts
import com.example.ui.screens.dayText
import com.example.ui.tools.FocusTimer
import com.example.ui.tools.TimerStore
import com.example.ui.tools.clockText
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch
import kotlinx.coroutines.sync.Mutex
import kotlinx.coroutines.sync.withLock
import java.time.DayOfWeek
import java.time.LocalDate
import java.time.ZoneId
import java.time.format.TextStyle
import java.time.temporal.TemporalAdjusters
import java.util.Locale

/** The study timer on the home screen of the phone. */
class TimerWidget : AppWidgetProvider() {
    override fun onUpdate(context: Context, manager: AppWidgetManager, ids: IntArray) = work(context) { StudyWidgets.drawTimer(context) }
    override fun onAppWidgetOptionsChanged(context: Context, manager: AppWidgetManager, id: Int, options: Bundle) = work(context) { StudyWidgets.drawTimer(context) }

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
            StudyWidgets.LONGER -> TimerStore.read(TimerStore.prefs(context)).let { timer ->
                if (!timer.isStarted) TimerStore.write(context, FocusTimer(timer.subject, if (timer.minutes >= 90) 5 else timer.minutes + 5))
            }
            StudyWidgets.RESET -> if (!TimerStore.read(TimerStore.prefs(context)).isDone(System.currentTimeMillis())) TimerStore.reset(context)
            StudyWidgets.LEVEL -> work(context) { StudyWidgets.drawTimer(context) }
            else -> super.onReceive(context, intent)
        }
    }
}

/** The streak, what is left to do today, the next exam and the next lesson. */
class TodayWidget : DataWidget()

/** The streak alone, small: is it safe today, or does it end tonight? */
class StreakWidget : DataWidget()

/** One square for every day: the more was studied, the greener it is. */
class MapWidget : DataWidget()

/** The student's own tasks. A tap on the circle ticks one off without opening the app. */
class TasksWidget : DataWidget() {
    override fun onReceive(context: Context, intent: Intent) {
        val id = intent.getStringExtra("task")
        if (intent.action != StudyWidgets.TICK || id == null) return super.onReceive(context, intent)
        work(context) {
            val isDone = intent.getBooleanExtra("done", true)
            AppDatabase.getDatabase(context).studentToolsDao().updateTaskCompletion(id, isDone)
            // It stays in sight with its tick, so a wrong tap can be taken back
            TimerStore.prefs(context).edit().putString("widget_ticked", if (isDone) id else null).apply()
            StudyWidgets.drawDay(context)
        }
    }

    override fun onUpdate(context: Context, manager: AppWidgetManager, ids: IntArray) {
        TimerStore.prefs(context).edit().remove("widget_ticked").apply()
        super.onUpdate(context, manager, ids)
    }
}

abstract class DataWidget : AppWidgetProvider() {
    override fun onUpdate(context: Context, manager: AppWidgetManager, ids: IntArray) = work(context) { StudyWidgets.drawDay(context) }
    override fun onAppWidgetOptionsChanged(context: Context, manager: AppWidgetManager, id: Int, options: Bundle) = work(context) { StudyWidgets.drawDay(context) }
}

/** What the widgets show. All of it is what the student did or wrote down. */
class WidgetDay(val days: StudyDays, val hasOpenedToday: Boolean, val exam: Pair<String, Int>?, val lesson: LastLesson?, val tasks: List<StudyTask>)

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
    const val LONGER = "com.example.widget.LONGER"
    const val TICK = "com.example.widget.TICK"
    const val LEVEL = "com.example.widget.LEVEL"

    private val dayWidgets = listOf(TodayWidget::class.java, StreakWidget::class.java, TasksWidget::class.java, MapWidget::class.java)

    private fun ids(context: Context, widget: Class<*>): IntArray =
        AppWidgetManager.getInstance(context)?.getAppWidgetIds(ComponentName(context, widget)) ?: IntArray(0) // some phones have no widgets

    private fun later(work: suspend () -> Unit) {
        CoroutineScope(Dispatchers.IO).launch { runCatching { work() }.onFailure { android.util.Log.e("StudyWidgets", "Widget not updated", it) } }
    }

    fun refresh(context: Context) {
        refreshTimer(context)
        if (runCatching { dayWidgets.any { ids(context, it).isNotEmpty() } }.getOrDefault(false)) later { drawDay(context) }
    }

    fun refreshTimer(context: Context) {
        if (runCatching { ids(context, TimerWidget::class.java).isNotEmpty() }.getOrDefault(false)) later { drawTimer(context) }
    }

    fun refreshMap(context: Context) {
        if (runCatching { ids(context, MapWidget::class.java).isNotEmpty() }.getOrDefault(false)) later { drawDay(context) }
    }

    // Two pictures made at the same time could end with the older one on top
    private val drawing = Mutex()

    suspend fun drawTimer(context: Context) = drawing.withLock {
        val monday = LocalDate.now().with(TemporalAdjusters.previousOrSame(DayOfWeek.MONDAY)).atStartOfDay(ZoneId.systemDefault()).toInstant().toEpochMilli()
        val minutes = AppDatabase.getDatabase(context).studentToolsDao().getAllStudySessions().first().filter { it.timestamp >= monday }.sumOf { it.durationMinutes }
        draw(context, TimerWidget::class.java) { timerViews(context, minutes, it) }
        // The water sinks while the time runs. This never wakes the phone: it is done when somebody can look
        val timer = TimerStore.read(TimerStore.prefs(context))
        if (timer.isRunning && ids(context, TimerWidget::class.java).isNotEmpty()) context.getSystemService(AlarmManager::class.java)
            ?.set(AlarmManager.ELAPSED_REALTIME, SystemClock.elapsedRealtime() + minOf((timer.minutes * 60_000L / 20).coerceAtLeast(60_000L), timer.leftAt(System.currentTimeMillis()) + 500L), tell(context, 7013, LEVEL))
    }

    suspend fun drawDay(context: Context) = drawing.withLock {
        val day = readDay(context)
        draw(context, TodayWidget::class.java) { todayViews(context, day, it) }
        draw(context, StreakWidget::class.java) { streakViews(context, day, it) }
        draw(context, TasksWidget::class.java) { taskViews(context, day, it) }
        if (ids(context, MapWidget::class.java).isNotEmpty()) {
            val days = StudyLog.withTimer(StudyLog(context).days(), AppDatabase.getDatabase(context).studentToolsDao().getAllStudySessions().first())
            draw(context, MapWidget::class.java) { mapViews(context, days, it) }
        }
    }

    private fun draw(context: Context, widget: Class<*>, views: (Pair<Int, Int>) -> RemoteViews) =
        ids(context, widget).forEach { id -> AppWidgetManager.getInstance(context).updateAppWidget(id, views(sizeOf(context, id))) }

    suspend fun readDay(context: Context): WidgetDay {
        val today = StudyDays.today()
        val prefs = TimerStore.prefs(context)
        val database = AppDatabase.getDatabase(context)
        val events = database.studentToolsDao().getAllCalendarEvents().first()
        val exam = events.filter { it.eventType == "Exam" && !it.isCompleted && it.dateEpochDay >= today }.minByOrNull { it.dateEpochDay }
        val ticked = prefs.getString("widget_ticked", null)
        return WidgetDay(
            StudyDays.read(prefs, today),
            hasOpenedToday = prefs.getLong("user_last_active_epoch_day", -1L) >= today,
            exam = exam?.let { it.title.ifBlank { it.subject } to (it.dateEpochDay - today).toInt() },
            lesson = noticeFacts(context, today, emptyList(), database.educationDao()).lesson,
            tasks = database.studentToolsDao().getAllTasks().first().filter { !it.isCompleted || it.id == ticked }.sortedBy { it.dueDateEpochDay }
        )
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

    private fun RemoteViews.dress(context: Context, size: Pair<Int, Int>, inks: List<Int>, mutedInks: List<Int>, water: Float = 0f, isWarm: Boolean = false): Boolean {
        val isDark = TimerStore.prefs(context).getBoolean("user_is_dark_theme", false)
        val density = context.resources.displayMetrics.density
        val (width, height) = size.let { (w, h) -> (if (w > 0) w else 250) to (if (h > 0) h else 130) }
        setImageViewBitmap(R.id.widget_back, widgetBackdrop((width * density).toInt(), (height * density).toInt(), isDark, 28 * density, water, isWarm))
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

    fun timerViews(context: Context, weekMinutes: Int, size: Pair<Int, Int> = 0 to 0): RemoteViews {
        val t = NotificationHelper.textsFor(context)
        val now = System.currentTimeMillis()
        val timer = TimerStore.read(TimerStore.prefs(context)).let { if (it.isDone(now)) it.reset() else it }
        return RemoteViews(context.packageName, R.layout.widget_timer).apply {
            val isDark = dress(context, size, listOf(R.id.widget_clock, R.id.widget_clock_still, R.id.widget_longer), listOf(R.id.widget_title, R.id.widget_week), water = timer.leftAt(now) / (timer.minutes * 60_000f))
            setInt(R.id.widget_longer, "setBackgroundResource", if (isDark) R.drawable.widget_glass_dark else R.drawable.widget_glass)
            setViewVisibility(R.id.widget_title, if (size.second in 1..129) View.GONE else View.VISIBLE) // the smallest size keeps the clock and the button
            setTextViewText(R.id.widget_title, timer.subject.ifEmpty { t("timer_title") })
            val goal = TimerStore.prefs(context).getInt("week_goal_hours", 7)
            setViewVisibility(R.id.widget_week, if (size.second in 1..149) View.GONE else View.VISIBLE)
            setTextViewText(R.id.widget_week, t("widget_week").replace("{done}", String.format(Locale.US, "%.1f", weekMinutes / 60.0)).replace("{total}", "$goal"))
            setViewVisibility(R.id.widget_longer, if (timer.isStarted) View.GONE else View.VISIBLE)
            setContentDescription(R.id.widget_longer, t("minutes_n").replace("{n}", "+5"))
            setOnClickPendingIntent(R.id.widget_longer, tell(context, 7007, LONGER))
            // The phone counts by itself, so nothing has to wake up for each second. It leaves out the part of a second that the app rounds up
            setViewVisibility(R.id.widget_clock, if (timer.isRunning) View.VISIBLE else View.GONE)
            setViewVisibility(R.id.widget_clock_still, if (timer.isRunning) View.GONE else View.VISIBLE)
            setChronometerCountDown(R.id.widget_clock, true)
            setChronometer(R.id.widget_clock, SystemClock.elapsedRealtime() + timer.leftAt(System.currentTimeMillis()) + 999L, null, timer.isRunning)
            setTextViewText(R.id.widget_clock_still, clockText(timer.leftAt(now)))
            setTextViewText(R.id.widget_button, t(if (timer.isRunning) "timer_pause_btn" else if (timer.isStarted) "timer_resume" else "timer_start"))
            setOnClickPendingIntent(R.id.widget_button, if (timer.isRunning) tell(context, 7002, PAUSE) else tell(context, 7001, START))
            setViewVisibility(R.id.widget_reset, if (timer.isStarted) View.VISIBLE else View.GONE)
            setInt(R.id.widget_reset, "setColorFilter", if (isDark) 0xFFF8FAFC.toInt() else 0xFF0F172A.toInt())
            setContentDescription(R.id.widget_reset, t("timer_reset"))
            setOnClickPendingIntent(R.id.widget_reset, tell(context, 7003, RESET))
            setOnClickPendingIntent(android.R.id.background, open(context, 7004, "tool", "timer"))
        }
    }

    fun mapViews(context: Context, days: Map<Long, StudyDay>, size: Pair<Int, Int> = 0 to 0): RemoteViews {
        val t = NotificationHelper.textsFor(context)
        val today = StudyDays.today()
        val studied = days.count { (day, what) -> day > today - 365 && what.level > 0 }
        return RemoteViews(context.packageName, R.layout.widget_map).apply {
            val isDark = dress(context, size, listOf(R.id.widget_title), listOf(R.id.widget_state), water = 0f)
            val hasTitle = size.second !in 1..119
            setViewVisibility(R.id.widget_title, if (hasTitle) View.VISIBLE else View.GONE)
            setTextViewText(R.id.widget_title, t("map_title"))
            setViewVisibility(R.id.widget_state, if (hasTitle && size.first !in 1..199) View.VISIBLE else View.GONE)
            setTextViewText(R.id.widget_state, t("map_days").replace("{n}", "$studied"))
            setImageViewBitmap(R.id.widget_map, mapPicture(context, days, today, isDark, (if (size.first > 0) size.first else 250) - 28, (if (size.second > 0) size.second else 130) - if (hasTitle) 52 else 28))
            setContentDescription(R.id.widget_map, t("map_days").replace("{n}", "$studied"))
            setOnClickPendingIntent(android.R.id.background, open(context, 7014, "tool", "history"))
        }
    }

    /** As many weeks as fit, the newest at the right. */
    private fun mapPicture(context: Context, days: Map<Long, StudyDay>, today: Long, isDark: Boolean, widthDp: Int, heightDp: Int): Bitmap {
        val density = context.resources.displayMetrics.density
        val gap = 3f
        val square = ((heightDp - gap * 6) / 7f).coerceIn(8f, 26f)
        val weeks = ((widthDp + gap) / (square + gap)).toInt().coerceIn(4, 53)
        val picture = Bitmap.createBitmap(((weeks * (square + gap) - gap) * density).toInt(), ((7 * (square + gap) - gap) * density).toInt(), Bitmap.Config.ARGB_8888)
        val canvas = Canvas(picture)
        canvas.scale(density, density)
        val colors = mapColors(isDark).map { it.toArgb() }
        val paint = Paint(Paint.ANTI_ALIAS_FLAG)
        val first = LocalDate.ofEpochDay(today).with(TemporalAdjusters.previousOrSame(DayOfWeek.MONDAY)).toEpochDay() - (weeks - 1) * 7
        for (day in first..today) {
            val x = ((day - first) / 7) * (square + gap)
            val y = ((day - first) % 7) * (square + gap)
            paint.color = colors[days[day]?.level ?: 0]
            canvas.drawRoundRect(x, y, x + square, y + square, square * 0.28f, square * 0.28f, paint)
        }
        return picture
    }

    private fun isDark(context: Context) = TimerStore.prefs(context).getBoolean("user_is_dark_theme", false)
    private fun warmInk(context: Context) = if (isDark(context)) 0xFFFCD34D.toInt() else 0xFF9A3412.toInt()

    private fun examText(exam: Pair<String, Int>, t: (String) -> String) =
        t(when (exam.second) { 0 -> "notice_exam_today"; 1 -> "notice_exam_tomorrow"; else -> "notice_exam_days" }).replace("{exam}", exam.first).replace("{n}", "${exam.second}")

    /** What the streak needs from the student now. */
    private fun RemoteViews.streakState(context: Context, id: Int, day: WidgetDay, t: (String) -> String) {
        val days = day.days
        val left = days.nextStep - days.streak
        val isOpen = !day.hasOpenedToday && days.streak > 0
        setTextViewText(id, when {
            isOpen -> t("widget_streak_open")
            days.streak == 0 -> t("widget_streak_new")
            left == 1 -> t("widget_streak_tomorrow").replace("{goal}", "${days.nextStep}")
            else -> t("widget_streak_next").replace("{n}", "$left").replace("{goal}", "${days.nextStep}")
        })
        if (isOpen) setTextColor(id, warmInk(context))
    }

    fun streakViews(context: Context, day: WidgetDay, size: Pair<Int, Int> = 0 to 0): RemoteViews {
        val t = NotificationHelper.textsFor(context)
        return RemoteViews(context.packageName, R.layout.widget_streak).apply {
            dress(context, size, listOf(R.id.widget_streak), listOf(R.id.widget_streak_label, R.id.widget_state), water = (day.days.streak.toFloat() / day.days.nextStep.coerceAtLeast(1)).coerceAtLeast(if (day.days.streak > 0) 0.12f else 0f), isWarm = true)
            setTextViewText(R.id.widget_streak, "${day.days.streak}")
            setTextViewText(R.id.widget_streak_label, t("streak_label"))
            setViewVisibility(R.id.widget_streak_label, if (size.second in 1..129) View.GONE else View.VISIBLE)
            streakState(context, R.id.widget_state, day, t)
            setOnClickPendingIntent(android.R.id.background, open(context, 7008, "tool", "streak"))
        }
    }

    fun todayViews(context: Context, day: WidgetDay, size: Pair<Int, Int> = 0 to 0): RemoteViews {
        val t = NotificationHelper.textsFor(context)
        val days = day.days
        val height = if (size.second > 0) size.second else 180
        val noteDone = days.notesToday >= StudyDays.NOTES_GOAL
        val questionsLeft = (StudyDays.QUESTIONS_GOAL - days.questionsToday).coerceAtLeast(0)
        val done = (days.notesToday.toFloat() / StudyDays.NOTES_GOAL).coerceAtMost(1f) / 2 + (1f - questionsLeft.toFloat() / StudyDays.QUESTIONS_GOAL) / 2
        return RemoteViews(context.packageName, R.layout.widget_today).apply {
            dress(context, size, listOf(R.id.widget_streak, R.id.widget_note, R.id.widget_questions), listOf(R.id.widget_state, R.id.widget_next, R.id.widget_exam), water = done)
            setInt(R.id.widget_days, "setBackgroundResource", if (isDark(context)) R.drawable.widget_glass_dark else R.drawable.widget_glass)
            setTextViewText(R.id.widget_streak, "${days.streak}")
            streakState(context, R.id.widget_state, day, t)
            setViewVisibility(R.id.widget_state, if (size.first in 1..219) View.INVISIBLE else View.VISIBLE) // two letters in a row say nothing

            setViewVisibility(R.id.widget_days, if (height >= 160) View.VISIBLE else View.GONE)
            removeAllViews(R.id.widget_days)
            val monday = LocalDate.ofEpochDay(days.today).with(TemporalAdjusters.previousOrSame(DayOfWeek.MONDAY))
            val language = Locale.forLanguageTag(TimerStore.prefs(context).getString("user_selected_lang", "en") ?: "en")
            for (n in 0L..6L) {
                val date = monday.plusDays(n)
                val isToday = date.toEpochDay() == days.today
                val isOpened = date.toEpochDay() in days.opened
                val name = date.dayOfWeek.getDisplayName(TextStyle.SHORT, language).take(3)
                addView(R.id.widget_days, RemoteViews(context.packageName, R.layout.widget_day).apply {
                    setTextViewText(R.id.widget_day, name)
                    setContentDescription(R.id.widget_day, "$name, ${t(if (isOpened) "streak_day_done" else "streak_day_open")}")
                    setTextViewCompoundDrawables(R.id.widget_day, 0, if (isOpened) R.drawable.widget_day_done else if (isToday) R.drawable.widget_day_now else R.drawable.widget_day_open, 0, 0)
                    setTextColor(R.id.widget_day, if (isToday) warmInk(context) else if (isDark(context)) 0xFFABB8CA.toInt() else 0xFF475569.toInt())
                })
            }

            fun mark(isDone: Boolean) = if (isDone) R.drawable.widget_done else R.drawable.widget_open
            setTextViewText(R.id.widget_note, t("streak_goal_note"))
            setTextViewCompoundDrawables(R.id.widget_note, mark(noteDone), 0, 0, 0)
            setTextViewText(R.id.widget_questions, if (questionsLeft == 0) t("streak_goal_questions").replace("{n}", "${StudyDays.QUESTIONS_GOAL}") else t("widget_questions_left").replace("{n}", "$questionsLeft"))
            setTextViewCompoundDrawables(R.id.widget_questions, mark(questionsLeft == 0), 0, 0, 0)

            // With little room only the nearer one of the two is shown, in the smallest size none
            val lesson = day.lesson?.let { it.next ?: it.subject }
            val hasRoom = height >= 200
            val hasLine = height >= 130
            val showsExam = hasLine && day.exam != null && (hasRoom || lesson == null || day.exam.second <= 7)
            setViewVisibility(R.id.widget_exam, if (showsExam) View.VISIBLE else View.GONE)
            setTextViewText(R.id.widget_exam, day.exam?.let { examText(it, t) }.orEmpty())
            setViewVisibility(R.id.widget_next, if (hasLine && lesson != null && (hasRoom || !showsExam)) View.VISIBLE else View.GONE)
            setTextViewText(R.id.widget_next, t("widget_next").replace("{next}", lesson.orEmpty()))
            setContentDescription(R.id.widget_study, t("streak_study"))
            setOnClickPendingIntent(R.id.widget_study, open(context, 7005, "subject", day.lesson?.subjectId))
            listOf(R.id.widget_note, R.id.widget_questions, R.id.widget_next).forEach { setOnClickPendingIntent(it, open(context, 7005, "subject", day.lesson?.subjectId)) }
            setOnClickPendingIntent(R.id.widget_exam, open(context, 7012, "tool", "calendar"))
            setOnClickPendingIntent(android.R.id.background, open(context, 7006, "tool", "streak"))
        }
    }

    fun taskViews(context: Context, day: WidgetDay, size: Pair<Int, Int> = 0 to 0): RemoteViews {
        val t = NotificationHelper.textsFor(context)
        val ink = if (isDark(context)) 0xFFF8FAFC.toInt() else 0xFF0F172A.toInt()
        val height = if (size.second > 0) size.second else 180
        val exam = day.exam.takeIf { height >= 130 }
        val room = ((height - 72 - (if (exam != null) 20 else 0)) / 40).coerceIn(1, 8)
        val open = day.tasks.count { !it.isCompleted }
        return RemoteViews(context.packageName, R.layout.widget_tasks).apply {
            dress(context, size, listOf(R.id.widget_title), listOf(R.id.widget_exam, R.id.widget_empty, R.id.widget_more), water = 0.12f)
            setTextViewText(R.id.widget_title, if (open > 0) "${t("tasks_title")} ($open)" else t("tasks_title"))
            setViewVisibility(R.id.widget_exam, if (exam == null) View.GONE else View.VISIBLE)
            setTextViewText(R.id.widget_exam, exam?.let { examText(it, t) }.orEmpty())
            setViewVisibility(R.id.widget_empty, if (day.tasks.isEmpty()) View.VISIBLE else View.GONE)
            setTextViewText(R.id.widget_empty, t("tasks_empty"))
            val hidden = day.tasks.size - room
            setViewVisibility(R.id.widget_more, if (hidden > 0) View.VISIBLE else View.GONE)
            setTextViewText(R.id.widget_more, t("widget_more").replace("{n}", "$hidden"))

            removeAllViews(R.id.widget_list)
            day.tasks.take(room).forEach { task ->
                addView(R.id.widget_list, RemoteViews(context.packageName, R.layout.widget_task).apply {
                    val left = (task.dueDateEpochDay - day.days.today).toInt()
                    setInt(R.id.widget_task_glass, "setBackgroundResource", if (isDark(context)) R.drawable.widget_glass_dark else R.drawable.widget_glass)
                    setTextViewText(R.id.widget_task, task.title)
                    setTextColor(R.id.widget_task, ink)
                    setInt(R.id.widget_task, "setPaintFlags", if (task.isCompleted) Paint.ANTI_ALIAS_FLAG or Paint.STRIKE_THRU_TEXT_FLAG else Paint.ANTI_ALIAS_FLAG)
                    setTextViewText(R.id.widget_due, when {
                        task.isCompleted -> t("task_done")
                        left < 0 -> t("due_late")
                        else -> dayText(left.toLong(), t)
                    })
                    setTextColor(R.id.widget_due, if (left <= 0 && !task.isCompleted) warmInk(context) else if (isDark(context)) 0xFFABB8CA.toInt() else 0xFF475569.toInt())
                    setImageViewResource(R.id.widget_tick, if (task.isCompleted) R.drawable.widget_done else R.drawable.widget_open)
                    setContentDescription(R.id.widget_tick, "${t("task_done")}: ${task.title}")
                    val tick = Intent(context, TasksWidget::class.java).setAction(TICK).setData(Uri.parse("task:${Uri.encode(task.id)}")).putExtra("task", task.id).putExtra("done", !task.isCompleted)
                    setOnClickPendingIntent(R.id.widget_tick, PendingIntent.getBroadcast(context, 7009, tick, PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE))
                })
            }
            setContentDescription(R.id.widget_add, t("task_add"))
            setOnClickPendingIntent(R.id.widget_add, open(context, 7010, "tool", "add_task"))
            setOnClickPendingIntent(R.id.widget_exam, open(context, 7012, "tool", "calendar"))
            setOnClickPendingIntent(android.R.id.background, open(context, 7011, "tool", "tasks"))
        }
    }
}
