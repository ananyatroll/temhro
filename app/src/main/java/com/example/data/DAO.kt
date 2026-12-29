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

    /** In the order of the lesson file, which is the reading order. */
    @Query("SELECT * FROM subject_notes WHERE subjectId = :subjectId ORDER BY rowid")
    fun getNotesBySubject(subjectId: String): Flow<List<SubjectNote>>

    @Query("SELECT * FROM subject_notes WHERE subjectId = :subjectId ORDER BY rowid")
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

    /** The first Grade 9-12 cards (g9bio_..., g12math_...), which the cards in the lesson files replaced. */
    @Query("DELETE FROM flashcards WHERE id GLOB 'g9[a-z]*' OR id GLOB 'g1[0-2][a-z]*'")
    suspend fun clearFirstGradeFlashcards()

    @Query("DELETE FROM exam_questions WHERE id GLOB 'aau_uat_*'")
    suspend fun clearFirstUatQuestions()

    @Query("DELETE FROM subject_notes WHERE subjectId = :subjectId")
    suspend fun clearNotes(subjectId: String)

    @Query("DELETE FROM study_subjects WHERE id NOT IN (:ids)")
    suspend fun deleteSubjectsNotIn(ids: List<String>)

    @Query("SELECT DISTINCT subjectId FROM subject_notes")
    suspend fun getNoteSubjectIds(): List<String>

    @Query("SELECT DISTINCT subjectId FROM exam_questions")
    suspend fun getQuestionSubjectIds(): List<String>

    @Query("SELECT DISTINCT subjectId FROM flashcards")
    suspend fun getFlashcardSubjectIds(): List<String>

    @Query("DELETE FROM subject_notes WHERE subjectId IN (:ids)")
    suspend fun deleteNotesOfSubjects(ids: List<String>)

    @Query("DELETE FROM exam_questions WHERE subjectId IN (:ids)")
    suspend fun deleteQuestionsOfSubjects(ids: List<String>)

    @Query("DELETE FROM flashcards WHERE subjectId IN (:ids)")
    suspend fun deleteFlashcardsOfSubjects(ids: List<String>)

    @Query("DELETE FROM exam_questions WHERE subjectId = :subjectId AND id NOT IN (:ids)")
    suspend fun deleteStaleQuestions(subjectId: String, ids: List<String>)

    @Query("DELETE FROM flashcards WHERE subjectId = :subjectId AND id NOT IN (:ids)")
    suspend fun deleteStaleFlashcards(subjectId: String, ids: List<String>)

    @Query("DELETE FROM exam_questions WHERE subjectId = :subjectId")
    suspend fun clearQuestions(subjectId: String)

    @Query("DELETE FROM flashcards WHERE subjectId = :subjectId")
    suspend fun clearFlashcards(subjectId: String)

    /**
     * The seeded subjects, questions and cards as they are now. Rows an older version left behind
     * (a removed subject, or notes, questions and cards of a subject that is gone) are deleted, so an
     * upgraded phone shows the same courses as a new one. [validSubjectIds] also holds the subjects
     * of the lesson files, whose rows are not seeded here and stay.
     */
    @Transaction
    suspend fun replaceBaseContent(subjects: List<StudySubject>, questions: List<ExamQuestion>, flashcards: List<Flashcard>, validSubjectIds: Set<String> = subjects.map { it.id }.toSet()) {
        clearFirstGradeFlashcards()
        clearFirstUatQuestions()
        deleteSubjectsNotIn(subjects.map { it.id })
        // Chunked: older Android SQLite allows at most 999 bound values per query
        getNoteSubjectIds().filter { it !in validSubjectIds }.chunked(900).forEach { deleteNotesOfSubjects(it) }
        getQuestionSubjectIds().filter { it !in validSubjectIds }.chunked(900).forEach { deleteQuestionsOfSubjects(it) }
        getFlashcardSubjectIds().filter { it !in validSubjectIds }.chunked(900).forEach { deleteFlashcardsOfSubjects(it) }
        insertSubjects(subjects)
        insertQuestions(questions)
        insertFlashcards(keepKnown(flashcards))
    }

    /** The lessons of one subject as they are now: questions and cards the lesson file no longer has are deleted. Known cards stay known. */
    @Transaction
    suspend fun replaceLessons(subjectId: String, lessons: Lessons) {
        clearNotes(subjectId)
        insertNotes(lessons.notes)
        if (lessons.questions.isEmpty()) clearQuestions(subjectId)
        else lessons.questions.map { it.id }.chunked(900).let { chunks ->
            // With several chunks, a question is stale only when it is in none of them
            if (chunks.size == 1) deleteStaleQuestions(subjectId, chunks.first())
            else {
                val keep = lessons.questions.map { it.id }.toSet()
                getQuestionsBySubjectIds(subjectId).filter { it !in keep }.chunked(900).forEach { deleteQuestionsByIds(it) }
            }
        }
        insertQuestions(lessons.questions)
        if (lessons.flashcards.isEmpty()) clearFlashcards(subjectId)
        else lessons.flashcards.map { it.id }.chunked(900).let { chunks ->
            if (chunks.size == 1) deleteStaleFlashcards(subjectId, chunks.first())
            else {
                val keep = lessons.flashcards.map { it.id }.toSet()
                getFlashcardIdsBySubject(subjectId).filter { it !in keep }.chunked(900).forEach { deleteFlashcardsByIds(it) }
            }
        }
        insertFlashcards(keepKnown(lessons.flashcards))
    }

    @Query("SELECT id FROM exam_questions WHERE subjectId = :subjectId")
    suspend fun getQuestionsBySubjectIds(subjectId: String): List<String>

    @Query("SELECT id FROM flashcards WHERE subjectId = :subjectId")
    suspend fun getFlashcardIdsBySubject(subjectId: String): List<String>

    @Query("DELETE FROM exam_questions WHERE id IN (:ids)")
    suspend fun deleteQuestionsByIds(ids: List<String>)

    @Query("DELETE FROM flashcards WHERE id IN (:ids)")
    suspend fun deleteFlashcardsByIds(ids: List<String>)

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
