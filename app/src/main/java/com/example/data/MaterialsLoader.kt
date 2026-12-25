package com.example.data

import android.content.Context

/**
 * Reads bundled course materials markdown from assets/materials/ and turns the
 * notes part into SubjectNote units for the existing notes TOC and reader.
 * Flashcards and MCQs in the same files are stripped here; they are seeded
 * separately as cards and questions. Sources are kept as a final note.
 */
object MaterialsLoader {

    private val notesCache = mutableMapOf<String, List<SubjectNote>>()

    // subjectId -> asset path for EUEE, Freshman, UAT and Exit Exam courses (64).
    private val subjectAssets = mapOf(
        "euee_nat_maths" to "materials/euee/EUEE_Natural_Mathematics_Materials.md",
        "euee_nat_english" to "materials/euee/EUEE_Natural_English_Materials.md",
        "euee_nat_aptitude" to "materials/euee/EUEE_Natural_Aptitude_Materials.md",
        "euee_nat_physics" to "materials/euee/EUEE_Natural_Physics_Materials.md",
        "biology" to "materials/euee/EUEE_Natural_Biology_Materials.md",
        "chemistry" to "materials/euee/EUEE_Natural_Chemistry_Materials.md",
        "euee_soc_history" to "materials/euee/EUEE_Social_History_Materials.md",
        "euee_soc_geography" to "materials/euee/EUEE_Social_Geography_Materials.md",
        "euee_soc_maths" to "materials/euee/EUEE_Social_Mathematics_Materials.md",
        "euee_soc_english" to "materials/euee/EUEE_Social_English_Materials.md",
        "euee_soc_economics" to "materials/euee/EUEE_Social_Economics_Materials.md",
        "euee_soc_aptitude" to "materials/euee/EUEE_Social_Aptitude_Materials.md",
        "freshman_nat_english_1" to "materials/freshman_natural/FreshmanNatural_CommunicativeEnglishI_FLEn1111_Materials.md",
        "freshman_nat_english_2" to "materials/freshman_natural/FreshmanNatural_CommunicativeEnglishII_FLEn1122_Materials.md",
        "freshman_nat_psychology" to "materials/freshman_natural/FreshmanNatural_GeneralPsychology_Psyc1011_Materials.md",
        "freshman_nat_geography" to "materials/freshman_natural/FreshmanNatural_GeographyEthiopiaHorn_GeES1011_Materials.md",
        "freshman_nat_critical_thinking" to "materials/freshman_natural/FreshmanNatural_CriticalThinking_LoCT1011_Materials.md",
        "freshman_nat_physical_fitness" to "materials/freshman_natural/FreshmanNatural_PhysicalFitness_SpSc1011_Materials.md",
        "freshman_nat_maths" to "materials/freshman_natural/FreshmanNatural_MathematicsNaturalSciences_Math1011_Materials.md",
        "freshman_nat_physics" to "materials/freshman_natural/FreshmanNatural_GeneralPhysics_PHYS1011_Materials.md",
        "freshman_nat_history" to "materials/freshman_natural/FreshmanNatural_HistoryEthiopiaHorn_HIST1012_Materials.md",
        "freshman_nat_applied_maths" to "materials/freshman_natural/FreshmanNatural_AppliedMathematicsI_Math1041_Materials.md",
        "freshman_nat_computer_programming" to "materials/freshman_natural/FreshmanNatural_ComputerProgramming_SECT1082_Materials.md",
        "freshman_nat_entrepreneurship" to "materials/freshman_natural/FreshmanNatural_Entrepreneurship_MGMT1012_Materials.md",
        "freshman_nat_emerging_tech" to "materials/freshman_natural/FreshmanNatural_EmergingTechnologies_EmTe1012_Materials.md",
        "freshman_nat_anthropology" to "materials/freshman_natural/FreshmanNatural_SocialAnthropology_Anth1012_Materials.md",
        "freshman_nat_civics" to "materials/freshman_natural/FreshmanNatural_MoralCivicsEducation_MCiE1012_Materials.md",
        "freshman_nat_biology" to "materials/freshman_natural/FreshmanNatural_GeneralBiology_Materials.md",
        "freshman_nat_chemistry" to "materials/freshman_natural/FreshmanNatural_GeneralChemistry_Materials.md",
        "freshman_soc_civics" to "materials/freshman_social/FreshmanSocial_Civics_Materials.md",
        "freshman_soc_anthropology" to "materials/freshman_social/FreshmanSocial_Anthropology_Materials.md",
        "freshman_soc_english_1" to "materials/freshman_social/FreshmanSocial_English1_Materials.md",
        "freshman_soc_english_2" to "materials/freshman_social/FreshmanSocial_English2_Materials.md",
        "freshman_soc_global_trends" to "materials/freshman_social/FreshmanSocial_GlobalTrends_Materials.md",
        "freshman_soc_economics" to "materials/freshman_social/FreshmanSocial_Economics_Materials.md",
        "freshman_soc_emerging_tech" to "materials/freshman_social/FreshmanSocial_EmergingTech_Materials.md",
        "freshman_soc_entrepreneurship" to "materials/freshman_social/FreshmanSocial_Entrepreneurship_Materials.md",
        "freshman_soc_geography" to "materials/freshman_social/FreshmanSocial_Geography_Materials.md",
        "freshman_soc_history" to "materials/freshman_social/FreshmanSocial_History_Materials.md",
        "freshman_soc_inclusiveness" to "materials/freshman_social/FreshmanSocial_Inclusiveness_Materials.md",
        "freshman_soc_physical_fitness" to "materials/freshman_social/FreshmanSocial_PhysicalFitness_Materials.md",
        "freshman_soc_psychology" to "materials/freshman_social/FreshmanSocial_Psychology_Materials.md",
        "freshman_soc_maths" to "materials/freshman_social/FreshmanSocial_Maths_Materials.md",
        "freshman_soc_critical_thinking" to "materials/freshman_social/FreshmanSocial_CriticalThinking_Materials.md",
        "uat_verbal" to "materials/uat/AAU_UAT_Verbal_Reasoning_Materials.md",
        "uat_quantitative" to "materials/uat/AAU_UAT_Quantitative_Reasoning_Materials.md",
        "uat_tech_maths" to "materials/uat/AASTU_UAT_STEM_Mathematics_Materials.md",
        "uat_tech_physics" to "materials/uat/AASTU_UAT_Engineering_Physics_Materials.md",
        "uat_tech_verbal" to "materials/uat/AASTU_UAT_Technical_English_Aptitude_Materials.md",
        "exit_accounting" to "materials/exit_exams/Exit_AccountingFinance_Materials.md",
        "exit_economics" to "materials/exit_exams/Exit_Economics_Materials.md",
        "exit_management" to "materials/exit_exams/Exit_Management_Materials.md",
        "exit_lscm" to "materials/exit_exams/Exit_LSCM_Materials.md",
        "exit_bais" to "materials/exit_exams/Exit_BAIS_Materials.md",
        "exit_psir" to "materials/exit_exams/Exit_PSIR_Materials.md",
        "exit_marketing" to "materials/exit_exams/Exit_MarketingManagement_Materials.md",
        "exit_padm" to "materials/exit_exams/Exit_PADM_Materials.md",
        "exit_cs" to "materials/exit_exams/Exit_ComputerScience_Materials.md",
        "exit_info_sci" to "materials/exit_exams/Exit_InformationSciences_Materials.md",
        "exit_psychology" to "materials/exit_exams/Exit_Psychology_Materials.md",
        "exit_software" to "materials/exit_exams/Exit_SoftwareEngineering_Materials.md",
        "exit_mechanical" to "materials/exit_exams/Exit_MechanicalEngineering_Materials.md",
        "exit_electrical" to "materials/exit_exams/Exit_ElectricalEngineering_Materials.md",
        "exit_law" to "materials/exit_exams/Exit_Law_Materials.md"
        "dept_accounting" to "materials/departments/Dept_AccountingFinance_Materials.md",
        "dept_economics" to "materials/departments/Dept_Economics_Materials.md",
        "dept_management" to "materials/departments/Dept_Management_Materials.md",
        "dept_lscm" to "materials/departments/Dept_LSCM_Materials.md",
        "dept_bais" to "materials/departments/Dept_BAIS_Materials.md",
        "dept_psir" to "materials/departments/Dept_PSIR_Materials.md",
        "dept_marketing" to "materials/departments/Dept_MarketingManagement_Materials.md",
        "dept_padm" to "materials/departments/Dept_PADM_Materials.md",
        "dept_cs" to "materials/departments/Dept_ComputerScience_Materials.md",
        "dept_info_sci" to "materials/departments/Dept_InformationSciences_Materials.md",
        "dept_psychology" to "materials/departments/Dept_Psychology_Materials.md",
        "dept_software" to "materials/departments/Dept_SoftwareEngineering_Materials.md",
        "dept_mechanical" to "materials/departments/Dept_MechanicalEngineering_Materials.md",
        "dept_electrical" to "materials/departments/Dept_ElectricalEngineering_Materials.md",
        "dept_law" to "materials/departments/Dept_Law_Materials.md",
    )

    // EUEE subjectId -> grade file subject name, for Grades 9-12 notes (32).
    private val gradeSubjects = mapOf(
        "euee_nat_maths" to "Math", "euee_soc_maths" to "Math",
        "euee_nat_english" to "English", "euee_soc_english" to "English",
        "euee_nat_physics" to "Physics",
        "biology" to "Biology", "chemistry" to "Chemistry",
        "euee_soc_history" to "History", "euee_soc_geography" to "Geography",
        "euee_soc_economics" to "Economics"
    )

    /** Asset path for a subject, honouring a "Grade 9".."Grade 12" filter. */
    fun assetPathFor(subjectId: String, gradeFilter: String): String? {
        val grade = Regex("""Grade\s*(9|10|11|12)""").find(gradeFilter)?.groupValues?.get(1)
        val gradeSubject = gradeSubjects[subjectId]
        if (grade != null && gradeSubject != null) {
            return "materials/grade$grade/Grade${grade}_${gradeSubject}_Materials.md"
        }
        return subjectAssets[subjectId]
    }

    fun loadSubjectMaterials(context: Context, grade: Int, subject: String): String? {
        return readAsset(context, "materials/grade$grade/Grade${grade}_${subject}_Materials.md")
    }

    fun listSubjects(context: Context, grade: Int): List<String> {
        return try {
            context.assets.list("materials/grade$grade")?.toList() ?: emptyList()
        } catch (e: Exception) {
            emptyList()
        }
    }

    /**
     * Notes for a subject as reader units, or empty when no bundled file
     * exists (caller then falls back to database notes).
     */
    fun loadNotes(context: Context, subjectId: String, gradeFilter: String): List<SubjectNote> {
        val path = assetPathFor(subjectId, gradeFilter) ?: return emptyList()
        val cacheKey = "$subjectId|$path"
        notesCache[cacheKey]?.let { return it }
        val markdown = readAsset(context, path) ?: return emptyList()
        val notes = parseNotes(markdown, subjectId, gradeFilter)
        notesCache[cacheKey] = notes
        return notes
    }

    private fun readAsset(context: Context, path: String): String? {
        return try {
            context.assets.open(path).bufferedReader().use { it.readText() }
        } catch (e: Exception) {
            null
        }
    }

    private val excludedHeading = Regex(
        """(?i)\b(flashcards?|mcqs?|multiple[ -]choice questions?)\b"""
    )
    private val headingRegex = Regex("""^(#{1,4})\s+(.*)$""")

    private val chapterHeading = Regex("""\b(Chapter|Unit)\s*\d+""", RegexOption.IGNORE_CASE)

    /** Split markdown into one note per major heading, cards/MCQs removed. */
    fun parseNotes(markdown: String, subjectId: String, gradeFilter: String): List<SubjectNote> {
        val sections = mutableListOf<Pair<String, StringBuilder>>()
        var skipLevel = -1
        var current: StringBuilder? = null
        var parentHeading = ""

        for (line in markdown.lines()) {
            val heading = headingRegex.find(line)
            if (heading != null) {
                val level = heading.groupValues[1].length
                val title = heading.groupValues[2].trim()
                if (skipLevel >= 0 && level > skipLevel) continue
                skipLevel = -1
                if (excludedHeading.containsMatchIn(title)) {
                    skipLevel = level
                    current = null
                    continue
                }
                if (level == 2) parentHeading = title
                // Freshman Natural files put chapters as ### under a generic
                // ## Notes / ## Part heading; split those into chapter notes
                // instead of one whole-course note.
                val isChapterSubheading = level == 3 &&
                    (parentHeading.equals("Notes", ignoreCase = true) ||
                        parentHeading.startsWith("Part", ignoreCase = true)) &&
                    chapterHeading.containsMatchIn(title)
                if (level <= 2 || isChapterSubheading) {
                    val body = StringBuilder()
                    sections.add(title to body)
                    current = body
                    continue
                }
            }
            if (skipLevel >= 0) continue
            current?.appendLine(line)
        }

        val gradeLevel = if (gradeFilter.startsWith("Grade")) gradeFilter else "General"
        return sections.mapIndexedNotNull { index, (title, body) ->
            val content = body.toString().trim()
            if (content.length < 40 && !title.equals("Sources", ignoreCase = true)) {
                null
            } else {
                SubjectNote(
                    id = "bundled_${subjectId}_${gradeLevel.replace(" ", "")}_$index",
                    subjectId = subjectId,
                    unit = title,
                    title = title,
                    content = content,
                    gradeLevel = gradeLevel
                )
            }
        }
    }
}
