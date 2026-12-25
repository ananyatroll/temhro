package com.example.ui.tools.planner

import com.example.data.StudentCalendarEvent
import java.time.LocalDate
import java.time.LocalTime

/** [activity] is "notes", "questions" or "cards". */
data class StudyBlock(val subject: String, val activity: String, val start: LocalTime, val minutes: Int)

data class PlannedDay(val date: LocalDate, val blocks: List<StudyBlock>)

object WeeklyPlannerEngine {
    private const val LONGEST_BLOCK = 45
    private const val BREAK_MINUTES = 10
    private val activities = listOf("notes", "questions", "cards")

    /** Seven days from [today]. Weak subjects get twice the time, and three times before an exam. */
    fun plan(
        subjects: List<String>,
        weakSubjects: Set<String>,
        minutesPerDay: Int,
        startsAt: LocalTime,
        events: List<StudentCalendarEvent>,
        today: LocalDate
    ): List<PlannedDay> {
        if (subjects.isEmpty()) return emptyList()
        val exams = events.filter { isExam(it.eventType) }
        val blocksPerDay = ((minutesPerDay + LONGEST_BLOCK - 1) / LONGEST_BLOCK).coerceAtLeast(1)
        val given = subjects.associateWith { 0.0 }.toMutableMap()
        val turns = mutableMapOf<String, Int>()

        return (0L until 7L).map { offset ->
            val date = today.plusDays(offset)
            var minute = startsAt.toSecondOfDay() / 60
            var last = ""
            val blocks = (0 until blocksPerDay).mapNotNull { index ->
                val minutes = minutesPerDay / blocksPerDay + if (index < minutesPerDay % blocksPerDay) 1 else 0
                if (minute + minutes > 24 * 60) return@mapNotNull null // the day is over
                val subject = subjects.filter { it != last || subjects.size == 1 }.minBy { given.getValue(it) }
                val examSoon = exams.any { it.subject == subject && it.dateEpochDay - date.toEpochDay() in 0..7 }
                given[subject] = given.getValue(subject) + minutes / (if (examSoon) 3.0 else if (subject in weakSubjects) 2.0 else 1.0)
                val turn = turns.merge(subject, 1, Int::plus)!! - 1
                last = subject
                StudyBlock(subject, activities[turn % activities.size], LocalTime.of(minute / 60, minute % 60), minutes).also {
                    minute += minutes + BREAK_MINUTES
                }
            }
            PlannedDay(date, blocks)
        }
    }

    fun isExam(type: String): Boolean = type.equals("Exam", true) || type.equals("Test", true)
}
