package com.example.data

import com.example.model.CommCard
import com.example.model.DevelopmentNote
import com.example.model.EverydayRoutine
import com.example.model.LearningGoal
import com.example.model.SafetyCard
import com.example.model.SupportLevel
import com.example.model.UnitProgress
import com.example.model.UserProfile
import kotlinx.coroutines.flow.Flow

interface LernWegDataSource {

    fun observeProfile(uid: String): Flow<UserProfile?>

    fun observeUnitProgress(uid: String): Flow<Map<String, UnitProgress>>

    fun observeLearningGoals(uid: String): Flow<List<LearningGoal>>

    fun observeDevelopmentNotes(uid: String): Flow<List<DevelopmentNote>>

    fun observeCommCards(uid: String): Flow<List<CommCard>>

    fun observeRoutines(uid: String): Flow<List<EverydayRoutine>>

    fun observeSafetyCard(uid: String): Flow<SafetyCard?>

    suspend fun ensureProfileExists(defaultDisplayName: String?): Result<Unit>

    suspend fun updateProfileFields(fields: Map<String, Any>): Result<Unit>

    suspend fun recordPracticeOutcome(
        unitId: String,
        domainId: String,
        newlyMasteredTaskIds: List<String>,
        needsReviewTaskIds: List<String>,
        correctAnswers: Int,
        starsEarnedThisSession: Int,
        simplifiedActive: Boolean,
        updatedEarnedBadges: List<String>,
        matchingGoals: List<LearningGoal>
    ): Result<Unit>

    suspend fun recordMixedPracticeOutcome(
        taskUnitLookup: Map<String, String>,
        newlyMasteredTaskIds: List<String>,
        needsReviewTaskIds: List<String>,
        correctAnswers: Int,
        starsEarnedThisSession: Int,
        updatedEarnedBadges: List<String>
    ): Result<Unit>

    suspend fun setEverydayMissionDone(
        unitId: String,
        done: Boolean,
        awardBonusStar: Boolean
    ): Result<Unit>

    suspend fun createLearningGoal(
        title: String,
        description: String,
        domainId: String,
        targetUnitId: String,
        targetSessions: Int
    ): Result<Unit>

    suspend fun toggleGoalAchieved(goal: LearningGoal, achieved: Boolean): Result<Unit>

    suspend fun deleteLearningGoal(goalId: String): Result<Unit>

    suspend fun createDevelopmentNote(
        title: String,
        observation: String,
        domainId: String,
        supportLevel: SupportLevel,
        strengthHighlight: String
    ): Result<Unit>

    suspend fun deleteDevelopmentNote(noteId: String): Result<Unit>

    suspend fun createCommCard(
        label: String,
        spokenText: String,
        category: String,
        iconKey: String
    ): Result<Unit>

    suspend fun deleteCommCard(cardId: String): Result<Unit>

    suspend fun createRoutine(
        title: String,
        timeOfDay: String,
        steps: List<String>
    ): Result<Unit>

    suspend fun completeCustomRoutine(routine: EverydayRoutine): Result<Unit>

    suspend fun deleteRoutine(routineId: String): Result<Unit>

    suspend fun saveSafetyCard(
        fullName: String,
        addressInfo: String,
        contactOneName: String,
        contactOnePhone: String,
        contactTwoName: String,
        contactTwoPhone: String,
        medicalNote: String,
        supportNote: String
    ): Result<Unit>

    suspend fun awardCompanionStars(stars: Int): Result<Unit>
}
