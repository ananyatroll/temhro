package com.example.data

import android.content.Context
import android.util.Log
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.sync.Mutex
import kotlinx.coroutines.sync.withLock
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.emitAll
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.flow.flowOn
import kotlinx.coroutines.withContext

/** Raise this when the notes, questions or courses in this package are added to or corrected; the lesson files have LESSONS_VERSION. */
private const val CONTENT_VERSION = 13
private const val SUBJECTS = 133

class StudyRepository(
    private val dao: EducationDao,
    private val context: Context
) : DataRepository {

    private val TAG = "TinatRoomFlow"

    override val userProgress: Flow<UserProgress?> = dao.getUserProgress()
    override val subjects: Flow<List<StudySubject>> = dao.getSubjects()

    // SQLite on older Android versions allows at most 999 bound values per query.
    private fun <T> queryByIds(ids: Set<String>, query: (List<String>) -> Flow<List<T>>): Flow<List<T>> {
        if (ids.isEmpty()) return flowOf(emptyList())
        return combine(ids.chunked(900).map(query)) { chunks -> chunks.toList().flatten() }
    }

    private val prefs = context.getSharedPreferences("offline_study_local_cache", Context.MODE_PRIVATE)
    private val lessonsLock = Mutex()
    private val readySubjects = java.util.concurrent.ConcurrentHashMap.newKeySet<String>()

    override val subjectsWithLessonFiles: Set<String> by lazy { LessonFiles.setsBySubject(context).keys }

    /**
     * Puts the lessons of one subject in the database the first time they are needed. All subjects at once
     * would keep a slow phone busy for minutes and fill its memory.
     */
    override suspend fun prepareLessons(subjectId: String) {
        if (subjectId in readySubjects || subjectId !in subjectsWithLessonFiles) return
        withContext(Dispatchers.IO) {
            lessonsLock.withLock {
                if (subjectId in readySubjects) return@withLock
                val key = "lessons_$subjectId"
                // Remembers one question too: the settings can outlive the database
                val (version, question) = prefs.getString(key, null)?.split(":", limit = 2)?.takeIf { it.size == 2 } ?: listOf("", "")
                if (version != "$LESSONS_VERSION" || dao.getQuestionById(question) == null) {
                    val lessons = LessonFiles.read(context, subjectId)
                    dao.replaceLessons(subjectId, lessons)
                    prefs.edit().putString(key, "$LESSONS_VERSION:${lessons.questions.first().id}").apply()
                }
                readySubjects += subjectId
            }
        }
    }

    private fun <T> withLessons(subjectId: String, rows: Flow<List<T>>): Flow<List<T>> = flow {
        try {
            prepareLessons(subjectId)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) { // a full phone, for example: what is there already can still be read, and the next visit tries again
            Log.e(TAG, "The lessons of $subjectId were not put in the database", e)
        }
        emitAll(rows)
    }.flowOn(Dispatchers.IO)

    override fun getNotesBySubject(subjectId: String): Flow<List<SubjectNote>> = withLessons(subjectId, dao.getNotesBySubject(subjectId))
    override fun getNoteKeys(): Flow<List<ItemKey>> = dao.getNoteKeys()
    override fun getNotesByIds(ids: Set<String>): Flow<List<SubjectNote>> = queryByIds(ids, dao::getNotesByIds)

    override fun getQuestionsBySubject(subjectId: String): Flow<List<ExamQuestion>> = withLessons(subjectId, dao.getQuestionsBySubject(subjectId))
    override fun getQuestionKeys(): Flow<List<ItemKey>> = dao.getQuestionKeys()
    override fun getQuestionsByIds(ids: Set<String>): Flow<List<ExamQuestion>> = queryByIds(ids, dao::getQuestionsByIds)

    override fun getFlashcardsBySubject(subjectId: String): Flow<List<Flashcard>> = withLessons(subjectId, dao.getFlashcardsBySubject(subjectId))
    override fun getFlashcardKeys(): Flow<List<ItemKey>> = dao.getFlashcardKeys()
    override fun getSubjectsWithFlashcards(): Flow<List<String>> = dao.getSubjectsWithFlashcards()
    override fun getFlashcardsByIds(ids: Set<String>): Flow<List<Flashcard>> = queryByIds(ids, dao::getFlashcardsByIds)

    override suspend fun updateProgress(progress: UserProgress) = withContext(Dispatchers.IO) {
        dao.insertUserProgress(progress)
    }

    private val progressLock = Mutex()

    /** One change at a time and always on the newest row, so a purchase is never overwritten by an older copy of it. */
    private suspend fun changeProgress(change: suspend (UserProgress) -> UserProgress) = withContext(Dispatchers.IO) {
        progressLock.withLock { dao.insertUserProgress(change(dao.getUserProgressDirect() ?: UserProgress())) }
    }

    private fun mainPackage(id: String?): String = if (id == null || id == "euee" || id == "euee_prep" || id == "grade12") "euee_natural" else id

    private fun listOfIds(joined: String): List<String> = joined.split(",").map { it.trim() }.filter { it.isNotEmpty() }

    override suspend fun enrollPackage(packageId: String) = changeProgress { it.copy(activePackageId = mainPackage(packageId)) }

    override suspend fun resetEnrollment() = changeProgress {
        it.copy(
            activePackageId = null,
            paymentStatus = if (it.paymentStatus == "approved") "approved" else "none",
            paymentTxnId = "",
            paymentSenderPhone = "",
            paymentScreenshotPath = ""
        )
    }

    override suspend fun approvePayment(packageId: String?) = changeProgress {
        val bought = mainPackage(packageId ?: it.activePackageId)
        it.copy(
            paymentStatus = "approved",
            activePackageId = ProductCatalog.homePackageFor(bought),
            purchasedPackageId = (listOfIds(it.purchasedPackageId) + bought).distinct().joinToString(",")
        )
    }

    override suspend fun unlockEverything() {
        val everyPackage = dao.getSubjects().first { it.isNotEmpty() }.map { it.packageId }
        changeProgress { it.copy(paymentStatus = "approved", purchasedPackageId = (listOfIds(it.purchasedPackageId) + everyPackage).distinct().joinToString(",")) }
    }

    override suspend fun updateUsername(newName: String) = changeProgress { it.copy(username = newName) }

    override suspend fun completeSubject(subjectId: String) = changeProgress {
        it.copy(completedSubjects = (listOfIds(it.completedSubjects) + subjectId).distinct().joinToString(","))
    }

    override suspend fun incrementExamScore(score: Int) = changeProgress { it.copy(scoreCount = it.scoreCount + score, examsCompleted = it.examsCompleted + 1) }

    override suspend fun seedDatabaseIfEmpty() = withContext(Dispatchers.IO) {
        if (dao.getUserProgressDirect() == null) dao.insertUserProgress(UserProgress())

        // Phones that already have the app get the notes and questions that were added after they installed it
        val hasNewContent = prefs.getInt("content_version", 0) < CONTENT_VERSION

        // The settings can outlive the database, so the rows are counted as well
        if (hasNewContent || dao.getSubjectsCount() < SUBJECTS || dao.getQuestionsCount() < 1200 || dao.getFlashcardsCount() < 170) {
            val subjectsList = listOf(
                // EUEE Natural Science Stream Subjects
                StudySubject("euee_nat_maths", "Mathematics", "maths", "euee_natural"),
                StudySubject("euee_nat_english", "English", "english", "euee_natural"),
                StudySubject("euee_nat_aptitude", "Aptitude (SAT)", "aptitude", "euee_natural"),
                StudySubject("euee_nat_physics", "Physics", "physics", "euee_natural"),
                StudySubject("biology", "Biology", "biology", "euee_natural"),
                StudySubject("chemistry", "Chemistry", "chemistry", "euee_natural"),

                // EUEE Social Science Stream Subjects
                StudySubject("euee_soc_history", "History", "history", "euee_social"),
                StudySubject("euee_soc_geography", "Geography", "geography", "euee_social"),
                StudySubject("euee_soc_maths", "Mathematics", "maths", "euee_social"),
                StudySubject("euee_soc_english", "English", "english", "euee_social"),
                StudySubject("euee_soc_economics", "Economics", "economics", "euee_social"),
                StudySubject("euee_soc_aptitude", "Aptitude (SAT)", "aptitude", "euee_social"),

                // Remedial
                StudySubject("remedial_nat_maths", "Mathematics", "maths", "remedial_natural"),
                StudySubject("remedial_nat_english", "English", "english", "remedial_natural"),
                StudySubject("remedial_nat_biology", "Biology", "biology", "remedial_natural"),
                StudySubject("remedial_nat_chemistry", "Chemistry", "chemistry", "remedial_natural"),
                StudySubject("remedial_nat_physics", "Physics", "physics", "remedial_natural"),
                StudySubject("remedial_soc_maths", "Mathematics", "maths", "remedial_social"),
                StudySubject("remedial_soc_english", "English", "english", "remedial_social"),
                StudySubject("remedial_soc_geography", "Geography", "geography", "remedial_social"),
                StudySubject("remedial_soc_history", "History", "history", "remedial_social"),

                // Freshman Natural Science – Semester I
                StudySubject("freshman_nat_english_1", "Communicative English Language Skills I – FLEn 1111", "english", "freshman_natural"),
                StudySubject("freshman_nat_psychology", "General Psychology – Psyc1011", "psychology", "freshman_natural"),
                StudySubject("freshman_nat_geography", "Geography of Ethiopia and the Horn – GeES 1011", "geography", "freshman_natural"),
                StudySubject("freshman_nat_critical_thinking", "Critical Thinking – LoCT 1011", "psychology", "freshman_natural"),
                StudySubject("freshman_nat_physical_fitness", "Physical Fitness – SpSc1011", "fitness", "freshman_natural"),
                StudySubject("freshman_nat_maths", "Mathematics for Natural Sciences – Math 1011", "maths", "freshman_natural"),
                StudySubject("freshman_nat_physics", "General Physics – PHYS 1011", "physics", "freshman_natural"),
                StudySubject("freshman_nat_history", "History of Ethiopia and the Horn – HIST 1012", "history", "freshman_natural"),

                // Freshman Natural Science – Semester II
                StudySubject("freshman_nat_applied_maths", "Applied Mathematics I – Math 1041", "maths", "freshman_natural"),
                StudySubject("freshman_nat_english_2", "Communicative English Language Skills II 2024 – FLEn 1122", "english", "freshman_natural"),
                StudySubject("freshman_nat_computer_programming", "Computer Programming – SECT 1082", "computer", "freshman_natural"),
                StudySubject("freshman_nat_entrepreneurship", "Entrepreneurship – MGMT 1012", "business", "freshman_natural"),
                StudySubject("freshman_nat_emerging_tech", "Introduction to Emerging Technologies – EmTe 1012", "computer", "freshman_natural"),
                StudySubject("freshman_nat_anthropology", "Social Anthropology – Anth 1012", "anthropology", "freshman_natural"),
                StudySubject("freshman_nat_civics", "Moral and Civics Education – MCiE 1012", "civics", "freshman_natural"),
                StudySubject("freshman_nat_biology", "General biology", "biology", "freshman_natural"),
                StudySubject("freshman_nat_chemistry", "General chemistry", "chemistry", "freshman_natural"),

                // Freshman Social Science – Semester I
                StudySubject("freshman_soc_civics", "Moral and Civics Education – MCiE 1012", "civics", "freshman_social"),
                StudySubject("freshman_soc_anthropology", "Social Anthropology – Anth 1012", "anthropology", "freshman_social"),
                StudySubject("freshman_soc_english_1", "Communicative English Language Skills I – FLEn 1111", "english", "freshman_social"),
                StudySubject("freshman_soc_global_trends", "Global Trends – GlTr 1012", "geography", "freshman_social"),
                StudySubject("freshman_soc_economics", "Economics – Econ 1011", "economics", "freshman_social"),
                StudySubject("freshman_soc_emerging_tech", "Introduction to Emerging Technologies – EmTe 1012", "computer", "freshman_social"),
                StudySubject("freshman_soc_entrepreneurship", "Entrepreneurship – MGMT 1012", "business", "freshman_social"),

                // Freshman Social Science – Semester II
                StudySubject("freshman_soc_geography", "Geography of Ethiopia and the Horn – GeES 1011", "geography", "freshman_social"),
                StudySubject("freshman_soc_history", "History of Ethiopia and the Horn – HIST 1012", "history", "freshman_social"),
                StudySubject("freshman_soc_inclusiveness", "Inclusiveness – SNIE1112", "groups", "freshman_social"),
                StudySubject("freshman_soc_physical_fitness", "Physical Fitness – SpSc1011", "fitness", "freshman_social"),
                StudySubject("freshman_soc_english_2", "Communicative English Language Skills II 2024 – FLEn 1122", "english", "freshman_social"),
                StudySubject("freshman_soc_psychology", "General Psychology – Psyc1011", "psychology", "freshman_social"),
                StudySubject("freshman_soc_maths", "Mathematics for Social Sciences – Math 1012", "maths", "freshman_social"),
                StudySubject("freshman_soc_critical_thinking", "Critical Thinking – LoCT 1011", "psychology", "freshman_social"),

                // (AAU, AASTU & ASTU) UAT Prep Packages
                // 1. AAU UAT (Addis Ababa University Track)
                StudySubject("uat_verbal", "Verbal Reasoning & English Comprehension", "english", "aau_uat"),
                StudySubject("uat_quantitative", "Quantitative & Analytical Reasoning", "maths", "aau_uat"),

                // 2. AASTU & ASTU UAT (Joint Science & Technology Track)
                StudySubject("uat_tech_maths", "STEM Mathematics & Advanced Reasoning", "maths", "uat_aastu_astu"),
                StudySubject("uat_tech_physics", "Applied Engineering Physics & Mechanics", "physics", "uat_aastu_astu"),
                StudySubject("uat_tech_verbal", "Technical English & Logical Aptitude", "english", "uat_aastu_astu"),

                // COC department preference exam
                StudySubject("coc_medicine", "Medicine COC", "biology", "coc_medicine"),
                StudySubject("coc_dentistry", "Dental Medicine COC", "biology", "coc_dentistry"),
                StudySubject("coc_pharmacy", "Pharmacy COC", "chemistry", "coc_pharmacy"),
                StudySubject("coc_anaesthesia", "Anaesthesia COC", "biology", "coc_anaesthesia"),
                StudySubject("coc_law", "Law COC", "civics", "coc_law"),

                // University Department Package
                StudySubject("dept_accounting", "Accounting and Finance", "accounting", "department"),
                StudySubject("dept_economics", "Economics", "economics", "department"),
                StudySubject("dept_management", "Management", "management", "department"),
                StudySubject("dept_lscm", "Logistics and Supply Chain Management (LSCM)", "logistics", "department"),
                StudySubject("dept_bais", "Business Administration and Information Systems (BAIS)", "bais", "department"),
                StudySubject("dept_psir", "Political Science and International Relations (PSIR)", "psir", "department"),
                StudySubject("dept_marketing", "Marketing Management", "marketing", "department"),
                StudySubject("dept_padm", "Public Administration and Development Management (PADM)", "padm", "department"),
                StudySubject("dept_cs", "Computer Science", "computer", "department"),
                StudySubject("dept_info_sci", "Information Sciences", "info_sci", "department"),
                StudySubject("dept_psychology", "Psychology", "psychology", "department"),
                StudySubject("dept_software", "Software Engineering", "software", "department"),
                StudySubject("dept_mechanical", "Mechanical Engineering", "mechanical", "department"),
                StudySubject("dept_electrical", "Electrical Engineering", "electrical", "department"),
                StudySubject("dept_law", "Law", "civics", "department"),
                StudySubject("dept_agri", "Agriculture and Plant Science", "biology", "department"),
                StudySubject("dept_bio", "Biology", "biology", "department"),
                StudySubject("dept_chem", "Chemistry", "chemistry", "department"),
                StudySubject("dept_civil", "Civil Engineering", "mechanical", "department"),
                StudySubject("dept_devs", "Development Studies", "groups", "department"),
                StudySubject("dept_educ", "Education (Educational Planning and Management)", "groups", "department"),
                StudySubject("dept_engl", "English Language and Literature", "english", "department"),
                StudySubject("dept_geog", "Geography and Environmental Studies", "geography", "department"),
                StudySubject("dept_hist", "History and Heritage Management", "history", "department"),
                StudySubject("dept_hotel", "Hotel Management (Hospitality)", "business", "department"),
                StudySubject("dept_journ", "Journalism and Communication", "english", "department"),
                StudySubject("dept_math", "Mathematics", "maths", "department"),
                StudySubject("dept_nurs", "Nursing (BSc Comprehensive Nursing)", "biology", "department"),
                StudySubject("dept_pharm", "Pharmacy (BPharm)", "chemistry", "department"),
                StudySubject("dept_phil", "Philosophy", "psychology", "department"),
                StudySubject("dept_pubh", "Public Health", "biology", "department"),
                StudySubject("dept_socw", "Social Work", "groups", "department"),
                StudySubject("dept_soci", "Sociology", "groups", "department"),
                StudySubject("dept_stat", "Statistics", "analytics", "department"),
                StudySubject("dept_tour", "Tourism Management", "business", "department"),

                // Exit Exam Prep Package
                StudySubject("exit_accounting", "Accounting and Finance Exit Exam", "accounting", "exit_exam"),
                StudySubject("exit_economics", "Economics Exit Exam", "economics", "exit_exam"),
                StudySubject("exit_management", "Management Exit Exam", "management", "exit_exam"),
                StudySubject("exit_lscm", "Logistics and Supply Chain Management Exit Exam", "logistics", "exit_exam"),
                StudySubject("exit_bais", "Business Administration and Information Systems Exit Exam", "bais", "exit_exam"),
                StudySubject("exit_psir", "Political Science and International Relations Exit Exam", "psir", "exit_exam"),
                StudySubject("exit_marketing", "Marketing Management Exit Exam", "marketing", "exit_exam"),
                StudySubject("exit_padm", "Public Administration and Development Management Exit Exam", "padm", "exit_exam"),
                StudySubject("exit_cs", "Computer Science Exit Exam", "computer", "exit_exam"),
                StudySubject("exit_info_sci", "Information Sciences Exit Exam", "info_sci", "exit_exam"),
                StudySubject("exit_psychology", "Psychology Exit Exam", "psychology", "exit_exam"),
                StudySubject("exit_software", "Software Engineering Exit Exam", "software", "exit_exam"),
                StudySubject("exit_mechanical", "Mechanical Engineering Exit Exam", "mechanical", "exit_exam"),
                StudySubject("exit_electrical", "Electrical Engineering Exit Exam", "electrical", "exit_exam"),
                StudySubject("exit_law", "Law Exit Exam", "civics", "exit_exam"),
                StudySubject("exit_agri", "Agriculture and Plant Science Exit Exam", "biology", "exit_exam"),
                StudySubject("exit_bio", "Biology Exit Exam", "biology", "exit_exam"),
                StudySubject("exit_chem", "Chemistry Exit Exam", "chemistry", "exit_exam"),
                StudySubject("exit_civil", "Civil Engineering Exit Exam", "mechanical", "exit_exam"),
                StudySubject("exit_devs", "Development Studies Exit Exam", "groups", "exit_exam"),
                StudySubject("exit_educ", "Education Exit Exam", "groups", "exit_exam"),
                StudySubject("exit_engl", "English Language and Literature Exit Exam", "english", "exit_exam"),
                StudySubject("exit_geog", "Geography and Environmental Studies Exit Exam", "geography", "exit_exam"),
                StudySubject("exit_hist", "History and Heritage Management Exit Exam", "history", "exit_exam"),
                StudySubject("exit_hotel", "Hotel Management Exit Exam", "business", "exit_exam"),
                StudySubject("exit_journ", "Journalism and Communication Exit Exam", "english", "exit_exam"),
                StudySubject("exit_math", "Mathematics Exit Exam", "maths", "exit_exam"),
                StudySubject("exit_nurs", "Nursing Exit Exam", "biology", "exit_exam"),
                StudySubject("exit_pharm", "Pharmacy Exit Exam", "chemistry", "exit_exam"),
                StudySubject("exit_phil", "Philosophy Exit Exam", "psychology", "exit_exam"),
                StudySubject("exit_pubh", "Public Health Exit Exam", "biology", "exit_exam"),
                StudySubject("exit_socw", "Social Work Exit Exam", "groups", "exit_exam"),
                StudySubject("exit_soci", "Sociology Exit Exam", "groups", "exit_exam"),
                StudySubject("exit_stat", "Statistics Exit Exam", "analytics", "exit_exam"),
                StudySubject("exit_tour", "Tourism Management Exit Exam", "business", "exit_exam")
            )

            val questionsList = listOf(
                // Biology
                ExamQuestion(
                    "bio_q_1", "biology",
                    "Which organelle in plant and animal cells is primarily responsible for performing cellular respiration and generating ATP?",
                    "Lysosome", "Mitochondria", "Golgi Body", "Endoplasmic Reticulum",
                    "B",
                    "Mitochondria convert glucose and oxygen into ATP, the energetic cellular currency, through structural Krebs and Electron Transport cycles."
                ),
                ExamQuestion(
                    "bio_q_2", "biology",
                    "What organic macromolecules are primarily synthesized by cellular ribosomes?",
                    "Lipids", "Carbohydrates", "Proteins", "Nucleic Acids",
                    "C",
                    "Ribosomes decode messenger RNA transcripts into chains of amino acids, successfully folding them into functional structural proteins."
                ),

                // Civics
                ExamQuestion(
                    "civ_q_1", "civics",
                    "Which form of government structure constitutionally shares sovereign governing powers between a national entity and regional states?",
                    "Unitary state", "Federal system", "Absolutist monarchy", "Anarchy",
                    "B",
                    "Federalism explicitly guarantees dual levels of government authority and regional states within a unified national constitution."
                ),
                ExamQuestion(
                    "civ_q_2", "civics",
                    "Obeying constitutional laws and paying direct socioeconomic taxes are considered what type of citizenship traits?",
                    "Optional social hobbies", "Fundamental civic duties", "Professional privileges", "Leisure selections",
                    "B",
                    "Citizenship requires fulfilling fundamental legal and financial duties like tax compliance to build municipal resources and welfare."
                ),

                // Chemistry
                ExamQuestion(
                    "chem_q_1", "chemistry",
                    "A chemical linkage formed by the physical sharing of valence electron pairs is classified as which type of bond?",
                    "Ionic bond", "Covalent bond", "Hydrogen bond", "Metallic bond",
                    "B",
                    "Covalent bonds share electrons between non-metallic atoms to achieve stable, full octet electronic shell configurations."
                ),
                ExamQuestion(
                    "chem_q_2", "chemistry",
                    "At standard temperatures, pure neutral water yields which specific pH value on the logarithmic acid-base index?",
                    "Zero", "Five", "Seven", "Fourteen",
                    "C",
                    "A neutral aqueous environment indicates equivalent concentrations of H⁺ and OH⁻ ions, scoring exactly 7 on the logarithmic scale."
                ),

                // Anthropology
                ExamQuestion(
                    "anth_q_1", "anthropology",
                    "Which field is NOT classified as one of the four traditional disciplines comprising academic anthropology?",
                    "Linguistic Anthropology", "Biological Anthropology", "Cultural Anthropology", "Astrological Science",
                    "D",
                    "Astrology is a pseudoscience of stars. Human anthropology focuses strictly on linguistics, cultural systems, biology, and archaeology."
                ),
                ExamQuestion(
                    "anth_q_2", "anthropology",
                    "The legendary fossilized hominid remains named Lucy (Dinkinesh), found in the Afar Rift, are taxonomically classified as which ancient species?",
                    "Homo erectus", "Australopithecus afarensis", "Homo neanderthalensis", "Homo habilis",
                    "B",
                    "Australopithecus afarensis is the bipedal hominid ancestor dating back 3.2 million years, with Lucy being its quintessential specimen."
                )
            ) + UatQuestionsLoader.loadUatQuestions(context) + getFreshmanQuestions() + getSemester2Questions() + getUatQuestions() + getEueeQuestions() + getDepartmentQuestions()

            val flashcardsList = listOf(
                // Biology
                Flashcard("bio_fc_1", "biology", "Mitochondria", "Cell 'powerhouse' responsible for structural ATP generation via cellular respiration.", false, false),
                Flashcard("bio_fc_2", "biology", "Chlorophyll", "Green pigment inside plant chloroplasts that captures photons during photosynthesis.", false, false),
                Flashcard("bio_fc_3", "biology", "Eukaryote", "Cell structure with a distinct membrane-bound nucleus and specialized organelles.", false, false),

                // Civics
                Flashcard("civ_fc_1", "civics", "Federalism", "System of government where power is shared between a national center and regional states.", false, false),
                Flashcard("civ_fc_2", "civics", "Civic Duty", "Binding responsibilities of a citizen including obeying laws and active tax compliance.", false, false),
                Flashcard("civ_fc_3", "civics", "Sovereignty", "The supreme power or legal authority of a nation to govern itself independently.", false, false),

                // Chemistry
                Flashcard("chem_fc_1", "chemistry", "Covalent Bond", "Strong atomic attraction caused by mutual sharing of valence electron orbits.", false, false),
                Flashcard("chem_fc_2", "chemistry", "Acid", "Compound yielding a high concentration of H⁺ ions with clean acidic pH levels below 7.", false, false),
                Flashcard("chem_fc_3", "chemistry", "Stoichiometry", "The calculation of quantitative weights and volumes of chemical reactants and products.", false, false),

                // Anthropology
                Flashcard("anth_fc_1", "anthropology", "Lucy (Dinkinesh)", "Famous bipedal Australopithecus afarensis skeleton discovered in Afar in 1974.", false, false),
                Flashcard("anth_fc_2", "anthropology", "Four-Field Approach", "Traditional fields: Archaeology, Cultural, Biological, and Linguistic Anthropology.", false, false),
                Flashcard("anth_fc_3", "anthropology", "Bipedalism", "The evolutionary anatomical capacity to stand and walk upright on two legs.", false, false)
            ) + getEueeFlashcards() + getFreshmanFlashcards() + getDepartmentFlashcards()

            dao.replaceBaseContent(subjectsList, questionsList, flashcardsList)
            prefs.edit().putInt("content_version", CONTENT_VERSION).apply()
            Log.d(TAG, "Put ${subjectsList.size} subjects, ${questionsList.size} questions and ${flashcardsList.size} cards in the database")
        }
    }

    private fun getFreshmanQuestions(): List<ExamQuestion> {
        return listOf(
            // Natural Science Semester I questions
            ExamQuestion("fn_q_nat_phy1", "freshman_nat_physics", "Which of the following is a vector quantity in General Physics?", "Temperature", "Mass", "Velocity", "Distance", "C", "Velocity has both magnitude and direction, making it a vector quantity, unlike distance or temperature."),
            ExamQuestion("fn_q_nat_phy2", "freshman_nat_physics", "According to Newton's Second Law of Motion, force is equal to:", "Mass multiplied by acceleration (F = ma)", "Mass divided by velocity", "Work divided by time", "Energy multiplied by distance", "A", "Newton's Second Law defines force as the product of mass and acceleration (F = ma)."),
            ExamQuestion("fn_q_nat_phy3", "freshman_nat_physics", "What principle states that any fluid pressure applied to an enclosed system is transmitted undiminished?", "Bernoulli's Principle", "Pascal's Principle", "Archimedes' Principle", "Hooke's Law", "B", "Pascal's principle states that pressure changes applied to an enclosed fluid are transmitted equally throughout."),
            ExamQuestion("fn_q_nat_eng1", "freshman_nat_english_1", "Identify the passive form of: 'The developer compiled the applet safely.'", "The applet was safely compiled by the developer.", "The applet is safely compiling the developer.", "The developer was safely compiling the applet.", "The applet safely compiled the developer.", "A", "Passive voice puts the objective item ('The applet') at the subject position, followed by past participle of auxiliary verb ('was compiled')."),
            ExamQuestion("fn_q_nat_emt", "freshman_nat_emerging_tech", "Which emerging technology acts as a secure, decentralized, and immutable ledger?", "Internet of Things", "Cloud Server", "Blockchain Technology", "Artificial Intelligence", "C", "A blockchain uses cryptographically connected blocks to maintain a distributed ledger across peer networks safely."),
            ExamQuestion("fn_q_nat_ant", "freshman_nat_anthropology", "The evaluation of local cultures based on their own criteria rather than external comparison is called what?", "Ethnocentrism", "Cultural Relativism", "Cultural Adaptation", "Modern Assimilation", "B", "Cultural Relativism argues that beliefs and values should be appreciated based on the culture's own internal logic."),
            ExamQuestion("fn_q_nat_ent", "freshman_nat_entrepreneurship", "What is the crucial first step in the entrepreneurial process before mobilizing capital?", "Launching the IPO", "Assessing market profits", "Identifying a market opportunity or gap", "Hiring administrative staff", "C", "Identifying a feasible opportunity or market gap is the creative spark that begins any entrepreneurial journey."),
            ExamQuestion("fn_q_nat_civ", "freshman_nat_civics", "A system stating that all citizens are subject to constitutional laws regardless of their status is called:", "Rule of Law", "Unitary Hegemony", "Autocratic Sovereignty", "Anarchy", "A", "Rule of Law guarantees that laws are applied equally and fairly to all individuals without select exception."),

            // Social Science Semester I questions
            ExamQuestion("fn_q_soc_eng1", "freshman_soc_english_1", "Identify the passive form of: 'The developer compiled the applet safely.'", "The applet was safely compiled by the developer.", "The applet is safely compiling the developer.", "The developer was safely compiling the applet.", "The applet safely compiled the developer.", "A", "Passive voice puts the objective item ('The applet') at the subject position, followed by past participle of auxiliary verb ('was compiled')."),
            ExamQuestion("fn_q_soc_emt", "freshman_soc_emerging_tech", "Which emerging technology acts as a secure, decentralized, and immutable ledger?", "Internet of Things", "Cloud Server", "Blockchain Technology", "Artificial Intelligence", "C", "A blockchain uses cryptographically connected blocks to maintain a distributed ledger across peer networks safely."),
            ExamQuestion("fn_q_soc_ant", "freshman_soc_anthropology", "The evaluation of local cultures based on their own criteria rather than external comparison is called what?", "Ethnocentrism", "Cultural Relativism", "Cultural Adaptation", "Modern Assimilation", "B", "Cultural Relativism argues that beliefs and values should be appreciated based on the culture's own internal logic."),
            ExamQuestion("fn_q_soc_eco", "freshman_soc_economics", "What economic term represents the phenomenon where human wants exceed the available resources?", "Inflation", "Scarcity", "Equilibrium", "Oversupply", "B", "Scarcity is the fundamental economic problem where resources are limited but human demands are infinite."),
            ExamQuestion("fn_q_soc_ent", "freshman_soc_entrepreneurship", "What is the crucial first step in the entrepreneurial process before mobilizing capital?", "Launching the IPO", "Assessing market profits", "Identifying a market opportunity or gap", "Hiring administrative staff", "C", "Identifying a feasible opportunity or market gap is the creative spark that begins any entrepreneurial journey."),
            ExamQuestion("fn_q_soc_civ", "freshman_soc_civics", "A system stating that all citizens are subject to constitutional laws regardless of their status is called:", "Rule of Law", "Unitary Hegemony", "Autocratic Sovereignty", "Anarchy", "A", "Rule of Law guarantees that laws are applied equally and fairly to all individuals without select exception."),
            ExamQuestion("fn_q_soc_gt", "freshman_soc_global_trends", "The rapid integration of world economies, communications, and social processes is called:", "Nationalization", "Insulation", "Globalization", "Decentralization", "C", "Globalization describes the interconnected flow of ideas, commerce, trade, and culture across geographic boundaries.")
        )
    }

    private fun getSemester2Questions(): List<ExamQuestion> {
        return listOf(
            // Natural Science Semester II questions
            ExamQuestion("fn_q_nat_spsc", "freshman_nat_physical_fitness", "Which fitness component refers to the ability of a muscle to exert high force repeatedly?", "Muscular Strength", "Muscular Endurance", "Flexibility", "Agility", "B", "Muscular endurance tracks repetitive physical force over duration, while strength represents maximum singular output."),
            ExamQuestion("fn_q_nat_hist", "freshman_nat_history", "The historical victory of Ethiopian forces against Italian invaders in 1896 took place in which location?", "Gondar", "Axum", "Adwa", "Mekelle", "C", "The Battle of Adwa in 1896 secured Ethiopian sovereignty and became a globally recognized symbol of freedom."),
            ExamQuestion("fn_q_nat_lct", "freshman_nat_critical_thinking", "What logical fallacy claims an argument is wrong because the speaker's personal traits are attacked?", "Straw Man", "Ad Hominem", "Slippery Slope", "Circular Logic", "B", "Ad Hominem literally means 'to the man', where a speaker attacks personal integrity instead of addressing logic."),
            ExamQuestion("fn_q_nat_geo", "freshman_nat_geography", "Which of the following is the largest river basin in Ethiopia, flowing westward into Sudan?", "Awash Basin", "Abay (Nile) Basin", "Omo Gibe Basin", "Wabi Shebelle Basin", "B", "The Abay (Blue Nile) Basin is Ethiopia's largest river system by water volume and flows westward towards Sudan."),
            ExamQuestion("fn_q_nat_psych", "freshman_nat_psychology", "What learning behavior process is demonstrated when a biological response pairs with a neutral sound stimulus?", "Operant Conditioning", "Classical Conditioning", "Social Observation", "Trial-and-Error Learning", "B", "Ivan Pavlov demonstrated Classical Conditioning by pairing salivation with neutral auditory indicators like a metronome/bell."),
            ExamQuestion("fn_q_nat_eng2", "freshman_nat_english_2", "Which section of an academic research paper details list of books, journals, and materials consulted?", "Introduction", "Methodology", "Bibliography or References", "Abstract", "C", "A Bibliography or References list provides bibliographic credits to all sources referenced throughout research."),

            // Social Science Semester II questions
            ExamQuestion("fn_q_soc_spsc", "freshman_soc_physical_fitness", "Which fitness component refers to the ability of a muscle to exert high force repeatedly?", "Muscular Strength", "Muscular Endurance", "Flexibility", "Agility", "B", "Muscular endurance tracks repetitive physical force over duration, while strength represents maximum singular output."),
            ExamQuestion("fn_q_soc_hist", "freshman_soc_history", "The historical victory of Ethiopian forces against Italian invaders in 1896 took place in which location?", "Gondar", "Axum", "Adwa", "Mekelle", "C", "The Battle of Adwa in 1896 secured Ethiopian sovereignty and became a globally recognized symbol of freedom."),
            ExamQuestion("fn_q_soc_lct", "freshman_soc_critical_thinking", "What logical fallacy claims an argument is wrong because the speaker's personal traits are attacked?", "Straw Man", "Ad Hominem", "Slippery Slope", "Circular Logic", "B", "Ad Hominem literally means 'to the man', where a speaker attacks personal integrity instead of addressing logic."),
            ExamQuestion("fn_q_soc_geo", "freshman_soc_geography", "Which of the following is the largest river basin in Ethiopia, flowing westward into Sudan?", "Awash Basin", "Abay (Nile) Basin", "Omo Gibe Basin", "Wabi Shebelle Basin", "B", "The Abay (Blue Nile) Basin is Ethiopia's largest river system by water volume and flows westward towards Sudan."),
            ExamQuestion("fn_q_soc_incl", "freshman_soc_inclusiveness", "What is the primary objective of implementing Inclusiveness policies in schools and workspace?", "Isolating children with learning difficulties", "Removing barriers to support equal participation for everyone", "Simplifying exams for top performers", "Eliminating tests entirely", "B", "Inclusiveness focuses on removing physical, social, and academic barriers to ensure equal access and belonging for all."),
            ExamQuestion("fn_q_soc_psych", "freshman_soc_psychology", "What learning behavior process is demonstrated when a biological response pairs with a neutral sound stimulus?", "Operant Conditioning", "Classical Conditioning", "Social Observation", "Trial-and-Error Learning", "B", "Ivan Pavlov demonstrated Classical Conditioning by pairing salivation with neutral auditory indicators like a metronome/bell."),
            ExamQuestion("fn_q_soc_eng2", "freshman_soc_english_2", "Which section of an academic research paper details list of books, journals, and materials consulted?", "Introduction", "Methodology", "Bibliography or References", "Abstract", "C", "A Bibliography or References list provides bibliographic credits to all sources referenced throughout research."),
            ExamQuestion("fn_q_soc_smath", "freshman_soc_maths", "In set theory, what operation collects all unique elements belonging to both Set A and Set B?", "Intersection", "Difference", "Union", "Complement", "C", "The Union operation (A U B) aggregates every unique element present within either or both sets.")
        )
    }

    private fun getUatQuestions(): List<ExamQuestion> {
        return listOf(
            ExamQuestion("uat_q1", "uat_verbal", "Select the pair that completes: FLOWERS : BOUQUET :: ______ : ______", "Stars : Galaxy", "Trees : Desert", "Soldiers : Camp", "Students : University", "A", "A group of flowers constitutes a bouquet; similarly, a group of stars constitutes a galaxy."),
            ExamQuestion("uat_q2", "uat_quantitative", "If 20% of a certain number is equal to 45, what is 80% of that same number?", "90", "180", "135", "360", "B", "If 20% is 45, then 80% (which is 20% * 4) must be equal to 45 * 4 = 180."),
            ExamQuestion("uat_q3", "uat_quantitative", "Five students (A, B, C, D, E) stand in line. A must stand ahead of B. C stands immediately after D. If D is third, where does E stand if A is second?", "First", "Fourth", "Fifth", "Cannot be determined", "A", "D is third, so C is fourth. A is second and must stand ahead of B, so B is fifth. Only the first place is left for E."),
            ExamQuestion("uat_q4", "uat_verbal", "Identify the synonym of the word 'Pernicious' as used in formal language contexts.", "Beneficial", "Harmful or destructive", "Unbelievable", "Intricate", "B", "Pernicious means having a harmful effect, especially in a gradual, passive, or subtle way."),
            // AASTU & ASTU Joint Science & Technology Questions
            ExamQuestion("uat_tech_q1", "uat_tech_maths", "Evaluate the limit: lim(x->0) [sin(5x) / x].", "0", "1", "5", "Undefined", "C", "Standard calculus trigonometric limit lim(x->0) [sin(kx)/x] = k. Hence lim(x->0) [sin(5x)/x] = 5."),
            ExamQuestion("uat_tech_q2", "uat_tech_maths", "If matrix A has determinant 4, what is the determinant of 3*A for a 2x2 matrix?", "12", "36", "48", "64", "B", "For an n x n matrix, det(k*A) = k^n * det(A). Here n=2 and k=3, so det(3*A) = 3^2 * 4 = 9 * 4 = 36."),
            ExamQuestion("uat_tech_q3", "uat_tech_physics", "A particle moves in a circular path of radius 2m at constant speed 4 m/s. What is its centripetal acceleration?", "2 m/s²", "4 m/s²", "8 m/s²", "16 m/s²", "C", "Centripetal acceleration a_c = v² / r = (4)² / 2 = 16 / 2 = 8 m/s²."),
            ExamQuestion("uat_tech_q4", "uat_tech_physics", "According to Kirchhoff's Current Law (KCL), the algebraic sum of currents entering any circuit node is:", "Equal to total voltage", "Equal to zero", "Proportional to resistance", "Infinite", "B", "Kirchhoff's Current Law states that charge is conserved, so sum of currents entering a node equals sum leaving it (total sum = 0)."),
            ExamQuestion("uat_tech_q5", "uat_tech_verbal", "Identify the relationship: HYPOTHESIS : EXPERIMENTATION :: PREMISE : ______", "Conclusion", "Assumption", "Argumentation", "Contradiction", "C", "A hypothesis is tested through experimentation; a premise is substantiated through argumentation.")
        )
    }

    private fun getFreshmanFlashcards(): List<Flashcard> {
        return listOf(
            // ===== NATURAL SCIENCE – Semester I Flashcards =====
            // General Physics (Phys 1011) – Natural only
            Flashcard("fn_fc_nat_phy1", "freshman_nat_physics", "Vector Quantity", "A physical quantity having both magnitude and direction (e.g., Velocity, Acceleration, Force). Chapter 1.", false, false, "Chapter 1"),
            Flashcard("fn_fc_nat_phy2", "freshman_nat_physics", "Newton's 2nd Law", "F = ma. Net force is directly proportional to acceleration and mass. Chapter 2.", false, false, "Chapter 2"),
            Flashcard("fn_fc_nat_phy3", "freshman_nat_physics", "Pascal's Principle", "Pressure applied to an enclosed static fluid is transmitted undiminished throughout. Chapter 3.", false, false, "Chapter 3"),
            Flashcard("fn_fc_nat_phy4", "freshman_nat_physics", "Doppler Effect", "Apparent shift in wave frequency due to relative motion between source and observer. Chapter 4.", false, false, "Chapter 4"),

            // Communicative English I – Both tracks
            Flashcard("fn_fc_nat_eng1_1", "freshman_nat_english_1", "Active Voice", "When the subject performs the action. Example: 'The team won.' Chapter 1.", false, false, "Chapter 1"),
            Flashcard("fn_fc_nat_eng1_2", "freshman_nat_english_1", "Passive Voice", "Action recipient occupies the subject position. Chapter 2.", false, false, "Chapter 2"),
            Flashcard("fn_fc_nat_eng1_3", "freshman_nat_english_1", "Skimming", "Reading quickly to identify overall thesis and main points. Chapter 3.", false, false, "Chapter 3"),
            Flashcard("fn_fc_nat_eng1_4", "freshman_nat_english_1", "Discourse Marker", "Words connecting paragraphs smoothly like 'Furthermore' or 'However'. Chapter 4.", false, false, "Chapter 4"),
            Flashcard("fn_fc_soc_eng1_1", "freshman_soc_english_1", "Active Voice", "When the subject performs the action. Example: 'The team won.' Chapter 1.", false, false, "Chapter 1"),
            Flashcard("fn_fc_soc_eng1_2", "freshman_soc_english_1", "Passive Voice", "Action recipient occupies the subject position. Chapter 2.", false, false, "Chapter 2"),
            Flashcard("fn_fc_soc_eng1_3", "freshman_soc_english_1", "Skimming", "Reading quickly to identify overall thesis and main points. Chapter 3.", false, false, "Chapter 3"),
            Flashcard("fn_fc_soc_eng1_4", "freshman_soc_english_1", "Discourse Marker", "Words connecting paragraphs smoothly like 'Furthermore' or 'However'. Chapter 4.", false, false, "Chapter 4"),

            // Emerging Tech – Both tracks
            Flashcard("fn_fc_nat_emt1", "freshman_nat_emerging_tech", "IoT (Internet of Things)", "Connected sensors sharing data automatically. Chapter 1.", false, false, "Chapter 1"),
            Flashcard("fn_fc_nat_emt2", "freshman_nat_emerging_tech", "Big Data 3Vs", "Volume, Velocity, and Variety defining modern data streams. Chapter 2.", false, false, "Chapter 2"),
            Flashcard("fn_fc_nat_emt3", "freshman_nat_emerging_tech", "Blockchain", "Decentralized immutable ledger using cryptographic blocks. Chapter 3.", false, false, "Chapter 3"),
            Flashcard("fn_fc_nat_emt4", "freshman_nat_emerging_tech", "Cyber Ethics", "Moral guidelines governing AI, surveillance, and data security. Chapter 4.", false, false, "Chapter 4"),
            Flashcard("fn_fc_soc_emt1", "freshman_soc_emerging_tech", "IoT (Internet of Things)", "Connected sensors sharing data automatically. Chapter 1.", false, false, "Chapter 1"),
            Flashcard("fn_fc_soc_emt2", "freshman_soc_emerging_tech", "Big Data 3Vs", "Volume, Velocity, and Variety defining modern data streams. Chapter 2.", false, false, "Chapter 2"),
            Flashcard("fn_fc_soc_emt3", "freshman_soc_emerging_tech", "Blockchain", "Decentralized immutable ledger using cryptographic blocks. Chapter 3.", false, false, "Chapter 3"),
            Flashcard("fn_fc_soc_emt4", "freshman_soc_emerging_tech", "Cyber Ethics", "Moral guidelines governing AI, surveillance, and data security. Chapter 4.", false, false, "Chapter 4"),

            // Social Anthropology – Both tracks
            Flashcard("fn_fc_nat_ant1", "freshman_nat_anthropology", "Cultural Relativism", "Evaluating cultures by their own context rather than external standards. Chapter 1.", false, false, "Chapter 1"),
            Flashcard("fn_fc_nat_ant2", "freshman_nat_anthropology", "Ethnocentrism", "Judging another culture using one's own cultural norms as superior. Chapter 2.", false, false, "Chapter 2"),
            Flashcard("fn_fc_nat_ant3", "freshman_nat_anthropology", "Dinkinesh (Lucy)", "Australopithecus afarensis fossil discovered in Hadar, Ethiopia. Chapter 3.", false, false, "Chapter 3"),
            Flashcard("fn_fc_nat_ant4", "freshman_nat_anthropology", "Patrilineal Descent", "Tracing lineage and inheritance through the paternal father's line. Chapter 4.", false, false, "Chapter 4"),
            Flashcard("fn_fc_soc_ant1", "freshman_soc_anthropology", "Cultural Relativism", "Evaluating cultures by their own context rather than external standards. Chapter 1.", false, false, "Chapter 1"),
            Flashcard("fn_fc_soc_ant2", "freshman_soc_anthropology", "Ethnocentrism", "Judging another culture using one's own cultural norms as superior. Chapter 2.", false, false, "Chapter 2"),
            Flashcard("fn_fc_soc_ant3", "freshman_soc_anthropology", "Dinkinesh (Lucy)", "Australopithecus afarensis fossil discovered in Hadar, Ethiopia. Chapter 3.", false, false, "Chapter 3"),
            Flashcard("fn_fc_soc_ant4", "freshman_soc_anthropology", "Patrilineal Descent", "Tracing lineage and inheritance through the paternal father's line. Chapter 4.", false, false, "Chapter 4"),

            // Economics – Social only
            Flashcard("fn_fc_soc_eco1", "freshman_soc_economics", "Macroeconomics", "Study of aggregate economy: GDP, inflation, and employment. Chapter 1.", false, false, "Chapter 1"),
            Flashcard("fn_fc_soc_eco2", "freshman_soc_economics", "Law of Demand", "Price and quantity demanded move in opposite direction. Chapter 2.", false, false, "Chapter 2"),
            Flashcard("fn_fc_soc_eco3", "freshman_soc_economics", "Marginal Cost", "Additional cost of producing one more unit of output. Chapter 3.", false, false, "Chapter 3"),
            Flashcard("fn_fc_soc_eco4", "freshman_soc_economics", "Fiscal Policy", "Government expenditure and taxation used to stabilize economy. Chapter 4.", false, false, "Chapter 4"),

            // Entrepreneurship – Both tracks
            Flashcard("fn_fc_nat_ent1", "freshman_nat_entrepreneurship", "Value Proposition", "Unique benefit delivered to solve a customer pain point. Chapter 1.", false, false, "Chapter 1"),
            Flashcard("fn_fc_nat_ent2", "freshman_nat_entrepreneurship", "Feasibility Study", "Evaluating operational, financial, and market viability of an idea. Chapter 2.", false, false, "Chapter 2"),
            Flashcard("fn_fc_nat_ent3", "freshman_nat_entrepreneurship", "Break-Even Point", "Sales volume where total revenue equals total operating cost. Chapter 3.", false, false, "Chapter 3"),
            Flashcard("fn_fc_nat_ent4", "freshman_nat_entrepreneurship", "Target Market", "Specific consumer segment targeted for product marketing. Chapter 4.", false, false, "Chapter 4"),
            Flashcard("fn_fc_soc_ent1", "freshman_soc_entrepreneurship", "Value Proposition", "Unique benefit delivered to solve a customer pain point. Chapter 1.", false, false, "Chapter 1"),
            Flashcard("fn_fc_soc_ent2", "freshman_soc_entrepreneurship", "Feasibility Study", "Evaluating operational, financial, and market viability of an idea. Chapter 2.", false, false, "Chapter 2"),
            Flashcard("fn_fc_soc_ent3", "freshman_soc_entrepreneurship", "Break-Even Point", "Sales volume where total revenue equals total operating cost. Chapter 3.", false, false, "Chapter 3"),
            Flashcard("fn_fc_soc_ent4", "freshman_soc_entrepreneurship", "Target Market", "Specific consumer segment targeted for product marketing. Chapter 4.", false, false, "Chapter 4"),

            // Moral & Civics – Both tracks
            Flashcard("fn_fc_nat_civ1", "freshman_nat_civics", "Rule of Law", "Laws apply equally and fairly to all citizens without exception. Chapter 1.", false, false, "Chapter 1"),
            Flashcard("fn_fc_nat_civ2", "freshman_nat_civics", "Federalism", "System dividing power between central federal and state governments. Chapter 2.", false, false, "Chapter 2"),
            Flashcard("fn_fc_nat_civ3", "freshman_nat_civics", "Civic Responsibility", "Duties of active citizens including voting and tax compliance. Chapter 3.", false, false, "Chapter 3"),
            Flashcard("fn_fc_nat_civ4", "freshman_nat_civics", "Peace Building", "Resolving root causes of conflict to maintain social cohesion. Chapter 4.", false, false, "Chapter 4"),
            Flashcard("fn_fc_soc_civ1", "freshman_soc_civics", "Rule of Law", "Laws apply equally and fairly to all citizens without exception. Chapter 1.", false, false, "Chapter 1"),
            Flashcard("fn_fc_soc_civ2", "freshman_soc_civics", "Federalism", "System dividing power between central federal and state governments. Chapter 2.", false, false, "Chapter 2"),
            Flashcard("fn_fc_soc_civ3", "freshman_soc_civics", "Civic Responsibility", "Duties of active citizens including voting and tax compliance. Chapter 3.", false, false, "Chapter 3"),
            Flashcard("fn_fc_soc_civ4", "freshman_soc_civics", "Peace Building", "Resolving root causes of conflict to maintain social cohesion. Chapter 4.", false, false, "Chapter 4"),

            // Global Trends – Social only
            Flashcard("fn_fc_soc_gt1", "freshman_soc_global_trends", "Globalization", "Interconnected flow of commerce, technology, and culture worldwide. Chapter 1.", false, false, "Chapter 1"),
            Flashcard("fn_fc_soc_gt2", "freshman_soc_global_trends", "Diplomacy", "Conducting official negotiations between sovereign nations. Chapter 2.", false, false, "Chapter 2"),
            Flashcard("fn_fc_soc_gt3", "freshman_soc_global_trends", "Tariffs", "Taxes imposed on imported goods to regulate international trade. Chapter 3.", false, false, "Chapter 3"),
            Flashcard("fn_fc_soc_gt4", "freshman_soc_global_trends", "United Nations", "Global intergovernmental organization maintaining peace and security. Chapter 4.", false, false, "Chapter 4"),

            // Physical Fitness – Both tracks
            Flashcard("fn_fc_nat_spsc1", "freshman_nat_physical_fitness", "Muscular Endurance", "Ability of muscle to perform repeated force contractions. Chapter 1.", false, false, "Chapter 1"),
            Flashcard("fn_fc_nat_spsc2", "freshman_nat_physical_fitness", "Agility", "Ability to rapidly change direction with control and balance. Chapter 2.", false, false, "Chapter 2"),
            Flashcard("fn_fc_nat_spsc3", "freshman_nat_physical_fitness", "Caloric Deficit", "Consuming fewer calories than burned, driving weight reduction. Chapter 3.", false, false, "Chapter 3"),
            Flashcard("fn_fc_nat_spsc4", "freshman_nat_physical_fitness", "FITT Principle", "Frequency, Intensity, Time, and Type of exercise planning. Chapter 4.", false, false, "Chapter 4"),
            Flashcard("fn_fc_soc_spsc1", "freshman_soc_physical_fitness", "Muscular Endurance", "Ability of muscle to perform repeated force contractions. Chapter 1.", false, false, "Chapter 1"),
            Flashcard("fn_fc_soc_spsc2", "freshman_soc_physical_fitness", "Agility", "Ability to rapidly change direction with control and balance. Chapter 2.", false, false, "Chapter 2"),
            Flashcard("fn_fc_soc_spsc3", "freshman_soc_physical_fitness", "Caloric Deficit", "Consuming fewer calories than burned, driving weight reduction. Chapter 3.", false, false, "Chapter 3"),
            Flashcard("fn_fc_soc_spsc4", "freshman_soc_physical_fitness", "FITT Principle", "Frequency, Intensity, Time, and Type of exercise planning. Chapter 4.", false, false, "Chapter 4"),

            // History – Both tracks
            Flashcard("fn_fc_nat_hist1", "freshman_nat_history", "Battle of Adwa", "1896 victory securing Ethiopian national independence against Italy. Chapter 1.", false, false, "Chapter 1"),
            Flashcard("fn_fc_nat_hist2", "freshman_nat_history", "Aksumite Empire", "Ancient maritime trading empire in northern Ethiopia and Horn. Chapter 2.", false, false, "Chapter 2"),
            Flashcard("fn_fc_nat_hist3", "freshman_nat_history", "Zagwe Dynasty", "Medieval Ethiopian dynasty known for Lalibela rock-hewn churches. Chapter 3.", false, false, "Chapter 3"),
            Flashcard("fn_fc_nat_hist4", "freshman_nat_history", "OAU Founding", "Organization of African Unity established in Addis Ababa in 1963. Chapter 4.", false, false, "Chapter 4"),
            Flashcard("fn_fc_soc_hist1", "freshman_soc_history", "Battle of Adwa", "1896 victory securing Ethiopian national independence against Italy. Chapter 1.", false, false, "Chapter 1"),
            Flashcard("fn_fc_soc_hist2", "freshman_soc_history", "Aksumite Empire", "Ancient maritime trading empire in northern Ethiopia and Horn. Chapter 2.", false, false, "Chapter 2"),
            Flashcard("fn_fc_soc_hist3", "freshman_soc_history", "Zagwe Dynasty", "Medieval Ethiopian dynasty known for Lalibela rock-hewn churches. Chapter 3.", false, false, "Chapter 3"),
            Flashcard("fn_fc_soc_hist4", "freshman_soc_history", "OAU Founding", "Organization of African Unity established in Addis Ababa in 1963. Chapter 4.", false, false, "Chapter 4"),

            // Critical Thinking – Both tracks
            Flashcard("fn_fc_nat_lct1", "freshman_nat_critical_thinking", "Deductive Logic", "Argument where true premises guarantee a true conclusion. Chapter 1.", false, false, "Chapter 1"),
            Flashcard("fn_fc_nat_lct2", "freshman_nat_critical_thinking", "Inductive Logic", "Argument offering probable support rather than absolute certainty. Chapter 2.", false, false, "Chapter 2"),
            Flashcard("fn_fc_nat_lct3", "freshman_nat_critical_thinking", "Ad Hominem", "Attacking speaker's personal character instead of their argument. Chapter 3.", false, false, "Chapter 3"),
            Flashcard("fn_fc_nat_lct4", "freshman_nat_critical_thinking", "Venn Diagram", "Overlapping circle diagrams testing validity of categorical syllogisms. Chapter 4.", false, false, "Chapter 4"),
            Flashcard("fn_fc_soc_lct1", "freshman_soc_critical_thinking", "Deductive Logic", "Argument where true premises guarantee a true conclusion. Chapter 1.", false, false, "Chapter 1"),
            Flashcard("fn_fc_soc_lct2", "freshman_soc_critical_thinking", "Inductive Logic", "Argument offering probable support rather than absolute certainty. Chapter 2.", false, false, "Chapter 2"),
            Flashcard("fn_fc_soc_lct3", "freshman_soc_critical_thinking", "Ad Hominem", "Attacking speaker's personal character instead of their argument. Chapter 3.", false, false, "Chapter 3"),
            Flashcard("fn_fc_soc_lct4", "freshman_soc_critical_thinking", "Venn Diagram", "Overlapping circle diagrams testing validity of categorical syllogisms. Chapter 4.", false, false, "Chapter 4"),

            // Geography – Both tracks
            Flashcard("fn_fc_nat_geo1", "freshman_nat_geography", "Weyna Dega", "Warm temperate climate zone optimal for Ethiopian agriculture. Chapter 1.", false, false, "Chapter 1"),
            Flashcard("fn_fc_nat_geo2", "freshman_nat_geography", "Abay Basin", "Blue Nile river basin flowing westward from Lake Tana towards Sudan. Chapter 2.", false, false, "Chapter 2"),
            Flashcard("fn_fc_nat_geo3", "freshman_nat_geography", "Terracing", "Farming steps constructed on mountain slopes to prevent soil erosion. Chapter 3.", false, false, "Chapter 3"),
            Flashcard("fn_fc_nat_geo4", "freshman_nat_geography", "Urbanization", "Process of population shift from rural areas to urban centers. Chapter 4.", false, false, "Chapter 4"),
            Flashcard("fn_fc_soc_geo1", "freshman_soc_geography", "Weyna Dega", "Warm temperate climate zone optimal for Ethiopian agriculture. Chapter 1.", false, false, "Chapter 1"),
            Flashcard("fn_fc_soc_geo2", "freshman_soc_geography", "Abay Basin", "Blue Nile river basin flowing westward from Lake Tana towards Sudan. Chapter 2.", false, false, "Chapter 2"),
            Flashcard("fn_fc_soc_geo3", "freshman_soc_geography", "Terracing", "Farming steps constructed on mountain slopes to prevent soil erosion. Chapter 3.", false, false, "Chapter 3"),
            Flashcard("fn_fc_soc_geo4", "freshman_soc_geography", "Urbanization", "Process of population shift from rural areas to urban centers. Chapter 4.", false, false, "Chapter 4"),

            // Inclusiveness – Social only
            Flashcard("fn_fc_soc_incl1", "freshman_soc_inclusiveness", "Accessibility", "Facilities and designs ensuring equal access for persons with disabilities. Chapter 1.", false, false, "Chapter 1"),
            Flashcard("fn_fc_soc_incl2", "freshman_soc_inclusiveness", "Sensory Impairment", "Visual or hearing functional limitations requiring adaptive tools. Chapter 2.", false, false, "Chapter 2"),
            Flashcard("fn_fc_soc_incl3", "freshman_soc_inclusiveness", "Braille System", "Tactile reading system using raised dots for visually impaired learners. Chapter 3.", false, false, "Chapter 3"),
            Flashcard("fn_fc_soc_incl4", "freshman_soc_inclusiveness", "Reasonable Accommodation", "Necessary modifications ensuring equal rights in schools and workplaces. Chapter 4.", false, false, "Chapter 4"),

            // Psychology – Both tracks
            Flashcard("fn_fc_nat_psych1", "freshman_nat_psychology", "Classical Conditioning", "Associating biological response with neutral stimulus (Pavlov). Chapter 1.", false, false, "Chapter 1"),
            Flashcard("fn_fc_nat_psych2", "freshman_nat_psychology", "Operant Conditioning", "Learning behavior through rewards and punishments (Skinner). Chapter 2.", false, false, "Chapter 2"),
            Flashcard("fn_fc_nat_psych3", "freshman_nat_psychology", "Short-Term Memory", "Temporary storage holding around 7 items for 20-30 seconds. Chapter 3.", false, false, "Chapter 3"),
            Flashcard("fn_fc_nat_psych4", "freshman_nat_psychology", "Coping Mechanism", "Strategies used to manage stress and emotional challenges. Chapter 4.", false, false, "Chapter 4"),
            Flashcard("fn_fc_soc_psych1", "freshman_soc_psychology", "Classical Conditioning", "Associating biological response with neutral stimulus (Pavlov). Chapter 1.", false, false, "Chapter 1"),
            Flashcard("fn_fc_soc_psych2", "freshman_soc_psychology", "Operant Conditioning", "Learning behavior through rewards and punishments (Skinner). Chapter 2.", false, false, "Chapter 2"),
            Flashcard("fn_fc_soc_psych3", "freshman_soc_psychology", "Short-Term Memory", "Temporary storage holding around 7 items for 20-30 seconds. Chapter 3.", false, false, "Chapter 3"),
            Flashcard("fn_fc_soc_psych4", "freshman_soc_psychology", "Coping Mechanism", "Strategies used to manage stress and emotional challenges. Chapter 4.", false, false, "Chapter 4"),

            // ===== NATURAL SCIENCE – Semester II Flashcards =====
            // Applied Mathematics I – Natural only
            Flashcard("fn_fc_nat_amath1", "freshman_nat_applied_maths", "Vector in ℝ²", "A vector described as an ordered pair (u₁, u₂) where u₁, u₂ ∈ ℝ. Chapter 1.", false, false, "Chapter 1"),
            Flashcard("fn_fc_nat_amath2", "freshman_nat_applied_maths", "Matrix Determinant", "Scalar value calculated from a square matrix representing scale factor. Chapter 2.", false, false, "Chapter 2"),
            Flashcard("fn_fc_nat_amath3", "freshman_nat_applied_maths", "Gaussian Elimination", "Row reduction method for solving systems of linear equations. Chapter 3.", false, false, "Chapter 3"),
            Flashcard("fn_fc_nat_amath4", "freshman_nat_applied_maths", "Limit", "Value that a function approaches as input approaches a given point. Chapter 4.", false, false, "Chapter 4"),
            Flashcard("fn_fc_nat_amath5", "freshman_nat_applied_maths", "Derivative", "Rate of change measure used in optimization and curve analysis. Chapter 5.", false, false, "Chapter 5"),

            // Communicative English II – Both tracks
            Flashcard("fn_fc_nat_eng2_1", "freshman_nat_english_2", "APA Citation", "American Psychological Association citation style for academic papers. Chapter 1.", false, false, "Chapter 1"),
            Flashcard("fn_fc_nat_eng2_2", "freshman_nat_english_2", "Thesis Statement", "Central claim or position statement of an academic essay. Chapter 2.", false, false, "Chapter 2"),
            Flashcard("fn_fc_nat_eng2_3", "freshman_nat_english_2", "Literature Review", "Critical summary and synthesis of published academic research. Chapter 3.", false, false, "Chapter 3"),
            Flashcard("fn_fc_nat_eng2_4", "freshman_nat_english_2", "Plagiarism", "Using someone else's work or ideas without proper citation. Chapter 4.", false, false, "Chapter 4"),
            Flashcard("fn_fc_soc_eng2_1", "freshman_soc_english_2", "APA Citation", "American Psychological Association citation style for academic papers. Chapter 1.", false, false, "Chapter 1"),
            Flashcard("fn_fc_soc_eng2_2", "freshman_soc_english_2", "Thesis Statement", "Central claim or position statement of an academic essay. Chapter 2.", false, false, "Chapter 2"),
            Flashcard("fn_fc_soc_eng2_3", "freshman_soc_english_2", "Literature Review", "Critical summary and synthesis of published academic research. Chapter 3.", false, false, "Chapter 3"),
            Flashcard("fn_fc_soc_eng2_4", "freshman_soc_english_2", "Plagiarism", "Using someone else's work or ideas without proper citation. Chapter 4.", false, false, "Chapter 4"),

            // Computer Programming – Natural only
            Flashcard("fn_fc_nat_prog1", "freshman_nat_computer_programming", "Pseudocode", "Step-by-step informal algorithm description. Chapter 1.", false, false, "Chapter 1"),
            Flashcard("fn_fc_nat_prog2", "freshman_nat_computer_programming", "Variable", "Named storage location in memory holding a value. Chapter 2.", false, false, "Chapter 2"),
            Flashcard("fn_fc_nat_prog3", "freshman_nat_computer_programming", "Loop", "Repeated execution of a code block based on a condition. Chapter 3.", false, false, "Chapter 3"),
            Flashcard("fn_fc_nat_prog4", "freshman_nat_computer_programming", "Function", "Reusable block of code that performs a specific task. Chapter 4.", false, false, "Chapter 4"),

            // Social Science Math – Social only
            Flashcard("fn_fc_soc_smath1", "freshman_soc_maths", "Truth Table", "Logical table displaying truth values for propositional statements. Chapter 1.", false, false, "Chapter 1"),
            Flashcard("fn_fc_soc_smath2", "freshman_soc_maths", "Set Union", "Operation collecting all unique elements in either or both sets. Chapter 2.", false, false, "Chapter 2"),
            Flashcard("fn_fc_soc_smath3", "freshman_soc_maths", "Linear Programming", "Optimization method maximizing profit subject to linear constraints. Chapter 3.", false, false, "Chapter 3"),
            Flashcard("fn_fc_soc_smath4", "freshman_soc_maths", "Derivative", "Rate of change measure used in marginal profit and cost analysis. Chapter 4.", false, false, "Chapter 4"),

            // General Biology – Natural only
            Flashcard("fn_fc_nat_bio1", "freshman_nat_biology", "Organelle", "Specialized subunit within a cell with a specific function. Chapter 1.", false, false, "Chapter 1"),
            Flashcard("fn_fc_nat_bio2", "freshman_nat_biology", "Enzyme", "Biological catalyst that speeds up chemical reactions. Chapter 2.", false, false, "Chapter 2"),
            Flashcard("fn_fc_nat_bio3", "freshman_nat_biology", "Mitosis", "Cell division producing two genetically identical daughter cells. Chapter 3.", false, false, "Chapter 3"),
            Flashcard("fn_fc_nat_bio4", "freshman_nat_biology", "Allele", "Variant form of a gene determining inherited traits. Chapter 4.", false, false, "Chapter 4"),

            // General Chemistry – Natural only
            Flashcard("fn_fc_nat_chem1", "freshman_nat_chemistry", "Electron Configuration", "Distribution of electrons in atomic orbitals. Chapter 1.", false, false, "Chapter 1"),
            Flashcard("fn_fc_nat_chem2", "freshman_nat_chemistry", "Covalent Bond", "Chemical bond formed by sharing electron pairs. Chapter 2.", false, false, "Chapter 2"),
            Flashcard("fn_fc_nat_chem3", "freshman_nat_chemistry", "Mole Concept", "Unit measuring amount of substance (6.022 x 10^23 particles). Chapter 3.", false, false, "Chapter 3"),
            Flashcard("fn_fc_nat_chem4", "freshman_nat_chemistry", "Intermolecular Force", "Forces of attraction between molecules. Chapter 4.", false, false, "Chapter 4"),

            // AAU UAT Prep Flashcards
            Flashcard("uat_fc1", "uat_verbal", "Analogy & Word Pairs", "Cognitive comparison identifying patterns between pairs of terms.", false, false),
            Flashcard("uat_fc2", "uat_quantitative", "Sequence & Series", "Mathematical progressions following sequential logic.", false, false),
            Flashcard("uat_fc3", "uat_quantitative", "Logic Deductions", "Applying constraint grids sequentially to parse valid orders.", false, false),
            Flashcard("uat_fc4", "uat_verbal", "Synonym: Pernicious", "Destructive, harmful, causing insidious damage over time.", false, false),

            // AASTU & ASTU Joint Science & Technology Flashcards
            Flashcard("uat_tech_fc1", "uat_tech_maths", "Trigonometric Limit", "lim(x->0) [sin(kx)/x] = k. Foundational standard calculus limit.", false, false),
            Flashcard("uat_tech_fc2", "uat_tech_maths", "Dot Product Formula", "A · B = |A||B|cos(θ). Yields zero for mutually orthogonal vectors.", false, false),
            Flashcard("uat_tech_fc3", "uat_tech_physics", "Work-Energy Theorem", "Net work done on an object equals change in kinetic energy: W_net = ΔK.", false, false),
            Flashcard("uat_tech_fc4", "uat_tech_physics", "Ohm's Law", "V = IR. Voltage across conductor is directly proportional to current through it.", false, false),
            Flashcard("uat_tech_fc5", "uat_tech_verbal", "Deductive Reasoning", "Top-down logical process moving from general premises to specific true conclusions.", false, false)
        )
    }

    private fun getEueeQuestions(): List<ExamQuestion> {
        return listOf(
            ExamQuestion("e_q1", "euee_nat_maths", "Find the sum of the infinite geometric series: 2 + 1 + 1/2 + 1/4 + ...", "3", "4", "5", "Infinite", "B", "The first term A1 = 2, and the ratio r = 1/2. The sum is S = A1 / (1 - r) = 2 / (1 - 0.5) = 4."),
            ExamQuestion("e_q2", "euee_nat_english", "Choose the word that has the same prefix meaning of 'Multicultural':", "Subzero", "Unilateral", "Polytechnic", "Bilingual", "C", "The prefix 'Multi-' and 'Poly-' both represent multiple or many entities."),
            ExamQuestion("e_q3", "euee_nat_aptitude", "Find the next item in the alphabet sequence: Z, W, T, Q, ?", "O", "N", "P", "M", "B", "The pattern subtracts three steps backwards in the English alphabet: Z(26) -> W(23) -> T(20) -> Q(17) -> N(14)."),
            ExamQuestion("e_q4", "euee_nat_physics", "Torque is mathematically defined as the vector cross-product of force and which of the following variables?", "Mass", "Momentum", "Position vector (radius)", "Acceleration", "C", "Torque is T = r x F, representing the position vector (lever arm) multiplied vectorially by applied force."),
            
            ExamQuestion("e_q5", "euee_soc_history", "Which Aksumite monarch declared Christianity as the official state policy in 330 AD?", "King Ezana", "King Kaleb", "King Armah", "King Lalibela", "A", "King Ezana adopted Christianity in 330 AD, minting coinage displaying Christian cross symbols instead of crescent discs."),
            ExamQuestion("e_q6", "euee_soc_geography", "Which river system serves as the largest water basin in Ethiopia flowing westwards towards Sudan?", "Awash Basin", "Abay (Blue Nile)", "Omo Gibe", "Baro Basin", "B", "The Abay (Blue Nile) Basin drains an extensive portion of the central highlands and flows westward to Sudan."),
            ExamQuestion("e_q7", "euee_soc_economics", "What economic phenomenon occurs when the quantity supplied of a product exceeds its current demand in the market?", "Scarcity", "Market Equilibrium", "Market Surplus", "Inflation", "C", "A market surplus is established when supply is larger than current consumer demand, putting downward pressure on prices.")
        )
    }

    private fun getEueeFlashcards(): List<Flashcard> {
        return listOf(
            // BIOLOGY FLASHCARDS (Grades 9-12)
            Flashcard("e_fc_bio_g9", "euee_nat_biology", "Mitochondria Function", "The powerhouse of the cell; produces ATP through aerobic cellular respiration.", false, false, "Grade 9"),
            Flashcard("e_fc_bio_g10", "euee_nat_biology", "Hemoglobin", "Iron-containing protein in red blood cells that transports oxygen from lungs to tissues.", false, false, "Grade 10"),
            Flashcard("e_fc_bio_g11", "euee_nat_biology", "Activation Energy", "The minimum initial energy required to start a chemical or biological reaction.", false, false, "Grade 11"),
            Flashcard("e_fc_bio_g12", "euee_nat_biology", "Transcription vs Translation", "Transcription makes mRNA from DNA template in nucleus; Translation builds protein from mRNA on ribosome in cytoplasm.", false, false, "Grade 12"),

            // CHEMISTRY FLASHCARDS (Grades 9-12)
            Flashcard("e_fc_chem_g9", "euee_nat_chemistry", "Electronegativity Trend", "Increases across a period (left to right) and decreases down a group in the Periodic Table.", false, false, "Grade 9"),
            Flashcard("e_fc_chem_g10", "euee_nat_chemistry", "Avogadro's Constant", "6.022 x 10²³ particles per mole of substance.", false, false, "Grade 10"),
            Flashcard("e_fc_chem_g11", "euee_nat_chemistry", "Le Chatelier's Principle", "System at equilibrium shifts to counteract any applied external stress (temperature, pressure, concentration).", false, false, "Grade 11"),
            Flashcard("e_fc_chem_g12", "euee_nat_chemistry", "Functional Group: Ester", "Contains -COO- linkage; responsible for pleasant fruity smells and flavorings.", false, false, "Grade 12"),

            // PHYSICS FLASHCARDS (Grades 9-12)
            Flashcard("e_fc_phy_g9", "euee_nat_physics", "Vector Quantity", "Physical quantity that possesses both magnitude and direction (e.g., Velocity, Acceleration, Force).", false, false, "Grade 9"),
            Flashcard("e_fc_phy_g10", "euee_nat_physics", "Work-Energy Theorem", "The net work done on an object equals the change in its kinetic energy (W_net = ΔKE).", false, false, "Grade 10"),
            Flashcard("e_fc_phy_g11", "euee_nat_physics", "Torque Formula", "Rotational force equivalent T = r x F = I * α.", false, false, "Grade 11"),
            Flashcard("e_fc_phy_g12", "euee_nat_physics", "Photoelectric Threshold", "Minimum light frequency required to eject photoelectrons from a metal surface.", false, false, "Grade 12"),

            // MATHEMATICS FLASHCARDS (Grades 9-12)
            Flashcard("e_fc_math_g9", "euee_nat_maths", "Set Union (A U B)", "Combines all unique elements present in Set A, Set B, or both.", false, false, "Grade 9"),
            Flashcard("e_fc_math_g10", "euee_nat_maths", "Quadratic Discriminant", "b² - 4ac. If > 0, 2 real roots; if = 0, 1 real root; if < 0, 2 complex roots.", false, false, "Grade 10"),
            Flashcard("e_fc_math_g11", "euee_nat_maths", "Infinite Geometric Sum", "S = A1 / (1 - r), valid only when ratio |r| < 1.", false, false, "Grade 11"),
            Flashcard("e_fc_math_g12", "euee_nat_maths", "Power Rule Derivative", "d/dx(xⁿ) = n * xⁿ⁻¹.", false, false, "Grade 12"),

            // SOCIAL MATHS DUPLICATES
            Flashcard("e_fc_soc_math_g9", "euee_soc_maths", "Set Union (A U B)", "Combines all unique elements in set A or set B.", false, false, "Grade 9"),
            Flashcard("e_fc_soc_math_g10", "euee_soc_maths", "Slope Formula", "m = (y₂ - y₁) / (x₂ - x₁).", false, false, "Grade 10"),
            Flashcard("e_fc_soc_math_g11", "euee_soc_maths", "Standard Deviation", "Measure of how spread out numbers are from their arithmetic mean.", false, false, "Grade 11"),
            Flashcard("e_fc_soc_math_g12", "euee_soc_maths", "Compound Interest Formula", "A = P(1 + r/n)^(nt).", false, false, "Grade 12"),

            // ENGLISH FLASHCARDS (Grades 9-12)
            Flashcard("e_fc_eng_g9", "euee_nat_english", "Subject-Verb Agreement", "Singular subjects require singular verbs; plural subjects require plural verbs.", false, false, "Grade 9"),
            Flashcard("e_fc_eng_g10", "euee_nat_english", "Passive Voice Rule", "Object + auxiliary verb (be) + past participle + (by + subject).", false, false, "Grade 10"),
            Flashcard("e_fc_eng_g11", "euee_nat_english", "Third Conditional", "If + past perfect, would + have + past participle (unreal past event).", false, false, "Grade 11"),
            Flashcard("e_fc_eng_g12", "euee_nat_english", "Discourse Marker: 'Nevertheless'", "Used to introduce a contrasting statement that is surprising after what was previously stated.", false, false, "Grade 12"),

            // SOCIAL ENGLISH DUPLICATES
            Flashcard("e_fc_soc_eng_g9", "euee_soc_english", "Parts of Speech", "Nouns, Verbs, Adjectives, Adverbs, Pronouns, Prepositions, Conjunctions, Interjections.", false, false, "Grade 9"),
            Flashcard("e_fc_soc_eng_g10", "euee_soc_english", "Active to Passive", "Focuses on the action's target rather than the action's doer.", false, false, "Grade 10"),
            Flashcard("e_fc_soc_eng_g11", "euee_soc_english", "Phrasal Verb: 'Carry out'", "To perform, execute, or complete a plan or experiment.", false, false, "Grade 11"),
            Flashcard("e_fc_soc_eng_g12", "euee_soc_english", "Inference in Reading", "Logical conclusion drawn from evidence and reasoning rather than explicit statement.", false, false, "Grade 12"),

            // HISTORY FLASHCARDS (Grades 9-12)
            Flashcard("e_fc_hist_g9", "euee_soc_history", "Fossil Lucy (Dinkinesh)", "Australopithecus afarensis fossil discovered in Hadar, Afar in 1974; dated ~3.2M years ago.", false, false, "Grade 9"),
            Flashcard("e_fc_hist_g10", "euee_soc_history", "King Ezana", "Aksumite monarch who declared Christianity state religion in 330 AD and minted Christian coins.", false, false, "Grade 10"),
            Flashcard("e_fc_hist_g11", "euee_soc_history", "Emperor Tewodros II", "19th-century Ethiopian emperor who initiated modern unification and centralization reforms at Mabdala.", false, false, "Grade 11"),
            Flashcard("e_fc_hist_g12", "euee_soc_history", "Battle of Adwa (1896)", "Decisive victory on March 1, 1896, where Ethiopian forces defeated Italian invaders to safeguard sovereignty.", false, false, "Grade 12"),

            // GEOGRAPHY FLASHCARDS (Grades 9-12)
            Flashcard("e_fc_geo_g9", "euee_soc_geography", "Contour Interval", "The difference in elevation between successive contour lines on a topographic map.", false, false, "Grade 9"),
            Flashcard("e_fc_geo_g10", "euee_soc_geography", "Great Rift Valley", "Major geological trench dividing Ethiopian highlands into North-Western and South-Eastern blocks.", false, false, "Grade 10"),
            Flashcard("e_fc_geo_g11", "euee_soc_geography", "Weyna Dega Zone", "Warm temperate climate zone (1,500 - 2,300m elevation) optimal for agriculture and human settlement.", false, false, "Grade 11"),
            Flashcard("e_fc_geo_g12", "euee_soc_geography", "Subsistence Agriculture", "Farming where crops and livestock are raised primarily for local family consumption rather than commercial export.", false, false, "Grade 12"),

            // ECONOMICS FLASHCARDS (Grades 9-12)
            Flashcard("e_fc_econ_g9", "euee_soc_economics", "Opportunity Cost", "The value of the next best alternative forgone when making a decision.", false, false, "Grade 9"),
            Flashcard("e_fc_econ_g10", "euee_soc_economics", "Law of Demand", "Ceteris paribus, as price increases, quantity demanded decreases.", false, false, "Grade 10"),
            Flashcard("e_fc_econ_g11", "euee_soc_economics", "Price Elasticity of Demand", "Measure of responsiveness of quantity demanded to a change in price.", false, false, "Grade 11"),
            Flashcard("e_fc_econ_g12", "euee_soc_economics", "Gross Domestic Product (GDP)", "Total monetary value of all finished goods and services produced within a country's borders in a specific time period.", false, false, "Grade 12"),

            // SAT Aptitude Flashcards (General)
            Flashcard("e_fc_sat_1", "euee_nat_aptitude", "Letter Series Pattern", "Recognize shift differences (e.g., skipping 2 or 3 letters backwards/forwards).", false, false, "General"),
            Flashcard("e_fc_sat_2", "euee_soc_aptitude", "Analogy Principle", "Identify exact structural relationship between given word pairs before matching options.", false, false, "General")
        )
    }

    private fun getDepartmentQuestions(): List<ExamQuestion> {
        return listOf(
            ExamQuestion("dept_q1", "dept_data_structures", "What is the average time complexity of searching for an element in a balanced Binary Search Tree (BST)?", "O(1)", "O(log n)", "O(n)", "O(n log n)", "B", "In a balanced BST, each comparison halves the search space, resulting in logarithmic search time."),
            ExamQuestion("dept_q2", "dept_software_engineering", "Which software lifecycle model emphasizes incremental, iterative development utilizing sprint planning sessions?", "Waterfall Model", "Agile-Scrum Framework", "V-Model", "Spiral Model", "B", "The Agile-Scrum framework centers development within fixed-duration sprints with continuous incremental feedback cycles."),
            ExamQuestion("dept_q3", "dept_dbms", "Which normal form requires first normal form (1NF) and that all non-prime attributes are fully functionally dependent on the primary key?", "Second Normal Form (2NF)", "Third Normal Form (3NF)", "Boyce-Codd Normal Form (BCNF)", "Fourth Normal Form (4NF)", "A", "2NF addresses partial dependencies, requiring that non-key attributes depend on the entire primary key, not a subset thereof."),
            ExamQuestion("dept_q4", "dept_anatomy", "Which valve prevents the backflow of oxygenated blood from the left ventricle into the left atrium during systole?", "Tricuspid Valve", "Pulmonary Valve", "Mitral (Bicuspid) Valve", "Aortic Valve", "C", "The mitral or bicuspid valve separates the left chambers and closes during ventricular systole to prevent atrial regurgitation."),
            ExamQuestion("dept_q5", "dept_accounting", "According to the fundamental accounting equation, Assets are always equal to what sum?", "Liabilities + Owner's Equity", "Revenues - Expenses", "Cash + Retained Earnings", "Capital - Drawings", "A", "Assets = Liabilities + Equity is the foundational balance sheet formula underlying double-entry bookkeeping systems.")
        )
    }


    private fun getDepartmentFlashcards(): List<Flashcard> {
        return listOf(
            Flashcard("dept_fc1", "dept_data_structures", "Big O Notation", "A mathematical notation describing the limiting behavior of a function when the argument tends towards infinity.", false, false),
            Flashcard("dept_fc2", "dept_software_engineering", "Agile Product Backlog", "A prioritized inventory of functional user requirements, user stories, and enhancements managed by the Product Owner.", false, false),
            Flashcard("dept_fc3", "dept_dbms", "ACID Traits", "Atomicity, Consistency, Isolation, and Durability - properties that guarantee database transactions are processed reliably.", false, false)
        )
    }


    override suspend fun grantEntitlement(productId: String, reference: String) {
        withContext(Dispatchers.IO) {
            val expanded = ProductCatalog.expandEntitlements(productId)
            val now = System.currentTimeMillis()
            val entitlements = expanded.map { id ->
                Entitlement(productId = id, grantedAtMillis = now, purchaseReference = reference)
            }
            dao.upsertEntitlements(entitlements)
            Log.d(TAG, "grantEntitlement: granted $productId (expanded to $expanded) with ref=$reference")
        }
    }

    override fun getEntitlements(): Flow<List<Entitlement>> = dao.getAllEntitlements()

    override suspend fun savePurchaseRequest(request: PurchaseRequest) {
        withContext(Dispatchers.IO) {
            dao.upsertPurchaseRequest(request)
            Log.d(TAG, "savePurchaseRequest: reference=${request.reference}, product=${request.productId}")
        }
    }
}
