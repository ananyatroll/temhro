package com.example.data

import android.content.Context
import org.json.JSONArray

/** The first AAU questions of the app (assets/uat), next to the sets in the lesson files. */
object UatQuestionsLoader {

    fun loadUatQuestions(context: Context): List<ExamQuestion> =
        read(context, "uat/uat_quantitative_reasoning.json", "aau_uat_quant", "uat_quantitative") +
            read(context, "uat/uat_verbal_reasoning.json", "aau_uat_verbal", "uat_verbal")

    private fun read(context: Context, file: String, id: String, subjectId: String): List<ExamQuestion> {
        val rows = JSONArray(SecureAssets.open(context, file).bufferedReader().use { it.readText() })
        return List(rows.length()) { i ->
            val row = rows.getJSONObject(i)
            ExamQuestion(
                "${id}_${i + 1}", subjectId, row.getString("question"),
                row.getString("A"), row.getString("B"), row.getString("C"), row.getString("D"),
                row.getString("correct").trim().uppercase(), row.optString("explanation")
            )
        }.filter { it.isUsable }
    }

    /** Some rows were cut off when they were copied: without all options and a marked answer nobody can get them right. */
    private val ExamQuestion.isUsable: Boolean
        get() = correctOption in listOf("A", "B", "C", "D") && listOf(questionText, optionA, optionB, optionC, optionD).none { it.isBlank() }
}
