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
import java.io.File
import org.json.JSONArray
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

    /** The same course in two departments has the same lessons, and neither takes a row from the other. */
    @Test
    fun aCourseWithoutItsOwnLessonsHasThoseOfTheSameCourse() {
        val sets = LessonFiles.setsBySubject(app)
        val shared = sets.filter { (id, of) -> of.any { LessonFiles.isShared(id, it) } }.keys
        assertEquals(72, shared.size)
        assertTrue(shared.all { sets.getValue(it).size == 1 })
        val first = LessonFiles.read(app, "acc_y2_s1_acc1")
        val second = LessonFiles.read(app, "bais_y2_s1_acc1")
        assertEquals(first.questions.map { it.questionText to it.correctOption }, second.questions.map { it.questionText to it.correctOption })
        assertEquals(first.notes.map { it.content }, second.notes.map { it.content })
        assertEquals(emptySet<String>(), first.questions.map { it.id }.toSet() intersect second.questions.map { it.id }.toSet())
        assertEquals(emptySet<String>(), first.flashcards.map { it.id }.toSet() intersect second.flashcards.map { it.id }.toSet())
    }

    private val imported by lazy {
        val plan = JSONArray(File("../tools/courses.json").readText())
        List(plan.length()) { plan.getJSONObject(it).getString("set") }.toSet()
    }

    /** Practice by chapter goes by the number, so a question under another name shows up in the wrong chapter. */
    @Test
    fun questionsAndCardsStandInTheChaptersOfTheirNotes() {
        for (id in LessonFiles.setsBySubject(app).keys) {
            val lessons = LessonFiles.read(app, id)
            val chapters = lessons.notes.map { it.unit }.toSet() + "Mixed practice"
            assertEquals(id, emptySet<String>(), lessons.questions.map { it.unit }.toSet() - chapters)
            assertEquals(id, emptySet<String>(), lessons.flashcards.map { it.unit }.toSet() - chapters)
        }
    }

    @Test
    fun everyCourseWithLessonsIsOnAListOfTheApp() = runBlocking {
        val db = database()
        StudyRepository(db.educationDao(), app).seedDatabaseIfEmpty()
        val courses = ProductCatalog.departmentNames.values.flatMap { departmentCurriculum(it) }.flatMap { it.second }.flatMap { it.second }
        assertEquals("One id, one course", courses.size, courses.map { it.id }.toSet().size)
        assertEquals(emptySet<String>(), LessonFiles.setsBySubject(app).keys - courses.map { it.id }.toSet() - db.educationDao().getSubjects().first().map { it.id }.toSet())
        for ((key, name) in ProductCatalog.departmentNames) {
            val ready = departmentCurriculum(name).flatMap { it.second }.flatMap { it.second }.filter { it.id in LessonFiles.setsBySubject(app) }
            assertTrue("$key ${ready.size}", ready.size >= 9)
            for (course in ready) assertEquals(150, ProductCatalog.courseProduct(key, course.id)?.amount)
        }
        db.close()
    }

    /** No question, card or page may take the place of one of another subject. */
    @Test
    fun everyIdIsUsedOnce() {
        val questions = HashSet<String>()
        val cards = HashSet<String>()
        for (subjectId in LessonFiles.setsBySubject(app).keys) {
            val lessons = LessonFiles.read(app, subjectId)
            for (question in lessons.questions) assertTrue(question.id, questions.add(question.id))
            if (subjectId.startsWith("euee") || subjectId in listOf("biology", "chemistry")) {
                val grades = LessonFiles.setsBySubject(app).getValue(subjectId).map { set -> if (set.startsWith("Grade")) "Grade " + set.removePrefix("Grade").takeWhile(Char::isDigit) else "EUEE" }
                assertEquals(subjectId, grades.toSet(), lessons.questions.map { it.grade }.toSet())
            }
            for (card in lessons.flashcards) assertTrue(card.id, cards.add(card.id))
        }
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
        assertEquals(137, counts[0])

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
            // The sets made before the course files held 750 and 500 before broken questions were taken out; of the files only what was sound was taken over
            val untouched = sets.count { it !in imported }
            assertTrue(subject.id, file.questions.size >= 700 * untouched + 380 * (sets.size - untouched))
            assertTrue(subject.id, file.flashcards.size >= 450 * untouched + 250 * (sets.size - untouched))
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
        assertTrue(social.questions.any { it.id == "soc_g11_math_q_1" }) // the id version 1.5 gave it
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
            if (listOf("aptitude", "_it", "citizenship", "hpe", "amharic", "agriculture").none { it in subject.id }) assertEquals("Books of ${subject.id}", if (subject.packageId.startsWith("euee")) 4 else 1, books.getValue(subject.id).size)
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
