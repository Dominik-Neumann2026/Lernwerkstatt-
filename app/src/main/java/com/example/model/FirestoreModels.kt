package com.example.model

import androidx.annotation.Keep
import com.google.firebase.Timestamp
import com.google.firebase.firestore.DocumentId
import com.google.firebase.firestore.IgnoreExtraProperties
import com.google.firebase.firestore.ServerTimestamp

val ALL_DOMAIN_IDS = listOf(
    "alltag",
    "sicherheit",
    "kommunikation",
    "lesen",
    "rechnen",
    "mobilitaet",
    "gesundheit",
    "digital",
    "freizeit",
    "selbstbestimmung"
)

enum class SupportLevel(val label: String, val shortHint: String) {
    SELBSTAENDIG("Selbstständig", "Schafft die Aufgabe alleine und sicher"),
    MIT_IMPULS("Mit kleinem Impuls", "Braucht eine kurze Erinnerung oder einen Hinweis"),
    MIT_BEGLEITUNG("Mit Begleitung", "Übt gemeinsam mit Unterstützung");

    companion object {
        fun fromRaw(raw: String): SupportLevel =
            entries.firstOrNull { it.name == raw } ?: MIT_IMPULS
    }
}

@Keep
@IgnoreExtraProperties
data class UserProfile(
    @DocumentId val id: String = "",
    val userId: String = "",
    val learnerName: String = "Lernende Person",
    val totalStars: Long = 0L,
    val completedSessions: Long = 0L,
    val caregiverPin: String = "2468",
    val largeButtons: Boolean = false,
    val simpleNavigation: Boolean = false,
    val simplifiedLanguage: Boolean = true,
    val ttsEnabled: Boolean = true,
    val autoRead: Boolean = false,
    val speechRate: Double = 0.9,
    val selectedVoice: String = "",
    val pictureSupport: Boolean = true,
    val highContrast: Boolean = false,
    val reducedMotion: Boolean = false,
    val fontScale: Double = 1.0,
    val alternativeInput: Boolean = false,
    val unlockedDomains: List<String> = ALL_DOMAIN_IDS,
    val earnedBadges: List<String> = emptyList(),
    @ServerTimestamp val createdAt: Timestamp? = null,
    @ServerTimestamp val updatedAt: Timestamp? = null
)

@Keep
@IgnoreExtraProperties
data class UnitProgress(
    @DocumentId val id: String = "",
    val userId: String = "",
    val unitId: String = "",
    val masteredTaskIds: List<String> = emptyList(),
    val reviewTaskIds: List<String> = emptyList(),
    val practiceCount: Long = 0L,
    val correctCount: Long = 0L,
    val starsEarned: Long = 0L,
    val everydayMissionDone: Boolean = false,
    val simplifiedActive: Boolean = false,
    @ServerTimestamp val createdAt: Timestamp? = null,
    @ServerTimestamp val updatedAt: Timestamp? = null
)

@Keep
@IgnoreExtraProperties
data class LearningGoal(
    @DocumentId val id: String = "",
    val userId: String = "",
    val title: String = "",
    val description: String = "",
    val domainId: String = "alltag",
    val targetUnitId: String = "",
    val targetSessions: Long = 3L,
    val completedSessions: Long = 0L,
    val achieved: Boolean = false,
    @ServerTimestamp val createdAt: Timestamp? = null,
    @ServerTimestamp val updatedAt: Timestamp? = null
)

@Keep
@IgnoreExtraProperties
data class DevelopmentNote(
    @DocumentId val id: String = "",
    val userId: String = "",
    val title: String = "",
    val observation: String = "",
    val domainId: String = "alltag",
    val supportLevel: String = SupportLevel.MIT_IMPULS.name,
    val strengthHighlight: String = "",
    @ServerTimestamp val createdAt: Timestamp? = null,
    @ServerTimestamp val updatedAt: Timestamp? = null
)

@Keep
@IgnoreExtraProperties
data class CommCard(
    @DocumentId val id: String = "",
    val userId: String = "",
    val label: String = "",
    val spokenText: String = "",
    val category: String = "Eigene Karten",
    val iconKey: String = "chat",
    @ServerTimestamp val createdAt: Timestamp? = null,
    @ServerTimestamp val updatedAt: Timestamp? = null
)

@Keep
@IgnoreExtraProperties
data class EverydayRoutine(
    @DocumentId val id: String = "",
    val userId: String = "",
    val title: String = "",
    val timeOfDay: String = "Alltag",
    val steps: List<String> = emptyList(),
    val completedCount: Long = 0L,
    @ServerTimestamp val createdAt: Timestamp? = null,
    @ServerTimestamp val updatedAt: Timestamp? = null
)

@Keep
@IgnoreExtraProperties
data class SafetyCard(
    @DocumentId val id: String = "",
    val userId: String = "",
    val fullName: String = "",
    val addressInfo: String = "",
    val contactOneName: String = "",
    val contactOnePhone: String = "",
    val contactTwoName: String = "",
    val contactTwoPhone: String = "",
    val medicalNote: String = "",
    val supportNote: String = "",
    @ServerTimestamp val createdAt: Timestamp? = null,
    @ServerTimestamp val updatedAt: Timestamp? = null
)
