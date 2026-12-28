package com.example.data

import androidx.room.Entity
import androidx.room.Ignore
import androidx.room.PrimaryKey

@Entity(tableName = "entitlements")
data class Entitlement(
    @PrimaryKey val productId: String,
    val grantedAtMillis: Long = System.currentTimeMillis(),
    /** Server purchase reference that granted this entitlement (for audit). */
    val purchaseReference: String = ""
)

@Entity(tableName = "purchase_requests")
data class PurchaseRequest(
    @PrimaryKey val reference: String, // the product id, so each product has one row
    val productId: String,
    val category: String,
    val stream: String? = null,
    val academicYear: Int? = null,
    val department: String? = null,
    val plan: String = "sem1",
    val amount: Int = 0,
    val currency: String = "ETB",
    val language: String = "en",
    val status: String = "pending", // "pending", "approved", "rejected", "redeemed"
    val payerName: String = "",
    val transactionId: String = "",
    val createdAtMillis: Long = System.currentTimeMillis()
)

const val DEFAULT_USERNAME = "Student"

@Entity(tableName = "user_progress")
data class UserProgress(
    @PrimaryKey val id: String = "primary_user",
    val username: String = DEFAULT_USERNAME,
    val activePackageId: String? = null,
    val purchasedPackageId: String = "", // Comma-separated purchased package IDs (e.g. "euee_natural")
    val completedSubjects: String = "", // Comma-separated subject IDs (e.g. "biology,chemistry")
    val telegramConnected: Boolean = false,
    val scoreCount: Int = 0,
    val examsCompleted: Int = 0,
    val paymentStatus: String = "none", // "none", "pending", "approved"
    val paymentTxnId: String = "",
    val paymentSenderPhone: String = "",
    val paymentScreenshotPath: String = ""
)

@Entity(tableName = "study_subjects")
data class StudySubject(
    @PrimaryKey val id: String,
    val name: String,
    val icon: String, // "biology", "civics", "chemistry", "anthropology"
    val packageId: String = "euee"
)

@Entity(tableName = "subject_notes")
data class SubjectNote(
    @PrimaryKey val id: String,
    val subjectId: String,
    val unit: String, // "UNIT 1", "UNIT 2", etc.
    val title: String,
    val content: String,
    val gradeLevel: String = "Grade 9", // "Grade 9", "Grade 10", "Grade 11", "Grade 12", "General"
    val releaseDate: String = "" // ISO date string "yyyy-MM-dd" – empty means always available
) {
    /** "Unit 2" when the unit is named after its only note, so the name is not shown twice. */
    @get:Ignore
    val unitLabel: String get() = if (unit.endsWith(title, ignoreCase = true)) unit.dropLast(title.length).trimEnd(' ', ':', '-') else unit
}

@Entity(tableName = "exam_questions")
data class ExamQuestion(
    @PrimaryKey val id: String,
    val subjectId: String,
    val questionText: String,
    val optionA: String,
    val optionB: String,
    val optionC: String,
    val optionD: String,
    val correctOption: String, // "A", "B", "C", or "D"
    val explanation: String,
    val unit: String = "All"
) {
    /** The ids of the Grade 9-12 questions tell their grade, e.g. g9_math_q_1; the others are for the entrance exam. */
    @get:Ignore
    val grade: String get() = GRADE_ID.find(id)?.let { "Grade ${it.groupValues[1]}" } ?: "EUEE"

    /** Without the number and label it had in its own book, such as "Q523. [Algebra] [Easy]": the app has its own order. */
    @get:Ignore
    val shownText: String get() = questionText.replaceFirst(BOOK_LABEL, "")

    private companion object {
        val GRADE_ID = Regex("^(?:soc_)?(?:g|Grade)(9|1[0-2])(?=_|[A-Z])")
        val BOOK_LABEL = Regex("""^(?:Q?\d+\.?\s*(?=[\[(]))?(?:\[[^\]]*\]\s*)*?(?:\[[^\]]*\b(?:Easy|Medium|Hard)\]|\((?:Easy|Medium|Hard)\))\.?\s*""")
    }
}

@Entity(tableName = "flashcards")
data class Flashcard(
    @PrimaryKey val id: String,
    val subjectId: String,
    val front: String,
    val back: String,
    val isStarred: Boolean = false,
    val isKnown: Boolean = false,
    val gradeLevel: String = "Grade 9",
    val unit: String = "All"
) {
    /** The question without its label, e.g. "(Grade 9 Biology, Unit 1 - Card 50)"; the card shows the grade anyway. */
    @get:Ignore
    val questionText: String get() = front.replace(CARD_LABEL, "")

    private companion object {
        val CARD_LABEL = Regex("""^[\[(].*?Card \d+[\])]\s*""")
    }
}

@Entity(tableName = "analyzed_videos")
data class AnalyzedVideo(
    @PrimaryKey val id: String,
    val subjectId: String,
    val videoUrl: String,
    val title: String,
    val duration: String,
    val description: String,
    val domainOrDepartment: String, // "University Department" or "EXIT EXAM"
    val conceptMapping: String,
    val summary: String,
    val keyTerms: String,
    val questionsJson: String // Serialized JSON representation of custom practice questions
)

