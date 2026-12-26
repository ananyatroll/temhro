package com.example

import android.app.AlarmManager
import android.app.Application
import android.appwidget.AppWidgetManager
import android.content.ComponentName
import android.content.Context
import android.content.Intent
import android.os.Looper
import android.view.View
import android.widget.Chronometer
import android.widget.FrameLayout
import android.widget.TextView
import androidx.test.core.app.ApplicationProvider
import com.example.ui.Effect
import com.example.ui.Effects
import com.example.ui.NoticeFacts
import com.example.ui.StudyDays
import com.example.ui.LastLesson
import com.example.ui.TranslationManager
import com.example.ui.tools.FocusTimer
import com.example.ui.tools.TimerStore
import com.example.ui.widgets.StudyWidgets
import com.example.ui.widgets.TimerWidget
import com.example.ui.widgets.TodayWidget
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
        var view = shown(StudyWidgets.timerViews(app))
        assertEquals("Biology", view.words(R.id.widget_title))
        assertEquals("10:00", view.words(R.id.widget_clock_still))
        assertEquals(View.GONE, view.findViewById<View>(R.id.widget_clock).visibility)
        assertEquals(View.VISIBLE, view.findViewById<View>(R.id.widget_reset).visibility)
        TimerStore.start(app)
        view = shown(StudyWidgets.timerViews(app))
        assertTrue(view.findViewById<Chronometer>(R.id.widget_clock).isCountDown)
        assertEquals(View.VISIBLE, view.findViewById<View>(R.id.widget_clock).visibility)
        assertEquals("Pause", view.words(R.id.widget_button))
        TimerStore.reset(app)
    }

    @Test
    fun `the day widget shows only what the student really did, in their language`() {
        prefs.edit().putString("user_selected_lang", "am").apply()
        val days = StudyDays.read(prefs)
        val view = shown(StudyWidgets.todayViews(app, NoticeFacts("", "", days, lesson = LastLesson("biology", "Biology", "Cells", "Enzymes"))))
        assertEquals("${days.streak}", view.words(R.id.widget_streak))
        assertEquals("0/10", view.words(R.id.widget_count))
        assertEquals("Enzymes", view.words(R.id.widget_next))
        assertEquals(TranslationManager.get("streak_goal_note", "am"), view.words(R.id.widget_note))
        val exam = shown(StudyWidgets.todayViews(app, NoticeFacts("", "", days, exam = "Physics" to 3)))
        assertTrue(exam.words(R.id.widget_next).startsWith("Physics"))
        assertEquals(View.GONE, shown(StudyWidgets.todayViews(app, NoticeFacts("", "", days))).findViewById<View>(R.id.widget_next).visibility)
    }

    @Test
    fun `the phone offers both widgets`() {
        val offered = app.packageManager.queryBroadcastReceivers(Intent(AppWidgetManager.ACTION_APPWIDGET_UPDATE).setPackage(app.packageName), 0).map { it.activityInfo.name }
        listOf(TimerWidget::class.java, TodayWidget::class.java).forEach { assertTrue(it.name in offered) }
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
        assertEquals(-1, shadowOf(view).lastHapticFeedbackPerformed())
        viewModel.setTouch(true)
        Effects.play(view, Effect.Wrong)
        assertNotEquals(-1, shadowOf(view).lastHapticFeedbackPerformed())
        viewModel.setSound(true)
    }
}
