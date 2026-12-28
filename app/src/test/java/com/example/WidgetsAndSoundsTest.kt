package com.example

import android.app.AlarmManager
import android.app.Application
import android.appwidget.AppWidgetManager
import android.content.ComponentName
import android.content.Context
import android.content.Intent
import android.os.Looper
import android.os.Vibrator
import android.view.View
import android.view.ViewGroup
import android.widget.Chronometer
import android.widget.FrameLayout
import android.widget.TextView
import androidx.test.core.app.ApplicationProvider
import com.example.data.AppDatabase
import com.example.data.StudentCalendarEvent
import com.example.data.StudyTask
import com.example.ui.Effect
import com.example.ui.Effects
import com.example.ui.StudyDays
import com.example.ui.LastLesson
import com.example.ui.TranslationManager
import com.example.ui.tools.FocusTimer
import com.example.ui.tools.TimerStore
import com.example.ui.widgets.StudyWidgets
import com.example.ui.widgets.TimerWidget
import com.example.ui.widgets.TodayWidget
import com.example.ui.widgets.StreakWidget
import com.example.ui.widgets.TasksWidget
import com.example.ui.widgets.WidgetDay
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.runBlocking
import org.junit.Assert.*
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.Shadows.shadowOf
import org.robolectric.annotation.Config

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [36])
class WidgetsAndSoundsTest {
    @get:Rule val viewModels = CloseViewModels()
    private val app = ApplicationProvider.getApplicationContext<Application>()
    private val prefs = TimerStore.prefs(app)
    private fun timer() = TimerStore.read(prefs)
    private fun tap(action: String) { TimerWidget().onReceive(app, Intent(action)); shadowOf(Looper.getMainLooper()).idle() }
    private fun alarms() = shadowOf(app.getSystemService(Context.ALARM_SERVICE) as AlarmManager).scheduledAlarms.size
    private fun shown(views: android.widget.RemoteViews): View = views.apply(app, FrameLayout(app))
    private fun View.words(id: Int) = findViewById<TextView>(id).text.toString()

    @Test
    fun `the widget starts, pauses and resets the one timer`() {
        val before = alarms()
        tap(StudyWidgets.START)
        assertTrue(timer().isRunning)
        assertEquals(before + 1, alarms())
        tap(StudyWidgets.PAUSE)
        assertFalse(timer().isRunning)
        assertEquals(before, alarms())
        TimerStore.write(app, timer().copy(leftMs = 60_000L))
        tap(StudyWidgets.RESET)
        assertEquals(FocusTimer(), timer())
    }

    @Test
    fun `the open app follows the widget`() {
        val viewModel = studyViewModel(app)
        tap(StudyWidgets.START)
        assertTrue(viewModel.focusTimer.value.isRunning)
        tap(StudyWidgets.PAUSE)
        assertFalse(viewModel.focusTimer.value.isRunning)
        viewModel.startTimerSession()
        assertTrue(timer().isRunning)
        viewModel.resetTimerSession()
    }

    @Test
    fun `the timer widget counts down only while the timer runs`() {
        TimerStore.write(app, FocusTimer("Biology", 25, 10 * 60_000L))
        var view = shown(StudyWidgets.timerViews(app, 90))
        assertEquals("Biology", view.words(R.id.widget_title))
        assertEquals("1.5 of 7 hours this week", view.words(R.id.widget_week))
        assertEquals("10:00", view.words(R.id.widget_clock_still))
        assertEquals(View.GONE, view.findViewById<View>(R.id.widget_clock).visibility)
        assertEquals(View.VISIBLE, view.findViewById<View>(R.id.widget_reset).visibility)
        TimerStore.start(app)
        view = shown(StudyWidgets.timerViews(app, 90))
        assertTrue(view.findViewById<Chronometer>(R.id.widget_clock).isCountDown)
        assertEquals(View.VISIBLE, view.findViewById<View>(R.id.widget_clock).visibility)
        assertEquals("Pause", view.words(R.id.widget_button))
        TimerStore.reset(app)
    }

    @Test
    fun `the length of the next timer can be chosen in the widget`() {
        TimerStore.write(app, FocusTimer("", 25))
        tap(StudyWidgets.LONGER)
        assertEquals(FocusTimer("", 30), timer())
        TimerStore.write(app, FocusTimer("", 90))
        tap(StudyWidgets.LONGER)
        assertEquals(FocusTimer("", 5), timer())
        tap(StudyWidgets.START)
        tap(StudyWidgets.LONGER) // not while it runs
        assertEquals(5, timer().minutes)
        TimerStore.write(app, FocusTimer())
    }

    private val today = StudyDays.today()
    private fun streak(last: Long, count: Int, questions: Int = 0) =
        prefs.edit().putLong("user_last_active_epoch_day", last).putInt("user_daily_streak_count", count).putInt("today_questions", questions).apply()
    private fun day(lesson: LastLesson? = null) = runBlocking { StudyWidgets.readDay(app) }.let { WidgetDay(it.days, it.hasOpenedToday, it.exam, lesson, it.tasks) }

    @Test
    fun `the streak widget warns only while the streak can still be lost today`() {
        fun state() = shown(StudyWidgets.streakViews(app, day())).words(R.id.widget_state)
        streak(today - 1, 5)
        assertEquals("Ends tonight. Study now.", state())
        streak(today, 5)
        assertEquals("Safe today. 2 days to 7.", state())
        streak(today, 6)
        assertEquals("Safe today. Tomorrow you reach 7.", state())
        streak(today - 3, 5)
        assertEquals("Start your streak today", state())
    }

    @Test
    fun `the day widget says what is left today`() {
        streak(today, 5, questions = 4)
        val lesson = LastLesson("biology", "Biology", "Cells", "Enzymes")
        var view = shown(StudyWidgets.todayViews(app, day(lesson)))
        assertEquals("Questions left: 6", view.words(R.id.widget_questions))
        assertEquals("Next: Enzymes", view.words(R.id.widget_next))
        assertEquals(7, view.findViewById<ViewGroup>(R.id.widget_days).childCount)
        assertEquals(View.GONE, view.findViewById<View>(R.id.widget_exam).visibility)
        streak(today, 5, questions = 12)
        prefs.edit().putString("user_selected_lang", "am").apply()
        view = shown(StudyWidgets.todayViews(app, day()))
        assertEquals(TranslationManager.get("streak_goal_questions", "am").replace("{n}", "10"), view.words(R.id.widget_questions))
        assertEquals(View.GONE, view.findViewById<View>(R.id.widget_next).visibility)
    }

    @Test
    fun `a task is ticked off in the widget and a wrong tap can be taken back`() {
        val dao = AppDatabase.getDatabase(app).studentToolsDao()
        runBlocking {
            dao.insertTask(StudyTask("late", "Essay", "", dueDateEpochDay = today - 1))
            dao.insertTask(StudyTask("next", "Lab report", "", dueDateEpochDay = today + 1))
            dao.insertCalendarEvent(StudentCalendarEvent(title = "Physics", subject = "Physics", eventType = "Exam", dateEpochDay = today + 12))
        }
        fun rows() = shown(StudyWidgets.taskViews(app, day())).let { view -> view to view.findViewById<ViewGroup>(R.id.widget_list) }
        fun wait(isDone: Boolean) {
            val end = System.currentTimeMillis() + 10_000
            while (runBlocking { dao.getAllTasks().first() }.first { it.id == "late" }.isCompleted != isDone && System.currentTimeMillis() < end) Thread.sleep(20)
            // The tick is remembered right after the task itself is saved
            while ((prefs.getString("widget_ticked", null) == "late") != isDone && System.currentTimeMillis() < end) Thread.sleep(20)
        }
        fun tick(isDone: Boolean) { TasksWidget().onReceive(app, Intent(StudyWidgets.TICK).putExtra("task", "late").putExtra("done", isDone)); wait(isDone) }

        var (view, list) = rows()
        assertEquals("Tasks (2)", view.words(R.id.widget_title))
        assertEquals("Physics: 12 days left", view.words(R.id.widget_exam))
        assertEquals("Essay", list.getChildAt(0).words(R.id.widget_task))
        assertEquals("Late", list.getChildAt(0).words(R.id.widget_due))
        assertEquals("Tomorrow", list.getChildAt(1).words(R.id.widget_due))
        tick(true)
        rows().let { view = it.first; list = it.second }
        assertEquals("Tasks (1)", view.words(R.id.widget_title))
        assertEquals("Done", list.getChildAt(0).words(R.id.widget_due))
        tick(false)
        assertEquals("Tasks (2)", rows().first.words(R.id.widget_title))
        // A small widget says how many it cannot show
        assertEquals("1 more", shown(StudyWidgets.taskViews(app, day(), 250 to 110)).words(R.id.widget_more))
    }

    @Test
    fun `a widget opens the right tool, but never during an exam`() {
        val viewModel = studyViewModel(app)
        viewModel.isOnboardingCompleted.value = true
        viewModel.activeExamMode.value = "exam"
        viewModel.openFromWidget("tasks")
        assertNull(viewModel.activeToolScreen.value)
        viewModel.activeExamMode.value = ""
        viewModel.openFromWidget("add_task")
        assertEquals("timer_tasks", viewModel.activeToolScreen.value)
        assertEquals("add_task", viewModel.toolRequest.value)
        viewModel.openFromWidget("calendar")
        assertEquals("calendar", viewModel.activeToolScreen.value)
        viewModel.openFromWidget("streak")
        assertNotNull(viewModel.streakPage.value)
        assertTrue(viewModel.isStreakAsked.value)
        viewModel.openFromWidget("timer") // the streak must not lie on top of it
        assertNull(viewModel.streakPage.value)
        assertFalse(viewModel.isStreakAsked.value)
    }

    @Test
    fun `a tap on each part of a widget opens its own page`() {
        streak(today, 5)
        val lesson = LastLesson("biology", "Biology", "Cells", "Enzymes")
        val day = WidgetDay(StudyDays.read(prefs), true, "Physics" to 3, lesson, emptyList())
        fun opened(view: View, id: Int): Pair<String?, String?> {
            view.findViewById<View>(id).performClick()
            shadowOf(Looper.getMainLooper()).idle()
            return shadowOf(app).nextStartedActivity.let { it.getStringExtra("tool") to it.getStringExtra("subject") }
        }
        assertEquals("streak" to null, opened(shown(StudyWidgets.streakViews(app, day)), android.R.id.background))
        val today = shown(StudyWidgets.todayViews(app, day, 330 to 210))
        assertEquals("streak" to null, opened(today, android.R.id.background))
        assertEquals("calendar" to null, opened(today, R.id.widget_exam))
        assertEquals(null to "biology", opened(today, R.id.widget_next))
        assertEquals(null to "biology", opened(today, R.id.widget_study))
        val tasks = shown(StudyWidgets.taskViews(app, day))
        assertEquals("tasks" to null, opened(tasks, android.R.id.background))
        assertEquals("add_task" to null, opened(tasks, R.id.widget_add))
        assertEquals("calendar" to null, opened(tasks, R.id.widget_exam))
        assertEquals("timer" to null, opened(shown(StudyWidgets.timerViews(app, 0)), android.R.id.background))
    }

    @Test
    fun `the phone offers every widget`() {
        val offered = app.packageManager.queryBroadcastReceivers(Intent(AppWidgetManager.ACTION_APPWIDGET_UPDATE).setPackage(app.packageName), 0).map { it.activityInfo.name }
        listOf(TimerWidget::class.java, TodayWidget::class.java, StreakWidget::class.java, TasksWidget::class.java, com.example.ui.widgets.MapWidget::class.java).forEach { assertTrue(it.name in offered) }
        StudyWidgets.refresh(app) // none on the home screen: nothing happens
        assertEquals(0, AppWidgetManager.getInstance(app).getAppWidgetIds(ComponentName(app, TimerWidget::class.java)).size)
    }

    @Test
    fun `sounds and vibration can be turned off and stay off`() {
        val viewModel = studyViewModel(app)
        viewModel.setSound(false)
        viewModel.setTouch(false)
        Effects.hasSound = true
        Effects.hasTouch = true
        Effects.prepare(app)
        assertFalse(Effects.hasSound)
        assertFalse(Effects.hasTouch)
        val view = View(app)
        Effects.play(view, Effect.Wrong)
        assertFalse(shadowOf(motor).isVibrating)
        viewModel.setTouch(true)
        Effects.play(view, Effect.Wrong)
        assertTrue(shadowOf(motor).isVibrating)
        viewModel.setSound(true)
    }

    @Test
    fun `every effect can be felt and none is a long buzz`() {
        Effects.hasTouch = true
        Effect.entries.forEach { effect ->
            shadowOf(motor).apply { setHasVibrator(true) }
            motor.cancel()
            Effects.play(View(app), effect)
            assertTrue(effect.name, shadowOf(motor).isVibrating)
            val pulses = Effects.timesOf(effect).filterIndexed { place, _ -> place % 2 == 1 }
            assertTrue("$effect $pulses", pulses.all { it in 15..30 })
        }
    }

    private val motor get() = app.getSystemService(Vibrator::class.java)
}
