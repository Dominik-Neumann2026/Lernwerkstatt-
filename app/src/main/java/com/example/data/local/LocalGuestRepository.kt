package com.example.data.local

import android.content.Context
import android.util.Log
import com.example.data.LernWegDataSource
import com.example.model.ALL_DOMAIN_IDS
import com.example.model.CommCard
import com.example.model.DevelopmentNote
import com.example.model.EverydayRoutine
import com.example.model.LearningGoal
import com.example.model.SafetyCard
import com.example.model.SupportLevel
import com.example.model.UnitProgress
import com.example.model.UserProfile
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.sync.Mutex
import kotlinx.coroutines.sync.withLock
import kotlinx.coroutines.withContext
import org.json.JSONArray
import org.json.JSONObject
import java.io.File
import java.util.UUID

object GuestModePreferences {
    private const val PREFS_NAME = "lernweg_session_prefs"
    private const val KEY_IS_GUEST_MODE = "is_guest_mode"

    fun isGuestMode(context: Context): Boolean {
        val prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
        return prefs.getBoolean(KEY_IS_GUEST_MODE, false)
    }

    fun setGuestMode(context: Context, enabled: Boolean) {
        val prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
        prefs.edit().putBoolean(KEY_IS_GUEST_MODE, enabled).apply()
    }
}

class LocalGuestRepository(
    context: Context
) : LernWegDataSource {

    companion object {
        const val GUEST_UID = "guest_local"
        private const val TAG = "LocalGuestRepo"
        private const val STATE_FILE_NAME = "lernweg_guest_state.json"
    }

    private val appContext = context.applicationContext
    private val stateFile = File(appContext.filesDir, STATE_FILE_NAME)
    private val mutex = Mutex()

    private val _profile = MutableStateFlow<UserProfile?>(null)
    private val _unitProgress = MutableStateFlow<Map<String, UnitProgress>>(emptyMap())
    private val _learningGoals = MutableStateFlow<List<LearningGoal>>(emptyList())
    private val _developmentNotes = MutableStateFlow<List<DevelopmentNote>>(emptyList())
    private val _commCards = MutableStateFlow<List<CommCard>>(emptyList())
    private val _routines = MutableStateFlow<List<EverydayRoutine>>(emptyList())
    private val _safetyCard = MutableStateFlow<SafetyCard?>(null)

    @Volatile
    private var loadedFromDisk = false

    override fun observeProfile(uid: String): Flow<UserProfile?> = _profile.asStateFlow()

    override fun observeUnitProgress(uid: String): Flow<Map<String, UnitProgress>> = _unitProgress.asStateFlow()

    override fun observeLearningGoals(uid: String): Flow<List<LearningGoal>> = _learningGoals.asStateFlow()

    override fun observeDevelopmentNotes(uid: String): Flow<List<DevelopmentNote>> = _developmentNotes.asStateFlow()

    override fun observeCommCards(uid: String): Flow<List<CommCard>> = _commCards.asStateFlow()

    override fun observeRoutines(uid: String): Flow<List<EverydayRoutine>> = _routines.asStateFlow()

    override fun observeSafetyCard(uid: String): Flow<SafetyCard?> = _safetyCard.asStateFlow()

    override suspend fun ensureProfileExists(defaultDisplayName: String?): Result<Unit> = runMutation {
        ensureLoadedLocked()
        if (_profile.value == null) {
            _profile.value = UserProfile(
                id = GUEST_UID,
                userId = GUEST_UID,
                learnerName = sanitizeLearnerName(defaultDisplayName ?: "Gast"),
                unlockedDomains = ALL_DOMAIN_IDS
            )
            persistLocked()
        }
    }

    override suspend fun updateProfileFields(fields: Map<String, Any>): Result<Unit> = runMutation {
        ensureLoadedLocked()
        var current = _profile.value ?: UserProfile(
            id = GUEST_UID,
            userId = GUEST_UID,
            learnerName = "Gast",
            unlockedDomains = ALL_DOMAIN_IDS
        )
        fields.forEach { (key, value) ->
            current = when (key) {
                "learnerName" -> current.copy(learnerName = sanitizeLearnerName(value as? String))
                "caregiverPin" -> {
                    val pin = (value as? String)?.trim().orEmpty()
                    require(pin.length in 4..8 && pin.all { it.isDigit() }) {
                        "PIN muss aus 4 bis 8 Ziffern bestehen."
                    }
                    current.copy(caregiverPin = pin)
                }
                "speechRate" -> current.copy(
                    speechRate = ((value as? Number)?.toDouble() ?: 0.9).coerceIn(0.5, 1.6)
                )
                "fontScale" -> current.copy(
                    fontScale = ((value as? Number)?.toDouble() ?: 1.0).coerceIn(0.9, 1.6)
                )
                "selectedVoice" -> current.copy(
                    selectedVoice = ((value as? String) ?: "").take(120)
                )
                "unlockedDomains" -> {
                    @Suppress("UNCHECKED_CAST")
                    val rawList = (value as? List<String>).orEmpty()
                        .filter { it in ALL_DOMAIN_IDS }
                        .distinct()
                        .take(16)
                    current.copy(unlockedDomains = rawList)
                }
                "earnedBadges" -> {
                    @Suppress("UNCHECKED_CAST")
                    val rawBadges = (value as? List<String>).orEmpty()
                        .distinct()
                        .take(50)
                    current.copy(earnedBadges = rawBadges)
                }
                "totalStars" -> current.copy(
                    totalStars = ((value as? Number)?.toLong() ?: current.totalStars).coerceIn(0L, 100000L)
                )
                "completedSessions" -> current.copy(
                    completedSessions = ((value as? Number)?.toLong() ?: current.completedSessions).coerceIn(0L, 100000L)
                )
                "largeButtons" -> current.copy(largeButtons = (value as? Boolean) ?: false)
                "simpleNavigation" -> current.copy(simpleNavigation = (value as? Boolean) ?: false)
                "simplifiedLanguage" -> current.copy(simplifiedLanguage = (value as? Boolean) ?: true)
                "ttsEnabled" -> current.copy(ttsEnabled = (value as? Boolean) ?: true)
                "autoRead" -> current.copy(autoRead = (value as? Boolean) ?: false)
                "pictureSupport" -> current.copy(pictureSupport = (value as? Boolean) ?: true)
                "highContrast" -> current.copy(highContrast = (value as? Boolean) ?: false)
                "reducedMotion" -> current.copy(reducedMotion = (value as? Boolean) ?: false)
                "alternativeInput" -> current.copy(alternativeInput = (value as? Boolean) ?: false)
                else -> current
            }
        }
        _profile.value = current
        persistLocked()
    }

    override suspend fun recordPracticeOutcome(
        unitId: String,
        domainId: String,
        newlyMasteredTaskIds: List<String>,
        needsReviewTaskIds: List<String>,
        correctAnswers: Int,
        starsEarnedThisSession: Int,
        simplifiedActive: Boolean,
        updatedEarnedBadges: List<String>,
        matchingGoals: List<LearningGoal>
    ): Result<Unit> = runMutation {
        ensureLoadedLocked()
        val safeUnitId = unitId.trim().take(60)
        val currentMap = _unitProgress.value.toMutableMap()
        val existing = currentMap[safeUnitId]

        val updatedUnit = if (existing == null) {
            val reviewSet = needsReviewTaskIds.distinct().take(50)
            val masteredSet = newlyMasteredTaskIds
                .filterNot { it in reviewSet }
                .distinct()
                .take(50)
            UnitProgress(
                id = safeUnitId,
                userId = GUEST_UID,
                unitId = safeUnitId,
                masteredTaskIds = masteredSet,
                reviewTaskIds = reviewSet,
                practiceCount = 1L,
                correctCount = correctAnswers.toLong().coerceIn(0L, 100000L),
                starsEarned = starsEarnedThisSession.toLong().coerceIn(0L, 1000L),
                everydayMissionDone = false,
                simplifiedActive = simplifiedActive
            )
        } else {
            val mergedMastered = (existing.masteredTaskIds + newlyMasteredTaskIds)
                .filterNot { it in needsReviewTaskIds }
                .distinct()
                .take(50)
            val mergedReview = ((existing.reviewTaskIds - newlyMasteredTaskIds.toSet()) + needsReviewTaskIds)
                .distinct()
                .take(50)
            existing.copy(
                masteredTaskIds = mergedMastered,
                reviewTaskIds = mergedReview,
                practiceCount = (existing.practiceCount + 1L).coerceAtMost(100000L),
                correctCount = (existing.correctCount + correctAnswers.toLong()).coerceIn(0L, 100000L),
                starsEarned = (existing.starsEarned + starsEarnedThisSession.toLong()).coerceIn(0L, 1000L),
                simplifiedActive = simplifiedActive
            )
        }
        currentMap[safeUnitId] = updatedUnit
        _unitProgress.value = currentMap

        val currentProfile = _profile.value ?: UserProfile(id = GUEST_UID, userId = GUEST_UID, learnerName = "Gast")
        val mergedBadges = (currentProfile.earnedBadges + updatedEarnedBadges)
            .distinct()
            .take(50)
        _profile.value = currentProfile.copy(
            totalStars = (currentProfile.totalStars + starsEarnedThisSession.toLong()).coerceIn(0L, 100000L),
            completedSessions = (currentProfile.completedSessions + 1L).coerceIn(0L, 100000L),
            earnedBadges = mergedBadges
        )

        val matchingIds = matchingGoals
            .filter { !it.achieved && (it.targetUnitId == safeUnitId || (it.targetUnitId.isEmpty() && it.domainId == domainId)) }
            .map { it.id }
            .toSet()

        if (matchingIds.isNotEmpty()) {
            _learningGoals.value = _learningGoals.value.map { goal ->
                if (goal.id in matchingIds && !goal.achieved) {
                    val nextCompleted = (goal.completedSessions + 1L).coerceAtMost(goal.targetSessions.coerceIn(1L, 100L))
                    goal.copy(
                        completedSessions = nextCompleted,
                        achieved = nextCompleted >= goal.targetSessions
                    )
                } else {
                    goal
                }
            }
        }
        persistLocked()
    }

    override suspend fun recordMixedPracticeOutcome(
        taskUnitLookup: Map<String, String>,
        newlyMasteredTaskIds: List<String>,
        needsReviewTaskIds: List<String>,
        correctAnswers: Int,
        starsEarnedThisSession: Int,
        updatedEarnedBadges: List<String>
    ): Result<Unit> = runMutation {
        ensureLoadedLocked()
        val currentMap = _unitProgress.value.toMutableMap()
        val allInvolvedUnitIds = (newlyMasteredTaskIds + needsReviewTaskIds)
            .mapNotNull { taskUnitLookup[it] }
            .distinct()

        allInvolvedUnitIds.forEach { realUnitId ->
            val unitMastered = newlyMasteredTaskIds.filter { taskUnitLookup[it] == realUnitId }
            val unitReview = needsReviewTaskIds.filter { taskUnitLookup[it] == realUnitId }
            val existing = currentMap[realUnitId]
            currentMap[realUnitId] = if (existing == null) {
                val cleanReview = unitReview.distinct().take(50)
                val cleanMastered = unitMastered.filterNot { it in cleanReview }.distinct().take(50)
                UnitProgress(
                    id = realUnitId,
                    userId = GUEST_UID,
                    unitId = realUnitId,
                    masteredTaskIds = cleanMastered,
                    reviewTaskIds = cleanReview,
                    practiceCount = 1L,
                    correctCount = cleanMastered.size.toLong(),
                    starsEarned = 1L,
                    everydayMissionDone = false,
                    simplifiedActive = cleanReview.size >= 2
                )
            } else {
                val mergedMastered = (existing.masteredTaskIds + unitMastered)
                    .filterNot { it in unitReview }
                    .distinct()
                    .take(50)
                val mergedReview = ((existing.reviewTaskIds - unitMastered.toSet()) + unitReview)
                    .distinct()
                    .take(50)
                existing.copy(
                    masteredTaskIds = mergedMastered,
                    reviewTaskIds = mergedReview,
                    practiceCount = (existing.practiceCount + 1L).coerceAtMost(100000L),
                    correctCount = (existing.correctCount + unitMastered.size.toLong()).coerceAtMost(100000L)
                )
            }
        }
        _unitProgress.value = currentMap

        val currentProfile = _profile.value ?: UserProfile(id = GUEST_UID, userId = GUEST_UID, learnerName = "Gast")
        val mergedBadges = (currentProfile.earnedBadges + updatedEarnedBadges)
            .distinct()
            .take(50)
        _profile.value = currentProfile.copy(
            totalStars = (currentProfile.totalStars + starsEarnedThisSession.toLong()).coerceIn(0L, 100000L),
            completedSessions = (currentProfile.completedSessions + 1L).coerceIn(0L, 100000L),
            earnedBadges = mergedBadges
        )
        persistLocked()
    }

    override suspend fun setEverydayMissionDone(
        unitId: String,
        done: Boolean,
        awardBonusStar: Boolean
    ): Result<Unit> = runMutation {
        ensureLoadedLocked()
        val safeUnitId = unitId.trim().take(60)
        val currentMap = _unitProgress.value.toMutableMap()
        val existing = currentMap[safeUnitId]

        val bonus: Long
        if (existing == null) {
            bonus = if (done && awardBonusStar) 2L else 0L
            currentMap[safeUnitId] = UnitProgress(
                id = safeUnitId,
                userId = GUEST_UID,
                unitId = safeUnitId,
                starsEarned = bonus,
                everydayMissionDone = done
            )
        } else {
            val shouldAward = done && !existing.everydayMissionDone && awardBonusStar
            bonus = if (shouldAward) 2L else 0L
            currentMap[safeUnitId] = existing.copy(
                everydayMissionDone = done,
                starsEarned = (existing.starsEarned + bonus).coerceIn(0L, 1000L)
            )
        }
        _unitProgress.value = currentMap

        if (bonus > 0L) {
            incrementProfileStarsLocked(bonus)
        }
        persistLocked()
    }

    override suspend fun createLearningGoal(
        title: String,
        description: String,
        domainId: String,
        targetUnitId: String,
        targetSessions: Int
    ): Result<Unit> = runMutation {
        ensureLoadedLocked()
        val cleanTitle = title.trim().take(120)
        require(cleanTitle.isNotEmpty()) { "Bitte gib einen Ziel-Titel ein." }
        val safeDomain = if (domainId in ALL_DOMAIN_IDS) domainId else "alltag"
        val newGoal = LearningGoal(
            id = "goal_${UUID.randomUUID()}",
            userId = GUEST_UID,
            title = cleanTitle,
            description = description.trim().take(400),
            domainId = safeDomain,
            targetUnitId = targetUnitId.trim().take(60),
            targetSessions = targetSessions.toLong().coerceIn(1L, 100L),
            completedSessions = 0L,
            achieved = false
        )
        _learningGoals.value = listOf(newGoal) + _learningGoals.value
        persistLocked()
    }

    override suspend fun toggleGoalAchieved(goal: LearningGoal, achieved: Boolean): Result<Unit> = runMutation {
        ensureLoadedLocked()
        val completed = if (achieved) {
            goal.targetSessions.coerceIn(1L, 100L)
        } else {
            goal.completedSessions.coerceIn(0L, (goal.targetSessions - 1L).coerceAtLeast(0L))
        }
        _learningGoals.value = _learningGoals.value.map { item ->
            if (item.id == goal.id) {
                item.copy(completedSessions = completed, achieved = achieved)
            } else {
                item
            }
        }
        persistLocked()
    }

    override suspend fun deleteLearningGoal(goalId: String): Result<Unit> = runMutation {
        ensureLoadedLocked()
        _learningGoals.value = _learningGoals.value.filterNot { it.id == goalId }
        persistLocked()
    }

    override suspend fun createDevelopmentNote(
        title: String,
        observation: String,
        domainId: String,
        supportLevel: SupportLevel,
        strengthHighlight: String
    ): Result<Unit> = runMutation {
        ensureLoadedLocked()
        val cleanTitle = title.trim().take(120)
        val cleanObservation = observation.trim().take(2000)
        require(cleanTitle.isNotEmpty() && cleanObservation.isNotEmpty()) {
            "Bitte Titel und Beobachtung ausfüllen."
        }
        val safeDomain = if (domainId in ALL_DOMAIN_IDS) domainId else "alltag"
        val note = DevelopmentNote(
            id = "note_${UUID.randomUUID()}",
            userId = GUEST_UID,
            title = cleanTitle,
            observation = cleanObservation,
            domainId = safeDomain,
            supportLevel = supportLevel.name,
            strengthHighlight = strengthHighlight.trim().take(400)
        )
        _developmentNotes.value = listOf(note) + _developmentNotes.value
        persistLocked()
    }

    override suspend fun deleteDevelopmentNote(noteId: String): Result<Unit> = runMutation {
        ensureLoadedLocked()
        _developmentNotes.value = _developmentNotes.value.filterNot { it.id == noteId }
        persistLocked()
    }

    override suspend fun createCommCard(
        label: String,
        spokenText: String,
        category: String,
        iconKey: String
    ): Result<Unit> = runMutation {
        ensureLoadedLocked()
        val cleanLabel = label.trim().take(60)
        require(cleanLabel.isNotEmpty()) { "Bitte einen kurzen Kartentitel eingeben." }
        val cleanSpoken = spokenText.trim().take(240).ifEmpty { cleanLabel }
        val card = CommCard(
            id = "card_${UUID.randomUUID()}",
            userId = GUEST_UID,
            label = cleanLabel,
            spokenText = cleanSpoken,
            category = category.trim().take(40).ifEmpty { "Eigene Karten" },
            iconKey = iconKey.trim().take(40).ifEmpty { "chat" }
        )
        _commCards.value = listOf(card) + _commCards.value
        persistLocked()
    }

    override suspend fun deleteCommCard(cardId: String): Result<Unit> = runMutation {
        ensureLoadedLocked()
        _commCards.value = _commCards.value.filterNot { it.id == cardId }
        persistLocked()
    }

    override suspend fun createRoutine(
        title: String,
        timeOfDay: String,
        steps: List<String>
    ): Result<Unit> = runMutation {
        ensureLoadedLocked()
        val cleanTitle = title.trim().take(100)
        val cleanSteps = steps.map { it.trim().take(160) }.filter { it.isNotEmpty() }.take(20)
        require(cleanTitle.isNotEmpty() && cleanSteps.isNotEmpty()) {
            "Bitte Titel und mindestens einen Schritt angeben."
        }
        val routine = EverydayRoutine(
            id = "routine_${UUID.randomUUID()}",
            userId = GUEST_UID,
            title = cleanTitle,
            timeOfDay = timeOfDay.trim().take(40).ifEmpty { "Alltag" },
            steps = cleanSteps,
            completedCount = 0L
        )
        _routines.value = listOf(routine) + _routines.value
        persistLocked()
    }

    override suspend fun completeCustomRoutine(routine: EverydayRoutine): Result<Unit> = runMutation {
        ensureLoadedLocked()
        _routines.value = _routines.value.map { item ->
            if (item.id == routine.id) {
                item.copy(completedCount = (item.completedCount + 1L).coerceAtMost(10000L))
            } else {
                item
            }
        }
        incrementProfileStarsLocked(2L)
        persistLocked()
    }

    override suspend fun deleteRoutine(routineId: String): Result<Unit> = runMutation {
        ensureLoadedLocked()
        _routines.value = _routines.value.filterNot { it.id == routineId }
        persistLocked()
    }

    override suspend fun saveSafetyCard(
        fullName: String,
        addressInfo: String,
        contactOneName: String,
        contactOnePhone: String,
        contactTwoName: String,
        contactTwoPhone: String,
        medicalNote: String,
        supportNote: String
    ): Result<Unit> = runMutation {
        ensureLoadedLocked()
        _safetyCard.value = SafetyCard(
            id = "main",
            userId = GUEST_UID,
            fullName = fullName.trim().take(80),
            addressInfo = addressInfo.trim().take(200),
            contactOneName = contactOneName.trim().take(80),
            contactOnePhone = contactOnePhone.trim().take(40),
            contactTwoName = contactTwoName.trim().take(80),
            contactTwoPhone = contactTwoPhone.trim().take(40),
            medicalNote = medicalNote.trim().take(500),
            supportNote = supportNote.trim().take(500)
        )
        persistLocked()
    }

    override suspend fun awardCompanionStars(stars: Int): Result<Unit> = runMutation {
        ensureLoadedLocked()
        incrementProfileStarsLocked(stars.toLong().coerceIn(1L, 10L))
        persistLocked()
    }

    private fun incrementProfileStarsLocked(bonus: Long) {
        val current = _profile.value ?: UserProfile(id = GUEST_UID, userId = GUEST_UID, learnerName = "Gast")
        _profile.value = current.copy(
            totalStars = (current.totalStars + bonus).coerceIn(0L, 100000L)
        )
    }

    private suspend fun runMutation(block: suspend () -> Unit): Result<Unit> {
        return try {
            mutex.withLock {
                block()
            }
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            Log.e(TAG, "Local guest mutation failed", e)
            Result.failure(e)
        }
    }

    private suspend fun ensureLoadedLocked() {
        if (loadedFromDisk) return
        withContext(Dispatchers.IO) {
            if (stateFile.exists()) {
                runCatching {
                    val raw = stateFile.readText(Charsets.UTF_8)
                    if (raw.isNotBlank()) {
                        deserializeState(JSONObject(raw))
                    }
                }.onFailure { e ->
                    Log.w(TAG, "Could not read guest state file; starting fresh", e)
                }
            }
        }
        loadedFromDisk = true
    }

    private suspend fun persistLocked() {
        val jsonText = serializeState().toString()
        withContext(Dispatchers.IO) {
            val tmpFile = File(appContext.filesDir, "$STATE_FILE_NAME.tmp")
            tmpFile.writeText(jsonText, Charsets.UTF_8)
            if (!tmpFile.renameTo(stateFile)) {
                stateFile.writeText(jsonText, Charsets.UTF_8)
                tmpFile.delete()
            }
        }
    }

    private fun serializeState(): JSONObject {
        val root = JSONObject()

        _profile.value?.let { p ->
            root.put(
                "profile",
                JSONObject().apply {
                    put("learnerName", p.learnerName)
                    put("totalStars", p.totalStars)
                    put("completedSessions", p.completedSessions)
                    put("caregiverPin", p.caregiverPin)
                    put("largeButtons", p.largeButtons)
                    put("simpleNavigation", p.simpleNavigation)
                    put("simplifiedLanguage", p.simplifiedLanguage)
                    put("ttsEnabled", p.ttsEnabled)
                    put("autoRead", p.autoRead)
                    put("speechRate", p.speechRate)
                    put("selectedVoice", p.selectedVoice)
                    put("pictureSupport", p.pictureSupport)
                    put("highContrast", p.highContrast)
                    put("reducedMotion", p.reducedMotion)
                    put("fontScale", p.fontScale)
                    put("alternativeInput", p.alternativeInput)
                    put("unlockedDomains", p.unlockedDomains.toJsonArray())
                    put("earnedBadges", p.earnedBadges.toJsonArray())
                }
            )
        }

        val progressArray = JSONArray()
        _unitProgress.value.values.forEach { up ->
            progressArray.put(
                JSONObject().apply {
                    put("unitId", up.unitId)
                    put("masteredTaskIds", up.masteredTaskIds.toJsonArray())
                    put("reviewTaskIds", up.reviewTaskIds.toJsonArray())
                    put("practiceCount", up.practiceCount)
                    put("correctCount", up.correctCount)
                    put("starsEarned", up.starsEarned)
                    put("everydayMissionDone", up.everydayMissionDone)
                    put("simplifiedActive", up.simplifiedActive)
                }
            )
        }
        root.put("unitProgress", progressArray)

        val goalsArray = JSONArray()
        _learningGoals.value.forEach { g ->
            goalsArray.put(
                JSONObject().apply {
                    put("id", g.id)
                    put("title", g.title)
                    put("description", g.description)
                    put("domainId", g.domainId)
                    put("targetUnitId", g.targetUnitId)
                    put("targetSessions", g.targetSessions)
                    put("completedSessions", g.completedSessions)
                    put("achieved", g.achieved)
                }
            )
        }
        root.put("learningGoals", goalsArray)

        val notesArray = JSONArray()
        _developmentNotes.value.forEach { n ->
            notesArray.put(
                JSONObject().apply {
                    put("id", n.id)
                    put("title", n.title)
                    put("observation", n.observation)
                    put("domainId", n.domainId)
                    put("supportLevel", n.supportLevel)
                    put("strengthHighlight", n.strengthHighlight)
                }
            )
        }
        root.put("developmentNotes", notesArray)

        val cardsArray = JSONArray()
        _commCards.value.forEach { c ->
            cardsArray.put(
                JSONObject().apply {
                    put("id", c.id)
                    put("label", c.label)
                    put("spokenText", c.spokenText)
                    put("category", c.category)
                    put("iconKey", c.iconKey)
                }
            )
        }
        root.put("commCards", cardsArray)

        val routinesArray = JSONArray()
        _routines.value.forEach { r ->
            routinesArray.put(
                JSONObject().apply {
                    put("id", r.id)
                    put("title", r.title)
                    put("timeOfDay", r.timeOfDay)
                    put("steps", r.steps.toJsonArray())
                    put("completedCount", r.completedCount)
                }
            )
        }
        root.put("routines", routinesArray)

        _safetyCard.value?.let { s ->
            root.put(
                "safetyCard",
                JSONObject().apply {
                    put("fullName", s.fullName)
                    put("addressInfo", s.addressInfo)
                    put("contactOneName", s.contactOneName)
                    put("contactOnePhone", s.contactOnePhone)
                    put("contactTwoName", s.contactTwoName)
                    put("contactTwoPhone", s.contactTwoPhone)
                    put("medicalNote", s.medicalNote)
                    put("supportNote", s.supportNote)
                }
            )
        }

        return root
    }

    private fun deserializeState(root: JSONObject) {
        root.optJSONObject("profile")?.let { p ->
            val unlocked = p.optJSONArray("unlockedDomains").toStringList()
                .filter { it in ALL_DOMAIN_IDS }
                .ifEmpty { ALL_DOMAIN_IDS }
            _profile.value = UserProfile(
                id = GUEST_UID,
                userId = GUEST_UID,
                learnerName = sanitizeLearnerName(p.optString("learnerName", "Gast")),
                totalStars = p.optLong("totalStars", 0L).coerceIn(0L, 100000L),
                completedSessions = p.optLong("completedSessions", 0L).coerceIn(0L, 100000L),
                caregiverPin = p.optString("caregiverPin", "2468").ifBlank { "2468" },
                largeButtons = p.optBoolean("largeButtons", false),
                simpleNavigation = p.optBoolean("simpleNavigation", false),
                simplifiedLanguage = p.optBoolean("simplifiedLanguage", true),
                ttsEnabled = p.optBoolean("ttsEnabled", true),
                autoRead = p.optBoolean("autoRead", false),
                speechRate = p.optDouble("speechRate", 0.9).coerceIn(0.5, 1.6),
                selectedVoice = p.optString("selectedVoice", ""),
                pictureSupport = p.optBoolean("pictureSupport", true),
                highContrast = p.optBoolean("highContrast", false),
                reducedMotion = p.optBoolean("reducedMotion", false),
                fontScale = p.optDouble("fontScale", 1.0).coerceIn(0.9, 1.6),
                alternativeInput = p.optBoolean("alternativeInput", false),
                unlockedDomains = unlocked,
                earnedBadges = p.optJSONArray("earnedBadges").toStringList()
            )
        }

        val progressMap = mutableMapOf<String, UnitProgress>()
        root.optJSONArray("unitProgress")?.let { arr ->
            for (i in 0 until arr.length()) {
                val obj = arr.optJSONObject(i) ?: continue
                val unitId = obj.optString("unitId").trim()
                if (unitId.isEmpty()) continue
                progressMap[unitId] = UnitProgress(
                    id = unitId,
                    userId = GUEST_UID,
                    unitId = unitId,
                    masteredTaskIds = obj.optJSONArray("masteredTaskIds").toStringList(),
                    reviewTaskIds = obj.optJSONArray("reviewTaskIds").toStringList(),
                    practiceCount = obj.optLong("practiceCount", 0L),
                    correctCount = obj.optLong("correctCount", 0L),
                    starsEarned = obj.optLong("starsEarned", 0L),
                    everydayMissionDone = obj.optBoolean("everydayMissionDone", false),
                    simplifiedActive = obj.optBoolean("simplifiedActive", false)
                )
            }
        }
        _unitProgress.value = progressMap

        val goals = mutableListOf<LearningGoal>()
        root.optJSONArray("learningGoals")?.let { arr ->
            for (i in 0 until arr.length()) {
                val obj = arr.optJSONObject(i) ?: continue
                val id = obj.optString("id").ifBlank { "goal_$i" }
                goals.add(
                    LearningGoal(
                        id = id,
                        userId = GUEST_UID,
                        title = obj.optString("title", ""),
                        description = obj.optString("description", ""),
                        domainId = obj.optString("domainId", "alltag"),
                        targetUnitId = obj.optString("targetUnitId", ""),
                        targetSessions = obj.optLong("targetSessions", 3L),
                        completedSessions = obj.optLong("completedSessions", 0L),
                        achieved = obj.optBoolean("achieved", false)
                    )
                )
            }
        }
        _learningGoals.value = goals

        val notes = mutableListOf<DevelopmentNote>()
        root.optJSONArray("developmentNotes")?.let { arr ->
            for (i in 0 until arr.length()) {
                val obj = arr.optJSONObject(i) ?: continue
                val id = obj.optString("id").ifBlank { "note_$i" }
                notes.add(
                    DevelopmentNote(
                        id = id,
                        userId = GUEST_UID,
                        title = obj.optString("title", ""),
                        observation = obj.optString("observation", ""),
                        domainId = obj.optString("domainId", "alltag"),
                        supportLevel = obj.optString("supportLevel", SupportLevel.MIT_IMPULS.name),
                        strengthHighlight = obj.optString("strengthHighlight", "")
                    )
                )
            }
        }
        _developmentNotes.value = notes

        val cards = mutableListOf<CommCard>()
        root.optJSONArray("commCards")?.let { arr ->
            for (i in 0 until arr.length()) {
                val obj = arr.optJSONObject(i) ?: continue
                val id = obj.optString("id").ifBlank { "card_$i" }
                cards.add(
                    CommCard(
                        id = id,
                        userId = GUEST_UID,
                        label = obj.optString("label", ""),
                        spokenText = obj.optString("spokenText", ""),
                        category = obj.optString("category", "Eigene Karten"),
                        iconKey = obj.optString("iconKey", "chat")
                    )
                )
            }
        }
        _commCards.value = cards

        val routines = mutableListOf<EverydayRoutine>()
        root.optJSONArray("routines")?.let { arr ->
            for (i in 0 until arr.length()) {
                val obj = arr.optJSONObject(i) ?: continue
                val id = obj.optString("id").ifBlank { "routine_$i" }
                routines.add(
                    EverydayRoutine(
                        id = id,
                        userId = GUEST_UID,
                        title = obj.optString("title", ""),
                        timeOfDay = obj.optString("timeOfDay", "Alltag"),
                        steps = obj.optJSONArray("steps").toStringList(),
                        completedCount = obj.optLong("completedCount", 0L)
                    )
                )
            }
        }
        _routines.value = routines

        root.optJSONObject("safetyCard")?.let { s ->
            _safetyCard.value = SafetyCard(
                id = "main",
                userId = GUEST_UID,
                fullName = s.optString("fullName", ""),
                addressInfo = s.optString("addressInfo", ""),
                contactOneName = s.optString("contactOneName", ""),
                contactOnePhone = s.optString("contactOnePhone", ""),
                contactTwoName = s.optString("contactTwoName", ""),
                contactTwoPhone = s.optString("contactTwoPhone", ""),
                medicalNote = s.optString("medicalNote", ""),
                supportNote = s.optString("supportNote", "")
            )
        }
    }

    private fun List<String>.toJsonArray(): JSONArray {
        val array = JSONArray()
        forEach { array.put(it) }
        return array
    }

    private fun JSONArray?.toStringList(): List<String> {
        if (this == null) return emptyList()
        val result = mutableListOf<String>()
        for (i in 0 until length()) {
            val item = optString(i)
            if (item.isNotEmpty()) result.add(item)
        }
        return result
    }

    private fun sanitizeLearnerName(raw: String?): String {
        val cleaned = raw?.trim().orEmpty().take(60)
        return cleaned.ifEmpty { "Gast" }
    }
}
