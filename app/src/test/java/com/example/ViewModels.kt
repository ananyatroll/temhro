package com.example

import android.app.Application
import android.os.Looper
import androidx.compose.ui.test.junit4.ComposeTestRule
import androidx.lifecycle.viewModelScope
import com.example.data.AppDatabase
import com.example.ui.StudyViewModel
import kotlinx.coroutines.Job
import org.junit.rules.ExternalResource
import org.robolectric.Shadows.shadowOf

private val open = mutableListOf<StudyViewModel>()

/** The short tour of each page is seen already, unless a test is about it. */
fun studyViewModel(app: Application, withPageTours: Boolean = false) = StudyViewModel(app).also {
  open += it
  if (!withPageTours) it.pageToursSeen.value = setOf("notes", "cards", "mode", "practice", "exam", "book")
}

/** For a view model the activity made itself, so that what it still does is stopped as well. */
fun closeLater(model: StudyViewModel) { open += model }

/** Like waitUntil, but the main thread goes on as on a phone; there it stands still while the test waits. */
fun ComposeTestRule.waitFor(millis: Long, isTrue: () -> Boolean) = waitUntil(millis) {
  shadowOf(Looper.getMainLooper()).idle()
  isTrue()
}

/** Stops what a test left running, such as lessons still being put in the database, so the next test starts clean. */
class CloseViewModels : ExternalResource() {
  override fun after() {
    val jobs = open.map { it.viewModelScope.coroutineContext[Job]!! }
    open.clear()
    jobs.forEach { it.cancel() }
    val end = System.currentTimeMillis() + 20_000
    while (jobs.any { !it.isCompleted }) {
      check(System.currentTimeMillis() < end) { "A view model does not stop" }
      shadowOf(Looper.getMainLooper()).idle()
      Thread.sleep(5)
    }
    // Every test is a new phone; the one database object of the app would live on with the files of the last one
    AppDatabase::class.java.getDeclaredField("INSTANCE").apply { isAccessible = true }.let { field ->
      (field.get(null) as AppDatabase?)?.close()
      field.set(null, null)
    }
  }
}
