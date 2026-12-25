package com.example.ui.tools.grades

import com.example.data.GradeAssessment
import com.example.data.GradeCourse

data class CourseGrades(
    val doneWeight: Double,
    val points: Double,
    /** Average of the work that has a score; null when there is none yet. */
    val average: Double?,
    /** What the student must score on the rest to reach the target; null when nothing is left. */
    val needed: Double?
) {
    val leftWeight: Double get() = (100.0 - doneWeight).coerceAtLeast(0.0)

    /** The final result if the student scores [pct] on everything that is left. */
    fun finalWith(pct: Double): Double = (points + leftWeight * pct / 100.0).coerceIn(0.0, 100.0)
}

object GradeCalculator {
    /** The grading scale of Ethiopian universities: lowest percentage, letter, grade points. */
    val scale = listOf(
        Triple(90.0, "A+", 4.0), Triple(85.0, "A", 4.0), Triple(80.0, "A-", 3.75),
        Triple(75.0, "B+", 3.5), Triple(70.0, "B", 3.0), Triple(65.0, "B-", 2.75),
        Triple(60.0, "C+", 2.5), Triple(50.0, "C", 2.0), Triple(45.0, "C-", 1.75),
        Triple(40.0, "D", 1.0), Triple(0.0, "F", 0.0)
    )

    private fun row(pct: Double) = scale.first { pct >= it.first || it.first == 0.0 }
    fun letter(pct: Double): String = row(pct).second
    fun gradePoints(pct: Double): Double = row(pct).third

    fun analyze(course: GradeCourse, assessments: List<GradeAssessment>): CourseGrades {
        val scored = assessments.filter { it.courseId == course.id && it.maxScore > 0 && it.weightPercent > 0 }
        val done = scored.sumOf { it.weightPercent }
        val points = scored.sumOf { (it.score / it.maxScore).coerceIn(0.0, 1.0) * it.weightPercent }
        val left = (100.0 - done).coerceAtLeast(0.0)
        return CourseGrades(
            doneWeight = done,
            points = points,
            average = if (done > 0) points / done * 100.0 else null,
            needed = if (left > 0.001) (course.targetGradePct - points) / left * 100.0 else null
        )
    }

    /** GPA of the courses that have at least one score, or null. A course without scores is not an F. */
    fun gpa(courses: List<GradeCourse>, assessments: List<GradeAssessment>): Double? {
        val graded = courses.mapNotNull { course -> analyze(course, assessments).average?.let { course.creditHours.coerceAtLeast(1) to gradePoints(it) } }
        if (graded.isEmpty()) return null
        return graded.sumOf { (credits, points) -> credits * points } / graded.sumOf { it.first }
    }
}
