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
    fun everyCourseHasEachChapterOnce() {
        val ids = HashSet<String>()
        for (subjectId in LessonFiles.setsBySubject(app).keys) {
            val notes = LessonFiles.read(app, subjectId).notes
            assertTrue(subjectId, notes.isNotEmpty() && notes.all { it.title.isNotBlank() && it.content.isNotBlank() })
            for (note in notes) assertTrue("${note.id} is there twice", ids.add(note.id))
            for ((level, inLevel) in notes.groupBy { it.gradeLevel }) {
                assertEquals("$subjectId $level has pages out of order", inLevel.map { it.id }, sortNotesByUnit(inLevel).map { it.id })
                val chapters = inLevel.map { it.unit }.distinct().map { it.substringBefore(":") }
                assertEquals("$subjectId $level", List(chapters.size) { "Unit ${it + 1}" }, chapters)
            }
        }
        val grades = LessonFiles.read(app, "euee_soc_maths").notes.map { it.gradeLevel }.toSet()
        assertTrue("$grades", grades.containsAll(listOf("Grade 9", "Grade 10", "Grade 11", "Grade 12")))
    }

    private val prefs = app.getSharedPreferences("offline_study_local_cache", 0)
    private fun database() = Room.inMemoryDatabaseBuilder(app, AppDatabase::class.java).build()

    @Test
    fun firstLaunchSeedsTheBaseAndTheSecondLaunchDoesNothing() = runBlocking {
        val db = database()
        val dao = db.educationDao()
        val repository = StudyRepository(dao, app)
        repository.seedDatabaseIfEmpty()
        val counts = listOf(dao.getSubjectsCount(), dao.getNotesCount(), dao.getQuestionsCount(), dao.getFlashcardsCount())
        println("BASE subjects/notes/questions/flashcards = $counts")
        assertEquals(79, counts[0])

        dao.insertSubjects(listOf(dao.getSubjects().first().first().copy(name = "Changed")))
        repository.seedDatabaseIfEmpty()
        assertTrue("The base is written again", dao.getSubjects().first().any { it.name == "Changed" })
        assertEquals(counts, listOf(dao.getSubjectsCount(), dao.getNotesCount(), dao.getQuestionsCount(), dao.getFlashcardsCount()))

        val questionIds = repository.getQuestionKeys().first().map { it.id }.take(1200).toSet()
        assertEquals(questionIds, repository.getQuestionsByIds(questionIds).first().map { it.id }.toSet())
        assertEquals(counts[3], repository.getFlashcardKeys().first().size)
        db.close()
    }

    /** Every subject, in parts so they can run side by side. */
    @Test
    fun noQuestionContradictsItsOwnExplanation() {
        fun plain(text: String) = text.trim().trimEnd('.').lowercase()
        for (subjectId in LessonFiles.setsBySubject(app).keys) {
            for (question in LessonFiles.read(app, subjectId).questions) {
                val options = mapOf("A" to question.optionA, "B" to question.optionB, "C" to question.optionC, "D" to question.optionD)
                assertEquals(question.id, 4, options.values.toSet().size)
                val explained = options.filterValues { plain(it) == plain(question.explanation) }.keys
                assertTrue("${question.id} explains $explained but marks ${question.correctOption}", explained.isEmpty() || question.correctOption in explained)
            }
        }
    }

    @Test fun euee_lessons_are_complete() = lessonsAreComplete { it.packageId.startsWith("euee") }
    @Test fun freshman_lessons_are_complete() = lessonsAreComplete { it.packageId.startsWith("freshman") }
    @Test fun other_lessons_are_complete() = lessonsAreComplete { !it.packageId.startsWith("euee") && !it.packageId.startsWith("freshman") }

    private fun lessonsAreComplete(part: (StudySubject) -> Boolean) = runBlocking {
        val db = database()
        val repository = StudyRepository(db.educationDao(), app)
        repository.seedDatabaseIfEmpty()
        val subjects = repository.subjects.first().filter(part)
        assertTrue(subjects.isNotEmpty())
        for (subject in subjects) {
            val sets = LessonFiles.setsBySubject(app).getValue(subject.id)
            val file = LessonFiles.read(app, subject.id)
            assertEquals(subject.id, 750 * sets.size, file.questions.size)
            assertEquals(subject.id, 500 * sets.size, file.flashcards.size)
            val notes = repository.getNotesBySubject(subject.id).first()
            val questions = repository.getQuestionsBySubject(subject.id).first()
            val cards = repository.getFlashcardsBySubject(subject.id).first()
            assertEquals("Notes of ${subject.id}", file.notes, notes)
            assertTrue("Questions of ${subject.id}", questions.containsAll(file.questions))
            assertTrue("Cards of ${subject.id}", cards.containsAll(file.flashcards))
            for (question in questions) {
                assertTrue(question.id, question.correctOption in listOf("A", "B", "C", "D") && question.questionText.isNotBlank())
            }
        }
        db.close()
    }

    @Test
    fun theOlderUatQuestionsAreStillThere() = runBlocking {
        val db = database()
        val repository = StudyRepository(db.educationDao(), app)
        repository.seedDatabaseIfEmpty()
        val older = UatQuestionsLoader.loadUatQuestions(app)
        assertTrue("${older.size}", older.size > 1150)
        for ((subjectId, questions) in older.groupBy { it.subjectId }) assertTrue(subjectId, repository.getQuestionsBySubject(subjectId).first().containsAll(questions))
        db.close()
    }

    @Test
    fun bothStreamsGetTheSharedGradeBooks() = runBlocking {
        val natural = LessonFiles.read(app, "euee_nat_maths")
        val social = LessonFiles.read(app, "euee_soc_maths")
        assertEquals(setOf("EUEE", "Grade 9", "Grade 10", "Grade 11", "Grade 12"), social.questions.map { it.grade }.toSet())
        assertEquals(emptySet<String>(), natural.questions.map { it.id }.toSet() intersect social.questions.map { it.id }.toSet())
        assertTrue(social.questions.any { it.id == "soc_g9_math_q_1" }) // the id version 1.5 gave it
        assertTrue(social.questions.filter { it.grade == "EUEE" }.none { it.id.startsWith("soc_") })
    }

    @Test
    fun aPhoneWithAnOlderVersionGetsTheNewLessonsAndKeepsWhatTheStudentLearned() = runBlocking {
        val db = database()
        val dao = db.educationDao()
        StudyRepository(dao, app).seedDatabaseIfEmpty()
        val card = dao.getFlashcardsBySubject("biology").first().first()
        dao.insertFlashcards(listOf(card.copy(front = "Old text", isKnown = true), Flashcard("g9bio_biology_1", "biology", "Replaced card", "")))
        dao.insertNotes(listOf(SubjectNote("g10_old_note", "biology", "Unit 1", "Replaced note", ""), SubjectNote("lesson_Grade9Biology_99", "biology", "Unit 1", "Replaced note", "")))
        prefs.edit().putInt("content_version", 4).putString("lessons_biology", "0:gone").commit()

        val repository = StudyRepository(dao, app)
        repository.seedDatabaseIfEmpty()
        val cards = repository.getFlashcardsBySubject("biology").first()
        assertTrue("A learned card was forgotten", cards.first { it.id == card.id }.let { it.isKnown && it.front == card.front })
        assertTrue(cards.none { it.id == "g9bio_biology_1" })
        assertEquals(LessonFiles.read(app, "biology").notes, repository.getNotesBySubject("biology").first())
        db.close()
    }

    @Test
    fun everyCourseHasItsBooks() = runBlocking {
        val db = database()
        StudyRepository(db.educationDao(), app).seedDatabaseIfEmpty()
        val subjects = db.educationDao().getSubjects().first()
        val books = subjects.associate { it.id to OfficialTextbookRegistry.booksFor(it).map { book -> book.fileName } }
        for (subject in subjects.filter { it.packageId.startsWith("euee") || it.packageId.startsWith("freshman") }) {
            if ("aptitude" !in subject.id) assertEquals("Books of ${subject.id}", if (subject.packageId.startsWith("euee")) 4 else 1, books.getValue(subject.id).size)
        }
        assertEquals(OfficialBookLinks.urls.keys, books.values.flatten().toSet()) // every book can be reached
        assertEquals(listOf("Freshman_Applied_Mathematics_I_Math1041.pdf"), books["freshman_nat_applied_maths"])
        assertEquals(listOf("Freshman_Communicative_English_II_FLEn1012.pdf"), books["freshman_soc_english_2"])
        assertEquals(listOf("Freshman_Communicative_English_I_FLEn1011.pdf"), books["freshman_nat_english_1"])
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
