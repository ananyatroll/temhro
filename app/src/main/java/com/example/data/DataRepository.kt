package com.example.data

import kotlinx.coroutines.flow.Flow

/**
 * DataRepository layer providing a clean abstraction over Room database
 * for caching study subjects, unit notes, exam questions, flashcards,
 * and user progress locally on-device.
 */
interface DataRepository {
    val userProgress: Flow<UserProgress?>
    val subjects: Flow<List<StudySubject>>

    // Notes caching operations
    fun getNotesBySubject(subjectId: String): Flow<List<SubjectNote>>
    fun getNoteKeys(): Flow<List<ItemKey>>
    fun getNotesByIds(ids: Set<String>): Flow<List<SubjectNote>>
    suspend fun insertNotes(notes: List<SubjectNote>)

    // Questions caching operations
    fun getQuestionsBySubject(subjectId: String): Flow<List<ExamQuestion>>
    fun getQuestionKeys(): Flow<List<ItemKey>>
    fun getQuestionsByIds(ids: Set<String>): Flow<List<ExamQuestion>>

    // Flashcards caching operations
    fun getFlashcardsBySubject(subjectId: String): Flow<List<Flashcard>>
    fun getFlashcardTotals(): Flow<List<FlashcardTotals>>
    fun getFlashcardsByIds(ids: Set<String>): Flow<List<Flashcard>>

    // User Progress & Entitlement operations
    suspend fun updateProgress(progress: UserProgress)
    suspend fun enrollPackage(packageId: String)
    suspend fun resetEnrollment()
    suspend fun approvePayment(packageId: String? = null)
    suspend fun updateUsername(newName: String)
    suspend fun completeSubject(subjectId: String)
    suspend fun incrementExamScore(score: Int)
    suspend fun seedDatabaseIfEmpty()

    // Fine-grained Entitlements & Purchase Requests
    suspend fun grantEntitlement(productId: String, reference: String = "")
    fun getEntitlements(): Flow<List<Entitlement>>
    suspend fun savePurchaseRequest(request: PurchaseRequest)
}
