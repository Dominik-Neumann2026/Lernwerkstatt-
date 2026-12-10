package com.example.engine

import androidx.compose.runtime.Immutable
import com.example.data.curriculum.CurriculumRegistry
import com.example.model.LearningTask
import com.example.model.LearningUnit
import com.example.model.TaskType

@Immutable
data class DetailedTaskExplanation(
    val headline: String,
    val domainId: String,
    val domainTitle: String,
    val unitTitle: String,
    val everydayTopic: String,
    val correctAnswerTitle: String,
    val correctAnswerSummary: String,
    val orderedSteps: List<String>,
    val coreExplanation: String,
    val backgroundParagraph: String,
    val keyRuleToRemember: String,
    val everydayApplication: String,
    val shortSpeakableText: String,
    val fullSpeakableText: String
)

object TaskExplanationBuilder {

    private val stopWords = setOf(
        "der", "die", "das", "ein", "eine", "einen", "einem", "einer", "und", "oder",
        "mit", "von", "für", "auf", "aus", "bei", "nach", "vor", "über", "unter",
        "ist", "sind", "wird", "kann", "soll", "muss", "nicht", "auch", "noch",
        "sehr", "mehr", "wenn", "weil", "dass", "aber", "dich", "dir", "dein",
        "deine", "man", "was", "wie", "wer", "warum", "immer", "oft", "gut"
    )

    fun buildForCorrectAnswer(
        task: LearningTask,
        fallbackUnit: LearningUnit,
        hadRetry: Boolean
    ): DetailedTaskExplanation {
        val unit = CurriculumRegistry.getUnit(task.unitId) ?: fallbackUnit
        val domain = CurriculumRegistry.getDomain(unit.domainId)

        val headline = when {
            task.type == TaskType.SEQUENCE_ORDER && !hadRetry ->
                "Stark! Du hast alle Schritte genau richtig geordnet."
            task.type == TaskType.SEQUENCE_ORDER ->
                "Toll gemacht! Jetzt stimmt die Reihenfolge genau."
            task.type == TaskType.SCENARIO_DECISION && !hadRetry ->
                "Klasse entschieden! So handelst du sicher im Alltag."
            task.type == TaskType.TRUE_FALSE && !hadRetry ->
                "Genau richtig erkannt!"
            !hadRetry ->
                "Super gelöst! Das hast du sicher gewusst."
            else ->
                "Wunderbar! Du bist drangeblieben und hast es gelöst."
        }

        val orderedSteps: List<String>
        val correctAnswerTitle: String
        val correctAnswerSummary: String

        if (task.type == TaskType.SEQUENCE_ORDER) {
            val order = task.correctOrder.ifEmpty { task.options.indices.toList() }
            orderedSteps = order.mapNotNull { idx -> task.options.getOrNull(idx) }
            correctAnswerTitle = "Die richtige Reihenfolge:"
            correctAnswerSummary = orderedSteps.mapIndexed { idx, step ->
                "${idx + 1}. $step"
            }.joinToString("  •  ")
        } else {
            orderedSteps = emptyList()
            val correctOption = task.options.getOrNull(task.correctIndex).orEmpty()
            correctAnswerTitle = when (task.type) {
                TaskType.TRUE_FALSE -> "Die richtige Einschätzung:"
                TaskType.SCENARIO_DECISION -> "Die sichere Entscheidung:"
                else -> "Deine richtige Antwort:"
            }
            correctAnswerSummary = correctOption
        }

        val taskKeywords = extractKeywords(
            "${task.prompt} $correctAnswerSummary ${task.encouragingExplanation} ${task.everydayTag}"
        )

        val bestParagraph = pickBestMatchingSentence(
            candidates = unit.easyExplanation,
            keywords = taskKeywords,
            excludeDuplicateOf = task.encouragingExplanation
        ) ?: unit.easyExplanation.firstOrNull().orEmpty()

        val bestRule = pickBestMatchingSentence(
            candidates = unit.keyRules,
            keywords = taskKeywords,
            excludeDuplicateOf = task.encouragingExplanation
        ) ?: unit.keyRules.firstOrNull()
            ?: "Nimm dir im Alltag Zeit und gehe Schritt für Schritt vor."

        val bestMissionStep = pickBestMatchingSentence(
            candidates = unit.mission.steps,
            keywords = taskKeywords,
            excludeDuplicateOf = ""
        )

        val everydayApplication = buildString {
            if (unit.everydaySituation.isNotBlank()) {
                append(unit.everydaySituation.trim())
            }
            if (!bestMissionStep.isNullOrBlank()) {
                if (isNotEmpty()) append(" ")
                append("Konkreter Schritt für deinen Alltag: ")
                append(bestMissionStep.trim())
                if (!bestMissionStep.trim().endsWith(".")) append(".")
            }
        }

        val coreExplanation = buildString {
            append(task.encouragingExplanation.trim())
            if (!task.encouragingExplanation.trim().endsWith(".") &&
                !task.encouragingExplanation.trim().endsWith("!")
            ) {
                append(".")
            }
            val extraClarity = when (task.type) {
                TaskType.SEQUENCE_ORDER ->
                    " Wenn du diese Reihenfolge einhältst, bleibt jeder Schritt übersichtlich und sicher."
                TaskType.SCENARIO_DECISION ->
                    " In genau solchen Momenten hilft dir diese ruhige und durchdachte Entscheidung weiter."
                TaskType.TRUE_FALSE ->
                    " Dieses Wissen schützt dich davor, im Alltag unsicher zu werden."
                TaskType.SINGLE_CHOICE ->
                    " So weißt du beim nächsten Mal sofort, worauf es ankommt."
            }
            append(extraClarity)
        }

        val shortSpeakableText = "$headline ${task.encouragingExplanation}"

        val fullSpeakableText = buildString {
            append("$headline ")
            if (orderedSteps.isNotEmpty()) {
                append("Die richtige Reihenfolge ist: ")
                orderedSteps.forEachIndexed { idx, step ->
                    append("Schritt ${idx + 1}: $step. ")
                }
            } else if (correctAnswerSummary.isNotBlank()) {
                append("$correctAnswerTitle $correctAnswerSummary. ")
            }
            append("Warum ist das richtig? $coreExplanation ")
            if (bestParagraph.isNotBlank()) {
                append("Hintergrund in Leichter Sprache: $bestParagraph ")
            }
            append("Merksatz für dich: $bestRule ")
            if (everydayApplication.isNotBlank()) {
                append("So hilft dir das im Alltag: $everydayApplication")
            }
        }

        return DetailedTaskExplanation(
            headline = headline,
            domainId = unit.domainId,
            domainTitle = domain?.shortTitle ?: "LernWeg",
            unitTitle = unit.title,
            everydayTopic = task.everydayTag.ifBlank { domain?.shortTitle ?: "Alltag" },
            correctAnswerTitle = correctAnswerTitle,
            correctAnswerSummary = correctAnswerSummary,
            orderedSteps = orderedSteps,
            coreExplanation = coreExplanation,
            backgroundParagraph = bestParagraph,
            keyRuleToRemember = bestRule,
            everydayApplication = everydayApplication,
            shortSpeakableText = shortSpeakableText,
            fullSpeakableText = fullSpeakableText
        )
    }

    private fun extractKeywords(text: String): Set<String> =
        text.lowercase()
            .split(Regex("[^a-zäöüß0-9]+"))
            .filter { it.length >= 4 && it !in stopWords }
            .toSet()

    private fun pickBestMatchingSentence(
        candidates: List<String>,
        keywords: Set<String>,
        excludeDuplicateOf: String
    ): String? {
        if (candidates.isEmpty()) return null
        val normalizedExclude = excludeDuplicateOf.trim().lowercase()
        val filtered = candidates.filter { candidate ->
            val norm = candidate.trim().lowercase()
            norm.isNotBlank() && norm != normalizedExclude
        }.ifEmpty { candidates }

        return filtered.maxByOrNull { candidate ->
            val candTokens = extractKeywords(candidate)
            var score = 0
            for (k in keywords) {
                if (k in candTokens) {
                    score += 3
                } else if (candTokens.any { it.startsWith(k.take(5)) || k.startsWith(it.take(5)) }) {
                    score += 1
                }
            }
            score
        }
    }
}
