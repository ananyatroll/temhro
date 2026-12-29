package com.example.data

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

/** Every selector shows only its own courses, and all of them. */
class SelectorFiltersTest {

    private fun note(id: String, grade: String) =
        SubjectNote(id = id, subjectId = "biology", unit = "Unit 1", title = id, content = "", gradeLevel = grade)

    private fun question(id: String) =
        ExamQuestion(id, "biology", "Q", "a", "b", "c", "d", "A", "")

    @Test
    fun gradeNineNotesShowOnlyGradeNineAndThereIsNoEueeChoice() {
        val notes = listOf(
            note("euee", "EUEE"), note("g12", "Grade 12"), note("g9a", "Grade 9"),
            note("g10", "Grade 10"), note("g9b", "Grade 9"), note("g11", "Grade 11")
        )
        assertEquals(listOf("Grade 9", "Grade 10", "Grade 11", "Grade 12"), gradeLevelsOf(notes))
        assertEquals(listOf("g9a", "g9b"), notesForGrade(notes, "Grade 9").map { it.id })
        assertEquals(listOf("g12"), notesForGrade(notes, "Grade 12").map { it.id })
        // A subject without grades, and a filter left over from another subject, keep every note
        val department = listOf(note("a", "General"), note("b", "General"))
        assertEquals(department, notesForGrade(department, "All"))
        assertEquals(department, notesForGrade(department, "Grade 9"))
        assertEquals(emptyList<String>(), gradeLevelsOf(department))
    }

    @Test
    fun gradeNineQuestionsShowOnlyGradeNine() {
        val questions = listOf(
            question("bio_q_1"), question("g9_bio_q_1"), question("g10_bio_q_1"), question("g9_bio_q_2")
        )
        assertEquals(listOf("g9_bio_q_1", "g9_bio_q_2"), questionsOfGrade(questions, "Grade 9").map { it.id })
        assertEquals(listOf("bio_q_1"), questionsOfGrade(questions, "EUEE").map { it.id })
        // A grade this split subject does not have gives none, never the other grades
        assertEquals(emptyList<ExamQuestion>(), questionsOfGrade(questions, "Grade 11"))
        assertEquals("All", gradeToPractise(questions, "Grade 11"))
        assertEquals("Grade 9", gradeToPractise(questions, "Grade 9"))
        // A subject that is not split into grades keeps every question
        val department = listOf(question("dept_q_1"), question("dept_q_2"))
        assertEquals(department, questionsOfGrade(department, "Grade 9"))
        assertEquals("Grade 9", gradeToPractise(department, "Grade 9"))
    }

    @Test
    fun departmentSelectorListsEveryCourseOfEveryDepartment() {
        for ((key, name) in ProductCatalog.departmentNames) {
            val curriculum = departmentCurriculum(name).flatMap { it.second }.flatMap { it.second }
            assertTrue("$name has courses", curriculum.isNotEmpty())
            val listed = ProductCatalog.coursesForSelector(key, 2, 1)
            assertEquals("$name lists all its courses once", curriculum.map { it.id }.toSet(), listed.map { it.course }.toSet())
            assertEquals("$name count", curriculum.size, listed.size)
            // The chosen semester comes first, the rest of the department still follows
            val own = listed.takeWhile { it.academicYear == 2 && it.field == "sem1" }
            assertEquals("$name own semester first", curriculum.count { it.id in own.map { course -> course.course } }, own.size)
            for (year in ProductCatalog.yearsWithCourses(name)) {
                assertTrue("$name year $year semesters", ProductCatalog.semestersWithCourses(name, year).isNotEmpty())
            }
        }
        // BAIS year 2 semester 2 has seven courses; the selector shows all 39, not those seven
        assertEquals(7, ProductCatalog.courseProducts("bais", 2).count { it.field == "sem2" })
        assertEquals(39, ProductCatalog.coursesForSelector("bais", 2, 2).size)
    }

    @Test
    fun shortDepartmentNamesFindTheirOwnCourses() {
        val variants = mapOf(
            "Hotel Management" to "hotel_management", "Tourism Management" to "tourism_management",
            "Agriculture" to "agriculture_plant_science", "Biology" to "biology", "Chemistry" to "chemistry",
            "Civil Engineering" to "civil_engineering", "Development Studies" to "development_studies",
            "Education" to "education", "English" to "english_language_literature",
            "Geography" to "geography_environmental", "History" to "history_heritage",
            "Journalism" to "journalism_communication", "Maths" to "mathematics", "Nursing" to "nursing",
            "Pharmacy" to "pharmacy", "Philosophy" to "philosophy", "Public Health" to "public_health",
            "Social Work" to "social_work", "Sociology" to "sociology", "Statistics" to "statistics",
            "BAIS" to "bais", "Management" to "management", "Public Administration" to "padm"
        )
        variants.forEach { (saved, key) ->
            assertEquals(saved, key, ProductCatalog.departmentKeyFor(saved))
            assertEquals(saved, ProductCatalog.departmentNames[key], ProductCatalog.fullDepartmentName(saved))
            assertTrue(saved, departmentCurriculum(ProductCatalog.fullDepartmentName(saved)).isNotEmpty())
        }
    }

    @Test
    fun semesterTwoOnlyYearsAreSemesterTwo() {
        // The label decides the semester, not the place in the list
        assertEquals(listOf(2), ProductCatalog.semestersWithCourses("Chemistry", 1))
        assertEquals(listOf(2), ProductCatalog.semestersWithCourses("Education (Educational Planning and Management)", 1))
        assertEquals(listOf(2), ProductCatalog.semestersWithCourses("History and Heritage Management", 1))
        assertEquals(listOf(2), ProductCatalog.semestersWithCourses("Public Health", 4))
        assertEquals(listOf(1), ProductCatalog.semestersWithCourses("Agriculture and Plant Science", 3))
        // No product for a semester without courses, and the semester with courses has one
        assertEquals(null, ProductCatalog.get("university_chemistry_y1_sem1"))
        assertTrue(ProductCatalog.get("university_chemistry_y1_sem2") != null)
        assertEquals(null, ProductCatalog.get("university_agriculture_plant_science_y3_sem2"))
        assertEquals(null, ProductCatalog.get("university_agriculture_plant_science_y3_full_year"))
        assertTrue(ProductCatalog.get("university_agriculture_plant_science_y3_sem1") != null)
        assertEquals(null, ProductCatalog.get("university_public_health_y4_sem1"))
        assertTrue(ProductCatalog.get("university_public_health_y4_sem2") != null)
        // Every course product sits in the semester its course id names
        for ((key, name) in ProductCatalog.departmentNames) {
            for (year in ProductCatalog.yearsWithCourses(name)) {
                for (course in ProductCatalog.courseProducts(key, year)) {
                    val inId = Regex("_y${year}_s(\\d)_").find(course.course!!)?.groupValues?.get(1)
                    if (inId != null) assertEquals("$name ${course.course}", "sem$inId", course.field)
                }
            }
        }
    }

    @Test
    fun cocFieldsAreReachable() {
        assertEquals(
            listOf("coc_medicine", "coc_dentistry", "coc_pharmacy", "coc_anaesthesia", "coc_law"),
            ProductCatalog.cocProducts.map { it.id }
        )
        assertEquals("coc", ProductCatalog.packageAfter("freshman_sem1"))
    }
}
