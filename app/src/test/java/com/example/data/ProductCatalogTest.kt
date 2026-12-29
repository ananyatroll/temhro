package com.example.data

import org.junit.Assert.*
import org.junit.Test

class ProductCatalogTest {

    @Test
    fun testFreshmanProductExpansionAndIsolation() {
        // Natural Science Sem 1 & Sem 2
        val sem1Nat = ProductCatalog.get("freshman_natural_science_y1_sem1")
        assertNotNull(sem1Nat)
        assertEquals(300, sem1Nat?.amount)
        assertEquals(listOf("freshman_natural_science_y1_sem1"), sem1Nat?.entitlementIds())

        val sem2Nat = ProductCatalog.get("freshman_natural_science_y1_sem2")
        assertNotNull(sem2Nat)
        assertEquals(300, sem2Nat?.amount)

        // Natural Science Full Year Bundle
        val fullNat = ProductCatalog.get("freshman_natural_science_y1_full_year")
        assertNotNull(fullNat)
        assertEquals(500, fullNat?.amount)
        assertEquals(
            listOf("freshman_natural_science_y1_sem1", "freshman_natural_science_y1_sem2"),
            fullNat?.entitlementIds()
        )

        // Check grants logic
        assertTrue(ProductCatalog.grants("freshman_natural_science_y1_full_year", "freshman_natural_science_y1_sem1"))
        assertTrue(ProductCatalog.grants("freshman_natural_science_y1_full_year", "freshman_natural_science_y1_sem2"))
        assertFalse(ProductCatalog.grants("freshman_natural_science_y1_sem1", "freshman_natural_science_y1_sem2"))

        // Stream Isolation test: Natural Science purchase MUST NOT grant Social Science
        assertFalse(ProductCatalog.grants("freshman_natural_science_y1_full_year", "freshman_social_science_y1_sem1"))
    }

    @Test
    fun testCocProductsCost300() {
        for (id in listOf("coc_medicine", "coc_dentistry", "coc_pharmacy", "coc_anaesthesia", "coc_law")) {
            assertEquals(id, 300, ProductCatalog.get(id)?.amount)
        }
    }

    @Test
    fun testEveryIdTheBotCanSendOpensTheRightPackage() {
        val expected = mapOf(
            "euee-prep" to setOf("euee_natural", "euee_social"),
            "euee_social" to setOf("euee_natural", "euee_social"),
            "uat" to setOf("aau_uat", "uat_aastu_astu"),
            "uat_all" to setOf("aau_uat", "uat_aastu_astu"),
            "aau_uat" to setOf("aau_uat"),
            "uat_aastu_astu" to setOf("uat_aastu_astu"),
            "exit-exam" to setOf("exit_exam"),
            "university-department" to setOf("department"),
            "university_economics_y3_sem2" to setOf("department"),
            "freshman" to setOf("freshman_natural", "freshman_social")
        )
        expected.forEach { (id, packages) -> assertEquals(id, packages, ProductCatalog.packagesUnlockedBy(id)) }
        assertFalse("freshman_natural" in ProductCatalog.packagesUnlockedBy("freshman_natural_science_y1_sem1"))
    }

    @Test
    fun testUniversityStudentsOrderTheirOwnDepartment() {
        val departments = mapOf(
            "Accounting and Finance" to "accounting_finance", "Economics" to "economics",
            "Management" to "management", "Marketing Management" to "marketing_management",
            "Logistics and Supply Chain Management (LSCM)" to "lscm",
            "Business Administration and Information Systems (BAIS)" to "bais",
            "Public Administration and Development Management (PADM)" to "padm",
            "Computer Science" to "computer_science", "Software Engineering" to "software_engineering",
            "Information Sciences" to "information_sciences",
            "Electrical Engineering" to "electrical_engineering",
            "Mechanical Engineering" to "mechanical_engineering", "Psychology" to "psychology",
            "Political Science and International Relations (PSIR)" to "psir", "Law" to "ethiopian_law",
            "Agriculture and Plant Science" to "agriculture_plant_science", "Biology" to "biology", "Chemistry" to "chemistry", "Civil Engineering" to "civil_engineering", "Development Studies" to "development_studies", "Education (Educational Planning and Management)" to "education", "English Language and Literature" to "english_language_literature", "Geography and Environmental Studies" to "geography_environmental", "History and Heritage Management" to "history_heritage", "Hotel Management (Hospitality)" to "hotel_management", "Journalism and Communication" to "journalism_communication", "Mathematics" to "mathematics", "Nursing (BSc Comprehensive Nursing)" to "nursing", "Pharmacy (BPharm)" to "pharmacy", "Philosophy" to "philosophy", "Public Health" to "public_health", "Social Work" to "social_work", "Sociology" to "sociology", "Statistics" to "statistics", "Tourism Management" to "tourism_management"
        )
        departments.forEach { (name, key) ->
            assertEquals(key, ProductCatalog.departmentKeyFor(name))
            assertEquals(name, ProductCatalog.departmentNames[key])
            assertEquals(300, ProductCatalog.get("university_${key}_y3_sem2")?.amount)
            assertEquals(500, ProductCatalog.get("university_${key}_y3_full_year")?.amount)
        }
        assertEquals(departments.size, ProductCatalog.departmentNames.size)
        assertNull(ProductCatalog.get("university_${ProductCatalog.departmentKeyFor("")}_y3_sem2"))
    }

    @Test
    fun testSeveralCoursesAreOneOrder() {
        for (key in ProductCatalog.departmentNames.keys) {
            val courses = (1..5).flatMap { ProductCatalog.courseProducts(key, it) }.map { it.course!! }
            assertEquals("two courses of $key have the same sign", courses.size, courses.map(ProductCatalog::courseSign).toSet().size)
            val chosen = courses.takeLast(ProductCatalog.MAX_COURSES)
            val order = ProductCatalog.coursesProduct(key, chosen)!!
            assertEquals(order.id, ProductCatalog.coursesProduct(key, chosen.reversed())!!.id)
            assertEquals(order, ProductCatalog.get(order.id))
            assertEquals(chosen.toSet(), ProductCatalog.coursesOf(order.id).map { it.id }.toSet())
            assertTrue(order.id, "${order.id.replaceFirst("university_", "u_")}-en".matches(Regex("[A-Za-z0-9_-]{1,64}")))
            assertEquals("department", ProductCatalog.homePackageFor(order.id))
            assertEquals(emptySet<String>(), ProductCatalog.packagesUnlockedBy(order.id))
            assertNull(ProductCatalog.coursesProduct(key, courses.take(8)))
        }
        // The same words as in the test of the bot
        assertEquals("university_bais_set_6lpfmu", ProductCatalog.coursesProduct("bais", listOf("bais_y2_s1_mgmt", "bais_y2_s1_is"))!!.id)
        assertEquals("university_bais_course_bais_y2_s1_mgmt", ProductCatalog.coursesProduct("bais", listOf("bais_y2_s1_mgmt"))!!.id)
        for (wrong in listOf("university_bais_set_", "university_bais_set_zz", "university_bais_set_zzzzzz", "university_nothing_set_abc")) assertNull(wrong, ProductCatalog.get(wrong))
    }

    @Test
    fun testMoreCoursesGetCheaperOnceThereIsADiscount() {
        val discounts = mapOf(3 to 10, 5 to 20)
        assertEquals(listOf(400, 800, 1080, 1440, 1600, 1920, 2240), (1..7).map { ProductCatalog.coursesPrice(it, 400, discounts) })
    }

    @Test
    fun testOrderOfUseEndsWithTheExitExam() {
        // COC joins after freshman semester 1 when it goes on sale
        assertEquals("aau_uat", ProductCatalog.packageAfter("euee"))
        assertEquals("freshman", ProductCatalog.packageAfter("uat"))
        assertEquals(if (ProductCatalog.COC_ON_SALE) "coc" else "freshman", ProductCatalog.packageAfter("freshman_sem1"))
        assertEquals("freshman", ProductCatalog.packageAfter("coc"))
        assertEquals("department", ProductCatalog.packageAfter("freshman_sem2"))
        assertEquals("exit_exam", ProductCatalog.packageAfter("university"))
        assertEquals("freshman", ProductCatalog.packageAfter("remedial"))
        assertEquals("pkg_remedial_title", com.example.ui.screens.packageTitleKey("remedial_natural"))
        assertEquals("pkg_coc_title", com.example.ui.screens.packageTitleKey("coc_medicine"))
        assertNull(ProductCatalog.packageAfter("exit_exam"))
    }

    @Test
    fun testNoEmptyYearsOrSemesters() {
        // Only the five-year programmes (Civil Engineering, Pharmacy) have a year 5.
        // Psychology has no year 4, Information Sciences year 4 has only semester 1
        for (key in ProductCatalog.departmentNames.keys - setOf("civil_engineering", "pharmacy"))
            assertNull(ProductCatalog.get("university_${key}_y5_sem1"))
        assertEquals(listOf(1, 2, 3, 4, 5), ProductCatalog.yearsWithCourses("Civil Engineering"))
        assertEquals(listOf(1, 2, 3, 4, 5), ProductCatalog.yearsWithCourses("Pharmacy (BPharm)"))
        assertEquals(listOf(2, 3), ProductCatalog.yearsWithCourses("Psychology"))
        assertEquals(listOf(2, 3, 4), ProductCatalog.yearsWithCourses("Information Sciences"))
        assertEquals(listOf(1), ProductCatalog.semestersWithCourses("Information Sciences", 4))
        assertNull(ProductCatalog.get("university_psychology_y4_sem1"))
        assertNull(ProductCatalog.get("university_psychology_y4_full_year"))
        assertNotNull(ProductCatalog.get("university_information_sciences_y4_sem1"))
        assertNull(ProductCatalog.get("university_information_sciences_y4_sem2"))
        assertNull(ProductCatalog.get("university_information_sciences_y4_full_year"))
    }

    @Test
    fun testHomePackage() {
        val expected = mapOf(
            "freshman_natural_science_y1_sem1" to "freshman_natural",
            "freshman_social_science_y1_full_year" to "freshman_social",
            "uat" to "uat_all", "uat_all" to "uat_all", "aau_uat" to "aau_uat",
            "exit-exam" to "exit_exam", "university_economics_y3_sem2" to "department",
            "euee-prep" to "euee_natural", "euee_social" to "euee_social", "coc_law" to "coc_law", "remedial" to "remedial_natural", "remedial_social" to "remedial_social", "freshman" to "freshman_natural"
        )
        expected.forEach { (id, home) -> assertEquals(id, home, ProductCatalog.homePackageFor(id)) }
        // Applying it to an id that is already a home package must change nothing.
        expected.values.forEach { assertEquals(it, ProductCatalog.homePackageFor(it)) }
        assertEquals("euee", ProductCatalog.homePackageFor("euee"))
    }

    @Test
    fun testRequiredProductForSubject() {
        // Natural Sem 1 subject
        val reqNatSem1 = ProductCatalog.requiredProductForSubject("freshman_nat_english_1", "freshman_natural")
        assertEquals("freshman_natural_science_y1_sem1", reqNatSem1)

        // Natural Sem 2 subject
        val reqNatSem2 = ProductCatalog.requiredProductForSubject("freshman_nat_applied_maths", "freshman_natural")
        assertEquals("freshman_natural_science_y1_sem2", reqNatSem2)

        // Social Sem 1 subject
        val reqSocSem1 = ProductCatalog.requiredProductForSubject("freshman_soc_civics", "freshman_social")
        assertEquals("freshman_social_science_y1_sem1", reqSocSem1)

        // COC subjects
        assertEquals("coc_medical", ProductCatalog.requiredProductForSubject("coc_med_1", "coc_medical"))
        assertEquals("coc_law", ProductCatalog.requiredProductForSubject("coc_law_1", "coc_law"))
    }

    @Test
    fun testLegacyCompatibilityMapping() {
        assertTrue(ProductCatalog.legacyMapsTo("freshman_natural", "freshman_natural_science_y1_sem1"))
        assertTrue(ProductCatalog.legacyMapsTo("freshman_natural", "freshman_natural_science_y1_sem2"))
        assertTrue(ProductCatalog.legacyMapsTo("freshman_social", "freshman_social_science_y1_sem1"))
        assertFalse(ProductCatalog.legacyMapsTo("euee_natural", "euee_natural"))
    }
}
