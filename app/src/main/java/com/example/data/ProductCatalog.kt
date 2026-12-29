package com.example.data

/**
 * Canonical product catalog for Tamhero.
 *
 * Every purchasable access scope is a [Product] with a stable machine-readable [id].
 * The client displays products and creates purchase requests; it NEVER grants paid
 * access locally. Entitlements are granted only after a server-approved redemption.
 */
data class Product(
    /** Stable machine-readable id, e.g. "freshman_natural_science_y1_sem1" */
    val id: String,
    /** Top-level category: "freshman", "university", "coc" */
    val category: String,
    /** Stream for freshman ("natural_science"/"social_science"); null otherwise */
    val stream: String? = null,
    /** Academic year (freshman=1); null for COC */
    val academicYear: Int? = null,
    /** Department key for university products ("computer_science", "law", ...); null otherwise */
    val department: String? = null,
    /** Plan: "sem1", "sem2", "full_year", or "field" (COC) */
    val plan: String,
    /** COC field ("medical"/"law"/"engineering"); null otherwise */
    val field: String? = null,
    /** The one course this product opens, e.g. "bais_y2_s1_mgmt"; null for everything bigger. */
    val course: String? = null,
    /** The courses of an order of several at once; empty for everything else. */
    val courses: List<String> = emptyList(),
    /** Price in ETB. Null = price not configured; UI must not show a buy button. */
    val amount: Int? = null,
    val currency: String = "ETB",
    /** Human-readable short label, e.g. "Semester 1" / "Full Academic Year" */
    val shortLabel: String,
    /** Product ids this product grants (bundle expansion). Empty for atomic products. */
    val grants: List<String> = emptyList()
) {
    /** Entitlement ids this purchase grants. Bundles expand to their children. */
    fun entitlementIds(): List<String> = if (grants.isEmpty()) listOf(id) else grants
}

object ProductCatalog {

    const val PRICE_SEMESTER_ETB = 300
    const val PRICE_FULL_YEAR_ETB = 500
    const val PRICE_COURSE_ETB = 150

    /** The most courses in one order. */
    const val MAX_COURSES = 7

    /**
     * How many percent an order gets cheaper, by the number of courses in it, e.g. 3 to 10. A number that is missing takes the one before it.
     * The bot asks for the money, so its COURSE_DISCOUNT_PERCENT must say the same.
     */
    val COURSE_DISCOUNT_PERCENT: Map<Int, Int> = mapOf(2 to 5, 3 to 10, 4 to 15, 5 to 20, 6 to 25, 7 to 30)

    /** What [count] courses cost together, in whole birr. */
    fun coursesPrice(count: Int, each: Int = PRICE_COURSE_ETB, discounts: Map<Int, Int> = COURSE_DISCOUNT_PERCENT): Int {
        val percent = discounts.filterKeys { it <= count }.maxByOrNull { it.key }?.value ?: 0
        return count * each * (100 - percent) / 100
    }
    const val FULL_YEAR_SAVINGS_ETB = (2 * PRICE_SEMESTER_ETB) - PRICE_FULL_YEAR_ETB // 100

    // ---------------------------------------------------------------------
    // Freshman products (streams fully isolated)
    // ---------------------------------------------------------------------
    private fun freshmanProducts(stream: String, streamPrefix: String): List<Product> {
        val sem1 = "${streamPrefix}_y1_sem1"
        val sem2 = "${streamPrefix}_y1_sem2"
        val full = "${streamPrefix}_y1_full_year"
        return listOf(
            Product(
                id = sem1, category = "freshman", stream = stream, academicYear = 1,
                plan = "sem1", amount = PRICE_SEMESTER_ETB, shortLabel = "Semester 1"
            ),
            Product(
                id = sem2, category = "freshman", stream = stream, academicYear = 1,
                plan = "sem2", amount = PRICE_SEMESTER_ETB, shortLabel = "Semester 2"
            ),
            Product(
                id = full, category = "freshman", stream = stream, academicYear = 1,
                plan = "full_year", amount = PRICE_FULL_YEAR_ETB,
                shortLabel = "Full Academic Year",
                grants = listOf(sem1, sem2)
            )
        )
    }

    val freshmanNaturalProducts = freshmanProducts("natural_science", "freshman_natural_science")
    val freshmanSocialProducts = freshmanProducts("social_science", "freshman_social_science")

    // ---------------------------------------------------------------------
    // University products: university_<department>_y<year>_<plan>
    // Departments mirror the existing department model used in DashboardScreen.
    // ---------------------------------------------------------------------
    /** COC lessons are in the app. The bot has its own COC_ON_SALE setting; change both. */
    const val COC_ON_SALE = true
    const val PRICE_COC_ETB = 300

    /** Product key to the name students see (and the app saves). */
    val departmentNames: Map<String, String> = linkedMapOf(
        "accounting_finance" to "Accounting and Finance",
        "economics" to "Economics",
        "management" to "Management",
        "marketing_management" to "Marketing Management",
        "lscm" to "Logistics and Supply Chain Management (LSCM)",
        "bais" to "Business Administration and Information Systems (BAIS)",
        "padm" to "Public Administration and Development Management (PADM)",
        "computer_science" to "Computer Science",
        "software_engineering" to "Software Engineering",
        "information_sciences" to "Information Sciences",
        "electrical_engineering" to "Electrical Engineering",
        "mechanical_engineering" to "Mechanical Engineering",
        "psychology" to "Psychology",
        "psir" to "Political Science and International Relations (PSIR)",
        "ethiopian_law" to "Law",
        "agriculture_plant_science" to "Agriculture and Plant Science",
        "biology" to "Biology",
        "chemistry" to "Chemistry",
        "civil_engineering" to "Civil Engineering",
        "development_studies" to "Development Studies",
        "education" to "Education (Educational Planning and Management)",
        "english_language_literature" to "English Language and Literature",
        "geography_environmental" to "Geography and Environmental Studies",
        "history_heritage" to "History and Heritage Management",
        "hotel_management" to "Hotel Management (Hospitality)",
        "journalism_communication" to "Journalism and Communication",
        "mathematics" to "Mathematics",
        "nursing" to "Nursing (BSc Comprehensive Nursing)",
        "pharmacy" to "Pharmacy (BPharm)",
        "philosophy" to "Philosophy",
        "public_health" to "Public Health",
        "social_work" to "Social Work",
        "sociology" to "Sociology",
        "statistics" to "Statistics",
        "tourism_management" to "Tourism Management"
    )

    fun universityProducts(departmentKey: String, year: Int): List<Product> {
        val sem1 = "university_${departmentKey}_y${year}_sem1"
        val sem2 = "university_${departmentKey}_y${year}_sem2"
        val full = "university_${departmentKey}_y${year}_full_year"
        return listOf(
            Product(sem1, "university", department = departmentKey, academicYear = year,
                plan = "sem1", amount = PRICE_SEMESTER_ETB, shortLabel = "Semester 1"),
            Product(sem2, "university", department = departmentKey, academicYear = year,
                plan = "sem2", amount = PRICE_SEMESTER_ETB, shortLabel = "Semester 2"),
            Product(full, "university", department = departmentKey, academicYear = year,
                plan = "full_year", amount = PRICE_FULL_YEAR_ETB,
                shortLabel = "Full Academic Year", grants = listOf(sem1, sem2))
        )
    }

    /** The years of a department that have courses. Psychology ends after year 3, so it has no year 4. */
    fun yearsWithCourses(department: String): List<Int> =
        departmentCurriculum(department).mapNotNull { (yearName, semesters) ->
            yearNumberFor(yearName).takeIf { semesters.any { it.second.isNotEmpty() } }
        }

    /** The number in a semester label, "Semester 2" to 2. Some years have only semester 2, so the place in the list is not the semester. */
    fun semesterNumber(label: String): Int = Regex("\\d+").find(label)?.value?.toIntOrNull() ?: 1

    /** The semesters of a year that have courses. Information Sciences year 4 has only semester 1, Chemistry year 1 only semester 2. */
    fun semestersWithCourses(department: String, year: Int): List<Int> =
        departmentCurriculum(department).firstOrNull { yearNumberFor(it.first) == year }?.second
            ?.mapNotNull { (label, courses) -> semesterNumber(label.first).takeIf { courses.isNotEmpty() } }.orEmpty()

    // No product for a semester without courses, and a full year only when both semesters have courses
    private val allUniversityProducts: List<Product> =
        departmentNames.flatMap { (key, name) ->
            yearsWithCourses(name).flatMap { y ->
                val semesters = semestersWithCourses(name, y)
                universityProducts(key, y).filter { product ->
                    when (product.plan) {
                        "sem1" -> 1 in semesters
                        "sem2" -> 2 in semesters
                        else -> semesters == listOf(1, 2)
                    }
                }
            }
        }

    // Single courses: university_<department>_course_<course id>. The bot reads the same ids from its courses.json.
    private const val COURSE_MARK = "_course_"

    private val coursesByProduct: Map<String, Pair<Product, StudySubject>> = departmentNames.flatMap { (key, name) ->
        departmentCurriculum(name).flatMap { (yearName, semesters) ->
            semesters.flatMap { (label, courses) ->
                courses.map { course ->
                    Product(
                        "university_$key$COURSE_MARK${course.id}", "university", department = key, academicYear = yearNumberFor(yearName),
                        plan = "course", field = "sem${semesterNumber(label.first)}", course = course.id, amount = PRICE_COURSE_ETB, shortLabel = course.name
                    ) to course
                }
            }
        }
    }.associateBy { it.first.id }

    /** The courses of one department and year that can be bought one by one, semester by semester. */
    fun courseProducts(departmentKey: String, year: Int): List<Product> =
        coursesByProduct.values.map { it.first }.filter { it.department == departmentKey && it.academicYear == year }

    /** Every course of a department, all years and semesters, the student's own semester first. The selector lists them all, not one semester. */
    fun coursesForSelector(departmentKey: String, year: Int, semester: Int): List<Product> =
        (1..5).flatMap { courseProducts(departmentKey, it) }
            .sortedWith(compareBy({ if (it.academicYear == year && it.field == "sem$semester") 0 else 1 }, { it.academicYear }, { it.field }, { it.shortLabel }))

    fun courseProduct(departmentKey: String, courseId: String): Product? = coursesByProduct["university_$departmentKey$COURSE_MARK$courseId"]?.first

    fun courseOf(productId: String): StudySubject? = coursesByProduct[productId]?.second

    // Several courses in one order: university_<department>_set_<three signs for each course>.
    // The signs come from the course id, so the order still fits in a Telegram link and a new course changes no old order. The bot makes the same ones.
    private const val SET_MARK = "_set_"

    internal fun courseSign(courseId: String): String {
        val number = java.util.zip.CRC32().apply { update(courseId.toByteArray()) }.value % (36 * 36 * 36)
        return number.toString(36).padStart(3, '0')
    }

    /** One order for these courses of one department. Null for none, for too many, and for a course the department does not have. */
    fun coursesProduct(departmentKey: String, courseIds: Collection<String>): Product? {
        val courses = courseIds.distinct().map { courseProduct(departmentKey, it) ?: return null }.sortedBy { courseSign(it.course!!) }
        if (courses.size !in 1..MAX_COURSES) return null
        val first = courses.minWith(compareBy({ it.academicYear }, { it.field }))
        if (courses.size == 1) return first
        return Product(
            "university_$departmentKey$SET_MARK" + courses.joinToString("") { courseSign(it.course!!) }, "university", department = departmentKey, academicYear = first.academicYear,
            plan = "courses", field = first.field, courses = courses.map { it.course!! }, amount = coursesPrice(courses.size), shortLabel = departmentNames.getValue(departmentKey),
            grants = courses.map { it.id }
        )
    }

    private fun courseSet(productId: String): Product? {
        if (SET_MARK !in productId || !productId.startsWith("university_")) return null
        val key = productId.removePrefix("university_").substringBefore(SET_MARK)
        val signs = productId.substringAfter(SET_MARK).chunked(3)
        val bySign = coursesByProduct.values.map { it.first }.filter { it.department == key }.associateBy { courseSign(it.course!!) }
        return coursesProduct(key, signs.map { bySign[it]?.course ?: return null })?.takeIf { it.id == productId }
    }

    /** The courses that owning [productId] opens one by one; empty for a semester or another package. */
    fun coursesOf(productId: String): List<StudySubject> = courseOf(productId)?.let(::listOf) ?: courseSet(productId)?.grants.orEmpty().mapNotNull(::courseOf)

    /** The department whose shared lessons come with a bought course. */
    fun departmentOfCourses(productId: String): String? = (coursesByProduct[productId]?.first ?: courseSet(productId))?.department?.let(departmentNames::get)

    // ---------------------------------------------------------------------
    // COC products — price is 300 ETB across all fields with lessons
    // ---------------------------------------------------------------------
    val cocProducts = listOf(
        Product("coc_medicine", "coc", plan = "field", field = "medicine", amount = PRICE_COC_ETB, shortLabel = "Medicine COC"),
        Product("coc_dentistry", "coc", plan = "field", field = "dentistry", amount = PRICE_COC_ETB, shortLabel = "Dental Medicine COC"),
        Product("coc_pharmacy", "coc", plan = "field", field = "pharmacy", amount = PRICE_COC_ETB, shortLabel = "Pharmacy COC"),
        Product("coc_anaesthesia", "coc", plan = "field", field = "anaesthesia", amount = PRICE_COC_ETB, shortLabel = "Anaesthesia COC"),
        Product("coc_law", "coc", plan = "field", field = "law", amount = PRICE_COC_ETB, shortLabel = "Law COC")
    )
    // UAT Products — AAU UAT, Joint AASTU / ASTU UAT & All UAT Bundle (400 ETB)
    // ---------------------------------------------------------------------
    val uatProducts = listOf(
        Product("aau_uat", "uat", plan = "university", field = "aau", amount = 300, shortLabel = "AAU UAT"),
        Product("uat_aastu_astu", "uat", plan = "university", field = "aastu_astu", amount = 300, shortLabel = "AASTU & ASTU UAT"),
        Product("uat_all", "uat", plan = "bundle", field = "all_uat", amount = 400, shortLabel = "All (AAU + AASTU & ASTU) UAT", grants = listOf("uat_all", "aau_uat", "uat_aastu_astu"))
    )

    private val examProducts = listOf(
        Product("euee_natural", "euee", stream = "natural_science", plan = "full_package", amount = 300, shortLabel = "ESSLCE Prep"),
        Product("euee_social", "euee", stream = "social_science", plan = "full_package", amount = 300, shortLabel = "ESSLCE Prep"),
        Product("exit_exam", "exit_exam", plan = "full_package", amount = 300, shortLabel = "Exit Exam Prep")
    )

    /** Works like EUEE prep, one package for each stream and at the same price. */
    private val remedialProducts = listOf(
        Product("remedial_natural", "remedial", stream = "natural_science", plan = "full_package", amount = 300, shortLabel = "Remedial"),
        Product("remedial_social", "remedial", stream = "social_science", plan = "full_package", amount = 300, shortLabel = "Remedial")
    )

    /** The kind of package an app package id or a product id belongs to. */
    fun familyOf(id: String): String = when {
        id.startsWith("freshman") -> "freshman"
        id.startsWith("university") || id.startsWith("department") -> "university"
        id.startsWith("exit") -> "exit_exam"
        id.startsWith("coc") -> "coc"
        id.startsWith("remedial") -> "remedial"
        "uat" in id -> "uat"
        else -> "euee"
    }

    /** The order students use the app in. After the exit exam there is nothing more. */
    private val steps = listOf("euee", "uat", "freshman_sem1", "coc", "freshman_sem2", "university", "exit_exam")

    /** The package that comes after [step] (a family, or a freshman semester); null after the last one. */
    fun packageAfter(step: String): String? {
        // Remedial students take it in place of the EUEE steps, and go on to their first year
        if (step == "remedial") return "freshman"
        val next = steps.drop(steps.indexOf(step) + 1).firstOrNull { it != "coc" || COC_ON_SALE } ?: return null
        return when {
            step !in steps -> null
            next == "uat" -> "aau_uat"
            next == "university" -> "department"
            else -> next.substringBefore("_sem")
        }
    }

    private val all: List<Product> =
        examProducts + remedialProducts + freshmanNaturalProducts + freshmanSocialProducts + allUniversityProducts + coursesByProduct.values.map { it.first } + cocProducts + uatProducts

    private val byId: Map<String, Product> = all.associateBy { it.id }

    fun get(id: String): Product? = byId[id] ?: courseSet(id)

    fun isKnown(productId: String): Boolean = get(productId) != null

    /**
     * Resolve a (possibly bundle) product id into the concrete entitlement ids it grants.
     * Unknown ids resolve to themselves so the backend can introduce new atomic products.
     */
    fun expandEntitlements(productId: String): List<String> =
        get(productId)?.entitlementIds() ?: listOf(productId)

    /** True if [grantedId] (what the user owns) satisfies [requiredId] (what content needs). */
    fun grants(grantedId: String, requiredId: String): Boolean {
        if (grantedId == requiredId) return true
        return get(grantedId)?.entitlementIds()?.contains(requiredId) == true
    }

    /**
     * The product ids required to unlock content belonging to a given subject.
     * Returns the atomic semester/field-level product id (never a bundle).
     */
    fun requiredProductForSubject(subjectId: String, subjectPackageId: String): String? {
        return when (subjectPackageId) {
            "freshman_natural" ->
                if (subjectId in NATURAL_SEM1_SUBJECTS) "freshman_natural_science_y1_sem1"
                else "freshman_natural_science_y1_sem2"
            "freshman_social" ->
                if (subjectId in SOCIAL_SEM1_SUBJECTS) "freshman_social_science_y1_sem1"
                else "freshman_social_science_y1_sem2"
            else -> if (subjectPackageId.startsWith("coc_")) subjectPackageId else null
        }
    }

    /**
     * The subject packages that owning [productId] opens in full. Covers the
     * bot's own names (such as "exit-exam") and ids saved by older app versions.
     *
     * Semester-level freshman products are absent on purpose: they open only some
     * subjects, which [requiredProductForSubject] decides.
     */
    fun packagesUnlockedBy(productId: String): Set<String> = when {
        productId.startsWith("euee") || productId == "grade12" -> setOf("euee_natural", "euee_social")
        productId == "aau_uat" || productId == "aau_uat_full" -> setOf("aau_uat")
        productId.startsWith("uat_aastu_astu") -> setOf("uat_aastu_astu")
        productId.startsWith("uat") -> setOf("aau_uat", "uat_aastu_astu")
        productId.startsWith("exit") -> setOf("exit_exam")
        COURSE_MARK in productId || SET_MARK in productId -> emptySet() // opens those courses, not the department
        productId.startsWith("remedial") -> setOf("remedial_natural", "remedial_social")
        productId.startsWith("university") || productId.startsWith("department") -> setOf("department")
        productId == "freshman" -> setOf("freshman_natural", "freshman_social")
        else -> setOf(productId)
    }

    /** The package whose home screen a student should see after buying [productId]. */
    fun homePackageFor(productId: String): String = when {
        productId == "euee" -> productId // the student's saved stream decides
        productId == "euee_social" -> productId
        COURSE_MARK in productId || SET_MARK in productId -> "department"
        productId == "remedial_social" -> productId
        productId.startsWith("freshman_natural") -> "freshman_natural"
        productId.startsWith("freshman_social") -> "freshman_social"
        else -> packagesUnlockedBy(productId).let { if (it == ALL_UAT) "uat_all" else it.first() }
    }

    private val ALL_UAT = setOf("aau_uat", "uat_aastu_astu")

    /** A department that was saved in other words, such as "BAIS", under the name it has in the lists. */
    fun fullDepartmentName(saved: String): String = departmentNames[departmentKeyFor(saved)] ?: saved

    fun isDepartment(saved: String): Boolean = departmentKeyFor(saved) in departmentNames

    // Maps the existing academicDepartment display strings to stable keys.
    fun departmentKeyFor(displayName: String): String {
        departmentNames.entries.firstOrNull { it.value == displayName }?.let { return it.key }
        val lower = displayName.lowercase()
        return when {
            lower.contains("agriculture") -> "agriculture_plant_science"
            lower.contains("plant science") -> "agriculture_plant_science"
            lower.contains("civil") -> "civil_engineering"
            lower.contains("development studies") -> "development_studies"
            lower.contains("education") -> "education"
            lower.contains("english language") -> "english_language_literature"
            lower.contains("geography") -> "geography_environmental"
            lower.contains("history") -> "history_heritage"
            lower.contains("hotel") -> "hotel_management"
            lower.contains("journalism") -> "journalism_communication"
            lower.contains("mathematics") -> "mathematics"
            lower.contains("nursing") -> "nursing"
            lower.contains("pharmacy") -> "pharmacy"
            lower.contains("philosophy") -> "philosophy"
            lower.contains("public health") -> "public_health"
            lower.contains("social work") -> "social_work"
            lower.contains("sociology") -> "sociology"
            lower.contains("statistics") -> "statistics"
            lower.contains("tourism") -> "tourism_management"
            lower.contains("biology") -> "biology"
            lower.contains("chemistry") -> "chemistry"
            lower.contains("account") -> "accounting_finance"
            lower.contains("econ") -> "economics"
            lower.contains("electr") -> "electrical_engineering"
            lower.contains("software") -> "software_engineering"
            lower.contains("computer") -> "computer_science"
            lower.contains("info") && lower.contains("science") -> "information_sciences"
            lower.contains("mechanic") -> "mechanical_engineering"
            lower.contains("psych") -> "psychology"
            lower.contains("psir") || lower.contains("political") -> "psir"
            lower.contains("law") -> "ethiopian_law"
            lower.contains("lscm") || lower.contains("logistics") -> "lscm"
            lower.contains("bais") || lower.contains("business administration") -> "bais"
            lower.contains("public health") -> "public_health"
            lower.contains("padm") || lower.contains("public") -> "padm"
            lower.contains("marketing") -> "marketing_management"
            lower.contains("hotel") -> "hotel_management"
            lower.contains("tourism") -> "tourism_management"
            lower.contains("agricultur") -> "agriculture_plant_science"
            lower.contains("biolog") -> "biology"
            lower.contains("chemistr") -> "chemistry"
            lower.contains("civil") -> "civil_engineering"
            lower.contains("development") -> "development_studies"
            lower.contains("education") -> "education"
            lower.contains("english") -> "english_language_literature"
            lower.contains("geograph") -> "geography_environmental"
            lower.contains("histor") -> "history_heritage"
            lower.contains("journal") -> "journalism_communication"
            lower.contains("math") -> "mathematics"
            lower.contains("nursing") -> "nursing"
            lower.contains("pharmacy") -> "pharmacy"
            lower.contains("philosoph") -> "philosophy"
            lower.contains("public health") -> "public_health"
            lower.contains("social work") -> "social_work"
            lower.contains("sociolog") -> "sociology"
            lower.contains("statistic") -> "statistics"
            lower.contains("manage") -> "management"
            else -> lower.replace(Regex("[^a-z0-9]+"), "_").trim('_')
        }
    }

    fun yearNumberFor(yearLabel: String): Int {
        val digits = Regex("\\d+").find(yearLabel)?.value
        return digits?.toIntOrNull() ?: 2
    }

    // ---------------------------------------------------------------------
    // Freshman semester membership (derived from the seeded curriculum split)
    // ---------------------------------------------------------------------
    private val NATURAL_SEM1_SUBJECTS = setOf(
        "freshman_nat_english_1", "freshman_nat_psychology", "freshman_nat_geography",
        "freshman_nat_critical_thinking", "freshman_nat_physical_fitness",
        "freshman_nat_maths", "freshman_nat_physics", "freshman_nat_history"
    )
    private val SOCIAL_SEM1_SUBJECTS = setOf(
        "freshman_soc_civics", "freshman_soc_anthropology", "freshman_soc_english_1",
        "freshman_soc_global_trends", "freshman_soc_economics",
        "freshman_soc_emerging_tech", "freshman_soc_entrepreneurship"
    )

    // Backward compatibility ------------------------------------------------

    /**
     * Legacy package ids (from the pre-scoped entitlement model) map to the
     * product scopes the old whole-package purchases covered, so existing
     * purchases keep working.
     */
    fun legacyPackageToEntitlements(packageId: String): List<String> = when (packageId) {
        "freshman_natural", "freshman" -> expandEntitlements("freshman_natural_science_y1_full_year")
        "freshman_social" -> expandEntitlements("freshman_social_science_y1_full_year")
        else -> emptyList() // department/euee/etc. retain their own legacy handling
    }

    fun legacyMapsTo(packageId: String, productId: String): Boolean {
        return legacyPackageToEntitlements(packageId).contains(productId)
    }
}
