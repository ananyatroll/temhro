package com.example.data

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.withContext

class StudentToolsRepository(private val dao: StudentToolsDao) {

    // Calendar
    val allCalendarEvents: Flow<List<StudentCalendarEvent>> = dao.getAllCalendarEvents()

    suspend fun insertCalendarEvent(event: StudentCalendarEvent) = withContext(Dispatchers.IO) {
        dao.insertCalendarEvent(event)
    }

    suspend fun deleteCalendarEvent(id: String) = withContext(Dispatchers.IO) {
        dao.deleteCalendarEvent(id)
    }

    // Tasks
    val allTasks: Flow<List<StudyTask>> = dao.getAllTasks()

    suspend fun insertTask(task: StudyTask) = withContext(Dispatchers.IO) {
        dao.insertTask(task)
    }

    suspend fun updateTaskCompletion(id: String, completed: Boolean) = withContext(Dispatchers.IO) {
        dao.updateTaskCompletion(id, completed)
    }

    suspend fun deleteTask(id: String) = withContext(Dispatchers.IO) {
        dao.deleteTask(id)
    }

    // Grade Planner
    val allGradeCourses: Flow<List<GradeCourse>> = dao.getAllGradeCourses()
    val allAssessments: Flow<List<GradeAssessment>> = dao.getAllAssessments()

    suspend fun insertGradeCourse(course: GradeCourse) = withContext(Dispatchers.IO) {
        dao.insertGradeCourse(course)
    }

    suspend fun deleteGradeCourse(courseId: String) = withContext(Dispatchers.IO) {
        dao.deleteAssessmentsForCourse(courseId)
        dao.deleteGradeCourse(courseId)
    }

    suspend fun insertAssessment(assessment: GradeAssessment) = withContext(Dispatchers.IO) {
        dao.insertAssessment(assessment)
    }

    suspend fun deleteAssessment(assessmentId: String) = withContext(Dispatchers.IO) {
        dao.deleteAssessment(assessmentId)
    }

    // Study Sessions
    val allStudySessions: Flow<List<StudySessionLog>> = dao.getAllStudySessions()

    suspend fun logStudySession(subject: String, minutes: Int, endedAt: Long) = withContext(Dispatchers.IO) {
        // The end time is the id, so the same session can never be counted twice
        dao.insertStudySession(StudySessionLog(id = "timer_$endedAt", subject = subject, durationMinutes = minutes, timestamp = endedAt))
    }

    // Scanned Documents
    val allScannedDocuments: Flow<List<ScannedDocument>> = dao.getAllScannedDocuments()

    suspend fun saveScannedDocument(title: String, pageCount: Int, text: String) = withContext(Dispatchers.IO) {
        dao.insertScannedDocument(ScannedDocument(title = title, pageCount = pageCount, extractedText = text))
    }

    suspend fun restoreScannedDocument(document: ScannedDocument) = withContext(Dispatchers.IO) { dao.insertScannedDocument(document) }

    suspend fun deleteScannedDocument(id: String) = withContext(Dispatchers.IO) {
        dao.deleteScannedDocument(id)
    }

    /**
     * Older versions wrote made-up grades, exams, tasks and goals into the student's tools, again on
     * every start. This takes them out and leaves everything the student added.
     */
    suspend fun removeSampleData() = withContext(Dispatchers.IO) {
        listOf("math_a1", "math_a2", "math_a3", "phys_a1", "phys_a2", "chem_a1", "chem_a2").forEach { dao.deleteAssessment(it) }
        listOf("course_math", "course_physics", "course_chemistry", "course_biology").forEach { dao.deleteCourseIfEmpty(it) }
        listOf("evt_math_exam", "evt_phys_test", "evt_chem_assign").forEach { dao.deleteCalendarEvent(it) }
        listOf("task_math_hw", "task_phys_rev", "task_bio_fc").forEach { dao.deleteTask(it) }
        listOf("goal_week_hours", "goal_practice_mcq").forEach { dao.deleteGoal(it) }
    }

    suspend fun replaceWeekPlan(events: List<StudentCalendarEvent>, fromEpochDay: Long) = withContext(Dispatchers.IO) {
        dao.replaceWeekPlan(events, fromEpochDay)
    }
}
