package com.example.model

import androidx.compose.runtime.Immutable
import androidx.compose.ui.graphics.Color

@Immutable
data class ReadAloudSection(
    val id: String,
    val heading: String,
    val readAloudParagraphs: List<String>,
    val keySentence: String,
    val readerTip: String,
    val conversationQuestion: String
) {
    fun buildSpeakableText(includeQuestion: Boolean = false): String = buildString {
        append("$heading. ")
        readAloudParagraphs.forEach { paragraph ->
            append("$paragraph ")
        }
        append("Merksatz: $keySentence")
        if (includeQuestion && conversationQuestion.isNotBlank()) {
            append(" Frage zum gemeinsamen Nachdenken: $conversationQuestion")
        }
    }
}

@Immutable
data class ReadAloudChapter(
    val id: String,
    val domainId: String?,
    val title: String,
    val shortTitle: String,
    val subtitle: String,
    val audienceNote: String,
    val estimatedMinutes: Int,
    val iconKey: String,
    val accentColor: Color,
    val introSpeech: String,
    val sections: List<ReadAloudSection>,
    val checklistSummary: List<String>
) {
    fun buildShareableScript(): String = buildString {
        appendLine("LernWeg Vorlese-Leitfaden: $title")
        appendLine(subtitle)
        appendLine("Zielgruppe: $audienceNote (ca. $estimatedMinutes Min.)")
        appendLine("======================================")
        appendLine()
        sections.forEachIndexed { idx, section ->
            appendLine("${idx + 1}. ${section.heading}")
            section.readAloudParagraphs.forEach { p ->
                appendLine(p)
            }
            appendLine("Merksatz: ${section.keySentence}")
            appendLine("Tipp fürs Vorlesen: ${section.readerTip}")
            appendLine("Gemeinsam sprechen: ${section.conversationQuestion}")
            appendLine()
        }
        appendLine("Das Wichtigste auf einen Blick:")
        checklistSummary.forEach { item ->
            appendLine("- $item")
        }
    }
}
