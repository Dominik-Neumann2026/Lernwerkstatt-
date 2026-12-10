package com.example.engine

import com.example.data.curriculum.CurriculumRegistry
import com.example.model.AdaptiveSession
import com.example.model.LearningGoal
import com.example.model.LearningTask
import com.example.model.LearningUnit
import com.example.model.MotivationBadge
import com.example.model.UnitProgress

data class DomainMasteryStats(
    val domainId: String,
    val totalUnits: Int,
    val startedUnits: Int,
    val masteredUnits: Int,
    val totalTasks: Int,
    val masteredTasks: Int,
    val reviewTasks: Int,
    val completedMissions: Int
) {
    val masteryFraction: Float
        get() = if (totalTasks == 0) 0f else (masteredTasks.toFloat() / totalTasks.toFloat()).coerceIn(0f, 1f)
}

data class UnitRecommendation(
    val unit: LearningUnit,
    val reasonTitle: String,
    val reasonDetail: String
)

object AdaptiveLearningEngine {

    private const val DEFAULT_SESSION_SIZE = 6

    fun buildAdaptiveSession(
        unit: LearningUnit,
        progress: UnitProgress?,
        preferSimpleOrder: Boolean,
        sessionSize: Int = DEFAULT_SESSION_SIZE
    ): AdaptiveSession {
        val allTasks = unit.tasks
        val reviewIds = progress?.reviewTaskIds.orEmpty().toSet()
        val masteredIds = progress?.masteredTaskIds.orEmpty().toSet()

        val reviewTasks = allTasks.filter { it.id in reviewIds }
        val unseenTasks = allTasks.filter { it.id !in reviewIds && it.id !in masteredIds }
        val masteredTasks = allTasks.filter { it.id in masteredIds }

        val simplifiedSuggested = (progress?.simplifiedActive == true) || reviewTasks.size >= 3

        val orderedUnseen = if (preferSimpleOrder || simplifiedSuggested) {
            unseenTasks.sortedWith(compareBy<LearningTask> { it.difficulty }.thenBy { it.id })
        } else {
            unseenTasks
        }

        val selected = mutableListOf<LearningTask>()

        // 1. Gentle repetition of tasks that need review (up to 3)
        selected += reviewTasks.take(3)

        // 2. Fresh unseen tasks, trying to mix task types for engaging variety
        val neededAfterReview = (sessionSize - selected.size).coerceAtLeast(0)
        if (neededAfterReview > 0 && orderedUnseen.isNotEmpty()) {
            selected += pickVariedTasks(orderedUnseen, neededAfterReview)
        }

        // 3. Consolidation of previously mastered tasks if pool is nearly complete
        val remaining = (sessionSize - selected.size).coerceAtLeast(0)
        if (remaining > 0 && masteredTasks.isNotEmpty()) {
            val rotatedMastered = masteredTasks.drop((progress?.practiceCount?.toInt() ?: 0) % masteredTasks.size) +
                masteredTasks.take((progress?.practiceCount?.toInt() ?: 0) % masteredTasks.size)
            selected += pickVariedTasks(rotatedMastered, remaining)
        }

        // Fallback if a unit had fewer than sessionSize tasks
        val finalTasks = selected.distinctBy { it.id }.ifEmpty { allTasks.take(sessionSize) }

        val focusLabel = when {
            reviewTasks.isNotEmpty() && unseenTasks.isEmpty() -> "In Ruhe wiederholen"
            reviewTasks.isNotEmpty() -> "Wiederholen & Neues entdecken"
            unseenTasks.isEmpty() -> "Können sicher festigen"
            simplifiedSuggested -> "Schritt für Schritt üben"
            else -> "Neue Alltags-Aufgaben"
        }

        return AdaptiveSession(
            unit = unit,
            tasks = finalTasks,
            focusLabel = focusLabel,
            simplifiedModeSuggested = simplifiedSuggested
        )
    }

    private fun pickVariedTasks(candidates: List<LearningTask>, limit: Int): List<LearningTask> {
        if (candidates.size <= limit) return candidates
        val grouped = candidates.groupBy { it.type }.values.map { it.toMutableList() }.toMutableList()
        val picked = mutableListOf<LearningTask>()
        var roundIndex = 0
        while (picked.size < limit && grouped.isNotEmpty()) {
            val bucket = grouped[roundIndex % grouped.size]
            if (bucket.isNotEmpty()) {
                picked += bucket.removeAt(0)
            }
            if (bucket.isEmpty()) {
                grouped.removeAt(roundIndex % grouped.size)
            } else {
                roundIndex++
            }
        }
        return picked
    }

    fun recommendNextUnit(
        unlockedDomains: List<String>,
        progressMap: Map<String, UnitProgress>,
        activeGoals: List<LearningGoal>
    ): UnitRecommendation {
        val unlockedUnits = CurriculumRegistry.allUnits.filter { it.domainId in unlockedDomains }
            .ifEmpty { CurriculumRegistry.allUnits }

        // 1. Active personal learning goal with a specific unit
        val goalWithUnit = activeGoals.firstOrNull { !it.achieved && it.targetUnitId.isNotEmpty() }
        if (goalWithUnit != null) {
            val unit = unlockedUnits.firstOrNull { it.id == goalWithUnit.targetUnitId }
            if (unit != null) {
                return UnitRecommendation(
                    unit = unit,
                    reasonTitle = "Dein persönliches Lernziel",
                    reasonDetail = goalWithUnit.title
                )
            }
        }

        // 2. Unit with gentle repetition tasks waiting
        val reviewUnit = unlockedUnits.firstOrNull { unit ->
            val p = progressMap[unit.id]
            p != null && p.reviewTaskIds.isNotEmpty()
        }
        if (reviewUnit != null) {
            val count = progressMap[reviewUnit.id]?.reviewTaskIds?.size ?: 0
            return UnitRecommendation(
                unit = reviewUnit,
                reasonTitle = "Sanft festigen",
                reasonDetail = "$count Aufgaben warten auf eine kurze Wiederholung — ganz ohne Druck."
            )
        }

        // 3. Unit already started and in progress
        val inProgressUnit = unlockedUnits.firstOrNull { unit ->
            val p = progressMap[unit.id]
            p != null && p.masteredTaskIds.size < unit.tasks.size
        }
        if (inProgressUnit != null) {
            val done = progressMap[inProgressUnit.id]?.masteredTaskIds?.size ?: 0
            return UnitRecommendation(
                unit = inProgressUnit,
                reasonTitle = "Weiterüben",
                reasonDetail = "Du hast schon $done von ${inProgressUnit.tasks.size} Aufgaben sicher gemeistert."
            )
        }

        // 4. Active goal targeting a domain
        val goalDomain = activeGoals.firstOrNull { !it.achieved }?.domainId
        if (goalDomain != null) {
            val domainUnit = unlockedUnits.firstOrNull { it.domainId == goalDomain && progressMap[it.id] == null }
            if (domainUnit != null) {
                return UnitRecommendation(
                    unit = domainUnit,
                    reasonTitle = "Passend zu deinem Lernziel",
                    reasonDetail = "Starte diese Einheit in deinem eigenen Tempo."
                )
            }
        }

        // 5. Next new unit
        val freshUnit = unlockedUnits.firstOrNull { progressMap[it.id] == null } ?: unlockedUnits.first()
        return UnitRecommendation(
            unit = freshUnit,
            reasonTitle = "Neues Thema entdecken",
            reasonDetail = freshUnit.subtitle
        )
    }

    fun computeDomainStats(
        domainId: String,
        progressMap: Map<String, UnitProgress>
    ): DomainMasteryStats {
        val units = CurriculumRegistry.getUnitsForDomain(domainId)
        var started = 0
        var masteredUnits = 0
        var totalTasks = 0
        var masteredTasks = 0
        var reviewTasks = 0
        var missionsDone = 0

        units.forEach { unit ->
            totalTasks += unit.tasks.size
            val progress = progressMap[unit.id]
            if (progress != null) {
                if (progress.practiceCount > 0 || progress.masteredTaskIds.isNotEmpty() || progress.everydayMissionDone) {
                    started++
                }
                val masteredCount = progress.masteredTaskIds.count { id -> unit.tasks.any { it.id == id } }
                masteredTasks += masteredCount
                reviewTasks += progress.reviewTaskIds.size
                if (masteredCount >= (unit.tasks.size * 0.75f).toInt()) {
                    masteredUnits++
                }
                if (progress.everydayMissionDone) {
                    missionsDone++
                }
            }
        }

        return DomainMasteryStats(
            domainId = domainId,
            totalUnits = units.size,
            startedUnits = started,
            masteredUnits = masteredUnits,
            totalTasks = totalTasks,
            masteredTasks = masteredTasks,
            reviewTasks = reviewTasks,
            completedMissions = missionsDone
        )
    }

    fun computeUnitMasteryFraction(unit: LearningUnit, progress: UnitProgress?): Float {
        if (unit.tasks.isEmpty() || progress == null) return 0f
        val validMastered = progress.masteredTaskIds.count { id -> unit.tasks.any { it.id == id } }
        return (validMastered.toFloat() / unit.tasks.size.toFloat()).coerceIn(0f, 1f)
    }

    fun evaluateNewlyEarnedBadges(
        projectedTotalStars: Long,
        progressMap: Map<String, UnitProgress>,
        completedDomainId: String,
        existingBadgeIds: List<String>
    ): List<MotivationBadge> {
        val existingSet = existingBadgeIds.toSet()
        val newlyEarned = mutableListOf<MotivationBadge>()

        CurriculumRegistry.badges.forEach { badge ->
            if (badge.id in existingSet) return@forEach

            val starsMatch = badge.requiredStars > 0 && projectedTotalStars >= badge.requiredStars
            val domainMatch = badge.requiredDomainId != null && (
                badge.requiredDomainId == completedDomainId ||
                    CurriculumRegistry.getUnitsForDomain(badge.requiredDomainId).any { unit ->
                        (progressMap[unit.id]?.practiceCount ?: 0L) > 0L
                    }
                )

            if (starsMatch || domainMatch) {
                newlyEarned += badge
            }
        }
        return newlyEarned
    }

    fun buildSmartReviewSession(
        unlockedDomains: List<String>,
        progressMap: Map<String, UnitProgress>,
        sessionSize: Int = 6
    ): AdaptiveSession? {
        val unlockedUnits = CurriculumRegistry.allUnits.filter { it.domainId in unlockedDomains }
        val reviewPairs = mutableListOf<LearningTask>()
        unlockedUnits.forEach { unit ->
            val reviewIds = progressMap[unit.id]?.reviewTaskIds.orEmpty().toSet()
            if (reviewIds.isNotEmpty()) {
                reviewPairs += unit.tasks.filter { it.id in reviewIds }
            }
        }
        if (reviewPairs.isEmpty()) return null
        val picked = reviewPairs.take(sessionSize)
        val firstUnit = CurriculumRegistry.getUnit(picked.first().unitId) ?: unlockedUnits.first()
        return AdaptiveSession(
            unit = firstUnit.copy(
                id = "smart_review_mix",
                title = "Sanfte Wiederholung",
                subtitle = "Gemischte Aufgaben aus deinen bisherigen Themen"
            ),
            tasks = picked,
            focusLabel = "Wiederholen ohne Druck",
            simplifiedModeSuggested = true
        )
    }

    fun buildConfidenceMixSession(
        unlockedDomains: List<String>,
        progressMap: Map<String, UnitProgress>,
        sessionSize: Int = 6
    ): AdaptiveSession {
        val unlockedUnits = CurriculumRegistry.allUnits.filter { it.domainId in unlockedDomains }
            .ifEmpty { CurriculumRegistry.allUnits }

        val masteredTasks = mutableListOf<LearningTask>()
        unlockedUnits.forEach { unit ->
            val masteredIds = progressMap[unit.id]?.masteredTaskIds.orEmpty().toSet()
            if (masteredIds.isNotEmpty()) {
                masteredTasks += unit.tasks.filter { it.id in masteredIds }
            }
        }

        val pool = if (masteredTasks.size >= sessionSize) {
            masteredTasks.shuffled().take(sessionSize)
        } else {
            val fallback = unlockedUnits
                .flatMap { it.tasks.filter { t -> t.difficulty == 1 }.take(2) }
                .shuffled()
            (masteredTasks + fallback).distinctBy { it.id }.take(sessionSize)
        }

        val baseUnit = unlockedUnits.first()
        return AdaptiveSession(
            unit = baseUnit.copy(
                id = "daily_confidence_mix",
                title = "Alltags-Mix zum Festigen",
                subtitle = "Bunte Auswahl aus deinen freigeschalteten Bereichen"
            ),
            tasks = pool,
            focusLabel = "Wissen sicher festigen",
            simplifiedModeSuggested = false
        )
    }
}
