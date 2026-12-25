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

    @Query("DELETE FROM subject_notes WHERE subjectId LIKE 'freshman_%' OR id LIKE 'fn_%'")
    suspend fun clearFreshmanNotes()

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

    @Query("SELECT subjectId, COUNT(*) AS total, SUM(isKnown) AS known FROM flashcards GROUP BY subjectId")
    fun getFlashcardTotals(): Flow<List<FlashcardTotals>>

    @Query("SELECT * FROM flashcards WHERE id IN (:ids) ORDER BY rowid")
    fun getFlashcardsByIds(ids: List<String>): Flow<List<Flashcard>>

    @Query("SELECT COUNT(*) FROM flashcards")
    suspend fun getFlashcardsCount(): Int

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertFlashcards(flashcards: List<Flashcard>)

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
