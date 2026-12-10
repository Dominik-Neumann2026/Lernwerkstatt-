package com.example.model

import androidx.annotation.DrawableRes
import androidx.compose.runtime.Immutable
import androidx.compose.ui.graphics.Color

enum class TaskType {
    SINGLE_CHOICE,
    TRUE_FALSE,
    SEQUENCE_ORDER,
    SCENARIO_DECISION
}

enum class VisualDiagramType {
    DAILY_TIMELINE,
    KITCHEN_SAFETY,
    EMERGENCY_NUMBERS,
    FIRE_AND_HOME_SAFETY,
    EMOTION_COMPASS,
    COMMUNICATION_STEPS,
    SIGNS_AND_SYMBOLS,
    FORM_AND_LIST,
    EURO_MONEY,
    CLOCK_TIME,
    CALENDAR_WEEK,
    TRAFFIC_CROSSING,
    BUS_AND_SHOPPING,
    HEALTHY_PLATE,
    CALM_BREATHING,
    DIGITAL_SHIELD,
    NATURE_WEATHER,
    CONTRACT_CHECK
}

@Immutable
data class LearningDomain(
    val id: String,
    val title: String,
    val shortTitle: String,
    val description: String,
    val accentColor: Color,
    @DrawableRes val illustrationRes: Int,
    val iconKey: String
)

@Immutable
data class EverydayMission(
    val title: String,
    val scenario: String,
    val steps: List<String>
)

@Immutable
data class LearningTask(
    val id: String,
    val unitId: String,
    val type: TaskType,
    val prompt: String,
    val simplifiedHint: String,
    val options: List<String>,
    val correctIndex: Int = 0,
    val correctOrder: List<Int> = emptyList(),
    val encouragingExplanation: String,
    val difficulty: Int = 1,
    val everydayTag: String = "Alltag"
)

@Immutable
data class LearningUnit(
    val id: String,
    val number: Int,
    val domainId: String,
    val title: String,
    val subtitle: String,
    val easyExplanation: List<String>,
    val ultraSimpleSummary: List<String>,
    val keyRules: List<String>,
    val everydaySituation: String,
    val mission: EverydayMission,
    val diagramType: VisualDiagramType,
    @DrawableRes val illustrationRes: Int,
    val tasks: List<LearningTask>
)

@Immutable
data class MotivationBadge(
    val id: String,
    val title: String,
    val description: String,
    val iconKey: String,
    val requiredStars: Int = 0,
    val requiredDomainId: String? = null
)

@Immutable
data class AdaptiveSession(
    val unit: LearningUnit,
    val tasks: List<LearningTask>,
    val focusLabel: String,
    val simplifiedModeSuggested: Boolean
)
