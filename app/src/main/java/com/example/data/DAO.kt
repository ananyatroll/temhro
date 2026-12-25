package com.example.data

import androidx.room.*
import kotlinx.coroutines.flow.Flow

@Dao
interface EducationDao {
    @Query("SELECT * FROM user_progress WHERE id = 'primary_user' LIMIT 1")
    fun getUserProgress(): Flow<UserProgress?>

    @Query("SELECT * FROM user_progress WHERE id = 'primary_user' LIMIT 1")
    suspend fun getUserProgressDirect(): UserProgress?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertUserProgress(userProgress: UserProgress)

    @Query("SELECT * FROM study_subjects")
    fun getSubjects(): Flow<List<StudySubject>>

    @Query("SELECT COUNT(*) FROM study_subjects")
    suspend fun getSubjectsCount(): Int

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertSubjects(subjects: List<StudySubject>)

    @Query("SELECT * FROM subject_notes WHERE subjectId = :subjectId")
    fun getNotesBySubject(subjectId: String): Flow<List<SubjectNote>>

    @Query("SELECT * FROM subject_notes WHERE subjectId = :subjectId")
    suspend fun getNotesBySubjectDirect(subjectId: String): List<SubjectNote>

    @Query("SELECT id, subjectId FROM subject_notes")
    fun getNoteKeys(): Flow<List<ItemKey>>

    @Query("SELECT * FROM subject_notes WHERE id IN (:ids) ORDER BY rowid")
    fun getNotesByIds(ids: List<String>): Flow<List<SubjectNote>>

    @Query("SELECT COUNT(*) FROM subject_notes")
    suspend fun getNotesCount(): Int

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertNotes(notes: List<SubjectNote>)

    @Query("SELECT * FROM exam_questions WHERE subjectId = :subjectId")
    fun getQuestionsBySubject(subjectId: String): Flow<List<ExamQuestion>>

    @Query("SELECT id, subjectId FROM exam_questions")
    fun getQuestionKeys(): Flow<List<ItemKey>>

    @Query("SELECT * FROM exam_questions WHERE id IN (:ids) ORDER BY rowid")
    fun getQuestionsByIds(ids: List<String>): Flow<List<ExamQuestion>>

    @Query("SELECT COUNT(*) FROM exam_questions")
    suspend fun getQuestionsCount(): Int

    @Query("SELECT * FROM exam_questions WHERE id = :questionId LIMIT 1")
    suspend fun getQuestionById(questionId: String): ExamQuestion?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertQuestions(questions: List<ExamQuestion>)

    @Query("SELECT * FROM flashcards WHERE subjectId = :subjectId")
    fun getFlashcardsBySubject(subjectId: String): Flow<List<Flashcard>>

    @Query("SELECT id, subjectId FROM flashcards")
    fun getFlashcardKeys(): Flow<List<ItemKey>>

    @Query("SELECT DISTINCT subjectId FROM flashcards")
    fun getSubjectsWithFlashcards(): Flow<List<String>>

    @Query("SELECT * FROM flashcards WHERE id IN (:ids) ORDER BY rowid")
    fun getFlashcardsByIds(ids: List<String>): Flow<List<Flashcard>>

    @Query("SELECT COUNT(*) FROM flashcards")
    suspend fun getFlashcardsCount(): Int

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertFlashcards(flashcards: List<Flashcard>)

    /** Notes of the app itself; those from the lesson files start with lesson_. */
    @Query("DELETE FROM subject_notes WHERE id NOT LIKE 'lesson\\_%' ESCAPE '\\'")
    suspend fun clearBaseNotes()

    /** The first Grade 9-12 cards (g9bio_..., g12math_...), which the cards in the lesson files replaced. */
    @Query("DELETE FROM flashcards WHERE id GLOB 'g9[a-z]*' OR id GLOB 'g1[0-2][a-z]*'")
    suspend fun clearFirstGradeFlashcards()

    @Query("DELETE FROM exam_questions WHERE id GLOB 'aau_uat_*'")
    suspend fun clearFirstUatQuestions()

    @Query("DELETE FROM subject_notes WHERE subjectId = :subjectId AND id LIKE 'lesson\\_%' ESCAPE '\\'")
    suspend fun clearLessonNotes(subjectId: String)

    @Transaction
    suspend fun replaceBaseContent(subjects: List<StudySubject>, notes: List<SubjectNote>, questions: List<ExamQuestion>, flashcards: List<Flashcard>) {
        clearBaseNotes()
        clearFirstGradeFlashcards()
        clearFirstUatQuestions()
        insertSubjects(subjects)
        insertNotes(notes)
        insertQuestions(questions)
        insertFlashcards(keepKnown(flashcards))
    }

    @Transaction
    suspend fun replaceLessons(subjectId: String, lessons: Lessons) {
        clearLessonNotes(subjectId)
        insertNotes(lessons.notes)
        insertQuestions(lessons.questions)
        insertFlashcards(keepKnown(lessons.flashcards))
    }

    @Query("SELECT id FROM flashcards WHERE isKnown = 1")
    suspend fun getKnownFlashcardIds(): List<String>

    /** A student's learned cards stay learned when their text is replaced. */
    suspend fun keepKnown(flashcards: List<Flashcard>): List<Flashcard> {
        val known = getKnownFlashcardIds().toSet()
        return if (known.isEmpty()) flashcards else flashcards.map { if (it.id in known) it.copy(isKnown = true) else it }
    }

    // Entitlements
    @Query("SELECT * FROM entitlements")
    fun getAllEntitlements(): Flow<List<Entitlement>>

    @Query("SELECT * FROM entitlements WHERE productId = :productId LIMIT 1")
    suspend fun getEntitlement(productId: String): Entitlement?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertEntitlements(entitlements: List<Entitlement>)

    // Purchase Requests
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertPurchaseRequest(request: PurchaseRequest)
}
