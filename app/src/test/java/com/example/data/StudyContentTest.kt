package com.example.data

import android.app.Application
import androidx.room.Room
import androidx.test.core.app.ApplicationProvider
import com.example.ui.api.ActivateRequest
import com.example.ui.api.ActivateResponse
import com.squareup.moshi.Moshi
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.runBlocking
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [36])
class StudyContentTest {

    private val app = ApplicationProvider.getApplicationContext<Application>()

    @Test
    fun everyFreshmanSubjectHasNotes() {
        for (subjectId in FreshmanNotesLoader.FRESHMAN_SUBJECT_IDS) {
            val notes = FreshmanNotesLoader.loadNotesForSubject(app, subjectId)
            assertTrue("No notes for $subjectId", notes.isNotEmpty())
            assertTrue(notes.all { it.subjectId == subjectId && it.id.startsWith(subjectId) })
        }
    }

    @Test
    fun firstLaunchSeedsAllContentAndSecondLaunchTakesFastPath() = runBlocking {
        val db = Room.inMemoryDatabaseBuilder(app, AppDatabase::class.java).build()
        val dao = db.educationDao()
        val repository = StudyRepository(dao, app)
        val prefs = app.getSharedPreferences("offline_study_local_cache", 0)

        repository.seedDatabaseIfEmpty()
        val counts = listOf(dao.getSubjectsCount(), dao.getNotesCount(), dao.getQuestionsCount(), dao.getFlashcardsCount())
        println("SEEDED subjects/notes/questions/flashcards = $counts")

        repository.seedDatabaseIfEmpty()
        assertTrue("Seeding never completes: $counts", prefs.getBoolean("db_fully_seeded_v3", false))

        val questionIds = repository.getQuestionKeys().first().map { it.id }.take(2000).toSet()
        assertEquals(questionIds, repository.getQuestionsByIds(questionIds).first().map { it.id }.toSet())
        assertEquals(counts[3], repository.getFlashcardTotals().first().sumOf { it.total })
        db.close()
    }

    @Test
    fun apiModelsKeepTheirWireFormat() {
        val moshi = Moshi.Builder().build()
        assertEquals(
            """{"phone":"+251911111111","code":"ABC"}""",
            moshi.adapter(ActivateRequest::class.java).toJson(ActivateRequest("+251911111111", "ABC"))
        )
        val response = moshi.adapter(ActivateResponse::class.java)
            .fromJson("""{"success":true,"accessToken":"t","package":{"id":"uat","name":"UAT"}}""")
        assertEquals("uat", response?.`package`?.id)
    }
}
