package com.example.data

import android.app.Application
import androidx.room.Room
import androidx.test.core.app.ApplicationProvider
import com.example.ui.screens.OfficialBookLinks
import com.example.ui.screens.OfficialTextbookRegistry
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
    fun aPhoneWithAnOlderVersionGetsTheNewNotesAndKeepsItsCards() = runBlocking {
        val db = Room.inMemoryDatabaseBuilder(app, AppDatabase::class.java).build()
        val dao = db.educationDao()
        val repository = StudyRepository(dao, app)
        repository.seedDatabaseIfEmpty()
        val notes = dao.getNotesCount()
        val cards = dao.getFlashcardsCount()
        val card = dao.getFlashcardsBySubject("biology").first().first()
        dao.insertFlashcards(listOf(card.copy(isKnown = true)))
        dao.clearFreshmanNotes()
        dao.insertNotes(FreshmanNotesLoader.loadNotesForSubject(app, "freshman_nat_english_1") + FreshmanNotesLoader.loadNotesForSubject(app, "freshman_soc_history"))
        app.getSharedPreferences("offline_study_local_cache", 0).edit().putBoolean("db_fully_seeded_v3", true).remove("content_version").commit()

        repository.seedDatabaseIfEmpty()
        assertEquals(notes, dao.getNotesCount())
        assertEquals(cards, dao.getFlashcardsCount())
        assertTrue("A learned card was forgotten", dao.getFlashcardsBySubject("biology").first().first { it.id == card.id }.isKnown)
        db.close()
    }

    @Test
    fun everyEueeAndFreshmanCourseHasItsNotesQuestionsAndBooks() = runBlocking {
        val db = Room.inMemoryDatabaseBuilder(app, AppDatabase::class.java).build()
        StudyRepository(db.educationDao(), app).seedDatabaseIfEmpty()
        val subjects = db.educationDao().getSubjects().first()
        val books = subjects.associate { it.id to OfficialTextbookRegistry.booksFor(it).map { book -> book.fileName } }
        for (subject in subjects.filter { it.packageId.startsWith("euee") || it.packageId.startsWith("freshman") }) {
            assertTrue("No notes: ${subject.id}", db.educationDao().getNotesBySubjectDirect(subject.id).isNotEmpty())
            if ("aptitude" !in subject.id) assertEquals("Books of ${subject.id}", if (subject.packageId.startsWith("euee")) 4 else 1, books.getValue(subject.id).size)
        }
        assertEquals(OfficialBookLinks.urls.keys, books.values.flatten().toSet()) // every book can be reached
        assertEquals(listOf("Freshman_Applied_Mathematics_I_Math1041.pdf"), books["freshman_nat_applied_maths"])
        assertEquals(listOf("Freshman_Communicative_English_II_FLEn1012.pdf"), books["freshman_soc_english_2"])
        assertEquals(listOf("Freshman_Communicative_English_I_FLEn1011.pdf"), books["freshman_nat_english_1"])
        for (id in listOf("euee_nat_maths", "euee_soc_maths")) assertTrue(id, db.educationDao().getQuestionsBySubject(id).first().size >= 750)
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
