package com.example.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.LernWegDataSource
import com.example.data.curriculum.CurriculumRegistry
import com.example.engine.AdaptiveLearningEngine
import com.example.engine.DomainMasteryStats
import com.example.engine.UnitRecommendation
import com.example.model.ALL_DOMAIN_IDS
import com.example.model.AdaptiveSession
import com.example.model.CommCard
import com.example.model.DevelopmentNote
import com.example.model.EverydayRoutine
import com.example.model.LearningGoal
import com.example.model.LearningUnit
import com.example.model.MotivationBadge
import com.example.model.SafetyCard
import com.example.model.SupportLevel
import com.example.model.UnitProgress
import com.example.model.UserProfile
import com.example.ui.theme.AccessibilityUiConfig
import com.google.firebase.firestore.FirebaseFirestoreException
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

data class PracticeCompletionResult(
    val unitTitle: String,
    val totalTasks: Int,
    val firstTryCorrect: Int,
    val starsEarned: Int,
    val newlyEarnedBadges: List<MotivationBadge>,
    val simplifiedNextTime: Boolean,
    val encouragingMessage: String
)

data class LernWegUiState(
    val isLoading: Boolean = true,
    val profile: UserProfile = UserProfile(),
    val unitProgressMap: Map<String, UnitProgress> = emptyMap(),
    val learningGoals: List<LearningGoal> = emptyList(),
    val developmentNotes: List<DevelopmentNote> = emptyList(),
    val customCommCards: List<CommCard> = emptyList(),
    val customRoutines: List<EverydayRoutine> = emptyList(),
    val safetyCard: SafetyCard? = null,
    val domainStats: Map<String, DomainMasteryStats> = emptyMap(),
    val recommendation: UnitRecommendation? = null,
    val accessibilityConfig: AccessibilityUiConfig = AccessibilityUiConfig(),
    val dataError: String? = null
) {
    val unlockedDomains: List<String>
        get() = profile.unlockedDomains.ifEmpty { ALL_DOMAIN_IDS }

    val totalMasteredTasks: Int
        get() = domainStats.values.sumOf { it.masteredTasks }

    val totalAvailableTasks: Int
        get() = domainStats.values.sumOf { it.totalTasks }

    val totalReviewTasks: Int
        get() = domainStats.values.sumOf { it.reviewTasks }

    val completedMissionsCount: Int
        get() = domainStats.values.sumOf { it.completedMissions }
}

class LernWegViewModel(
    private val repository: LernWegDataSource,
    private val uid: String,
    initialDisplayName: String?
) : ViewModel() {

    private val _streamError = MutableStateFlow<String?>(null)

    private val _snackbarMessage = MutableStateFlow<String?>(null)
    val snackbarMessage: StateFlow<String?> = _snackbarMessage.asStateFlow()

    private val _lastPracticeResult = MutableStateFlow<PracticeCompletionResult?>(null)
    val lastPracticeResult: StateFlow<PracticeCompletionResult?> = _lastPracticeResult.asStateFlow()

    private val profileFlow = repository.observeProfile(uid)
        .catch { e ->
            handleStreamException(e, "Profil konnte nicht geladen werden.")
            emit(null)
        }

    private val progressFlow = repository.observeUnitProgress(uid)
        .catch { e ->
            handleStreamException(e, "Lernfortschritt konnte nicht geladen werden.")
            emit(emptyMap())
        }

    private val goalsFlow = repository.observeLearningGoals(uid)
        .catch { e ->
            handleStreamException(e, "Lernziele konnten nicht geladen werden.")
            emit(emptyList())
        }

    private val notesFlow = repository.observeDevelopmentNotes(uid)
        .catch { e ->
            handleStreamException(e, "Dokumentation konnte nicht geladen werden.")
            emit(emptyList())
        }

    private val commCardsFlow = repository.observeCommCards(uid)
        .catch { e ->
            handleStreamException(e, "Kommunikations-Karten konnten nicht geladen werden.")
            emit(emptyList())
        }

    private val routinesFlow = repository.observeRoutines(uid)
        .catch { e ->
            handleStreamException(e, "Routinen konnten nicht geladen werden.")
            emit(emptyList())
        }

    private val safetyCardFlow = repository.observeSafetyCard(uid)
        .catch { e ->
            handleStreamException(e, "Notfall-Karte konnte nicht geladen werden.")
            emit(null)
        }

    private val companionBundleFlow = combine(
        commCardsFlow,
        routinesFlow,
        safetyCardFlow
    ) { cards, routines, safety ->
        Triple(cards, routines, safety)
    }

    val uiState: StateFlow<LernWegUiState> = combine(
        profileFlow,
        progressFlow,
        goalsFlow,
        notesFlow,
        companionBundleFlow
    ) { profile, progressMap, goals, notes, companionBundle ->
        val effectiveProfile = profile ?: UserProfile(userId = uid)
        val unlocked = effectiveProfile.unlockedDomains.ifEmpty { ALL_DOMAIN_IDS }
        val statsMap = CurriculumRegistry.domains.associate { domain ->
            domain.id to AdaptiveLearningEngine.computeDomainStats(domain.id, progressMap)
        }
        val recommendation = AdaptiveLearningEngine.recommendNextUnit(
            unlockedDomains = unlocked,
            progressMap = progressMap,
            activeGoals = goals
        )
        val a11yConfig = AccessibilityUiConfig(
            highContrast = effectiveProfile.highContrast,
            largeButtons = effectiveProfile.largeButtons,
            simpleNavigation = effectiveProfile.simpleNavigation,
            simplifiedLanguage = effectiveProfile.simplifiedLanguage,
            pictureSupport = effectiveProfile.pictureSupport,
            reducedMotion = effectiveProfile.reducedMotion,
            alternativeInput = effectiveProfile.alternativeInput,
            fontScale = effectiveProfile.fontScale.toFloat().coerceIn(0.9f, 1.5f)
        )

        LernWegUiState(
            isLoading = profile == null && _streamError.value == null,
            profile = effectiveProfile,
            unitProgressMap = progressMap,
            learningGoals = goals,
            developmentNotes = notes,
            customCommCards = companionBundle.first,
            customRoutines = companionBundle.second,
            safetyCard = companionBundle.third,
            domainStats = statsMap,
            recommendation = recommendation,
            accessibilityConfig = a11yConfig,
            dataError = _streamError.value
        )
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5_000L),
        initialValue = LernWegUiState(isLoading = true)
    )

    init {
        viewModelScope.launch {
            val result = repository.ensureProfileExists(initialDisplayName)
            result.onFailure {
                _streamError.value = "Dein Lernprofil konnte nicht gestartet werden. Bitte prüfe deine Verbindung."
            }
        }
    }

    private fun handleStreamException(throwable: Throwable, fallbackMessage: String) {
        if (throwable is CancellationException) {
            val firestoreCause = generateSequence(throwable as Throwable?) { it.cause }
                .firstOrNull { it is FirebaseFirestoreException }
            if (firestoreCause != null) {
                _streamError.value = fallbackMessage
                return
            }
            throw throwable
        }
        _streamError.value = fallbackMessage
    }

    fun clearSnackbar() {
        _snackbarMessage.value = null
    }

    fun clearPracticeResult() {
        _lastPracticeResult.value = null
    }

    fun createAdaptiveSession(unit: LearningUnit): AdaptiveSession {
        val state = uiState.value
        val progress = state.unitProgressMap[unit.id]
        return AdaptiveLearningEngine.buildAdaptiveSession(
            unit = unit,
            progress = progress,
            preferSimpleOrder = state.profile.simplifiedLanguage
        )
    }

    fun createSmartReviewSession(): AdaptiveSession {
        val state = uiState.value
        return AdaptiveLearningEngine.buildSmartReviewSession(
            unlockedDomains = state.unlockedDomains,
            progressMap = state.unitProgressMap
        ) ?: AdaptiveLearningEngine.buildConfidenceMixSession(
            unlockedDomains = state.unlockedDomains,
            progressMap = state.unitProgressMap
        )
    }

    fun createConfidenceMixSession(): AdaptiveSession {
        val state = uiState.value
        return AdaptiveLearningEngine.buildConfidenceMixSession(
            unlockedDomains = state.unlockedDomains,
            progressMap = state.unitProgressMap
        )
    }

    fun completePracticeSession(
        session: AdaptiveSession,
        masteredInSession: List<String>,
        neededHelpInSession: List<String>,
        firstTryCorrectCount: Int,
        totalTasksCount: Int
    ) {
        viewModelScope.launch {
            val unit = session.unit
            val currentState = uiState.value
            val currentProfile = currentState.profile

            val starsEarned = when {
                firstTryCorrectCount >= totalTasksCount -> 4
                firstTryCorrectCount >= (totalTasksCount * 0.6f).toInt() -> 3
                else -> 2
            }

            val simplifiedNext = neededHelpInSession.size >= 2
            val projectedTotalStars = currentProfile.totalStars + starsEarned.toLong()
            val newlyEarnedBadges = AdaptiveLearningEngine.evaluateNewlyEarnedBadges(
                projectedTotalStars = projectedTotalStars,
                progressMap = currentState.unitProgressMap,
                completedDomainId = unit.domainId,
                existingBadgeIds = currentProfile.earnedBadges
            )

            val encouragingText = when {
                neededHelpInSession.isEmpty() ->
                    "Klasse gemacht! Du hast alle Aufgaben in Ruhe und sehr sicher gelöst."
                firstTryCorrectCount >= totalTasksCount / 2 ->
                    "Sehr gut drangeblieben! Die Aufgaben mit kurzem Zögern üben wir später ganz entspannt noch einmal."
                else ->
                    "Stark, dass du bis zum Ende geübt hast! Beim nächsten Mal zeigt dir LernWeg automatisch hilfreiche Tipps."
            }

            val isMixed = unit.id == "smart_review_mix" || unit.id == "daily_confidence_mix"
            val result = if (isMixed) {
                val lookup = session.tasks.associate { it.id to it.unitId }
                repository.recordMixedPracticeOutcome(
                    taskUnitLookup = lookup,
                    newlyMasteredTaskIds = masteredInSession,
                    needsReviewTaskIds = neededHelpInSession,
                    correctAnswers = firstTryCorrectCount,
                    starsEarnedThisSession = starsEarned,
                    updatedEarnedBadges = newlyEarnedBadges.map { it.id }
                )
            } else {
                repository.recordPracticeOutcome(
                    unitId = unit.id,
                    domainId = unit.domainId,
                    newlyMasteredTaskIds = masteredInSession,
                    needsReviewTaskIds = neededHelpInSession,
                    correctAnswers = firstTryCorrectCount,
                    starsEarnedThisSession = starsEarned,
                    simplifiedActive = simplifiedNext,
                    updatedEarnedBadges = newlyEarnedBadges.map { it.id },
                    matchingGoals = currentState.learningGoals
                )
            }

            if (result.isSuccess) {
                _lastPracticeResult.value = PracticeCompletionResult(
                    unitTitle = unit.title,
                    totalTasks = totalTasksCount,
                    firstTryCorrect = firstTryCorrectCount,
                    starsEarned = starsEarned,
                    newlyEarnedBadges = newlyEarnedBadges,
                    simplifiedNextTime = simplifiedNext,
                    encouragingMessage = encouragingText
                )
            } else {
                _snackbarMessage.value = "Fortschritt konnte gerade nicht gespeichert werden."
            }
        }
    }

    fun toggleEverydayMission(unitId: String, done: Boolean) {
        viewModelScope.launch {
            val result = repository.setEverydayMissionDone(
                unitId = unitId,
                done = done,
                awardBonusStar = true
            )
            if (result.isSuccess) {
                _snackbarMessage.value = if (done) {
                    "Alltags-Aufgabe erledigt! +2 Lern-Sterne gesammelt."
                } else {
                    "Alltags-Aufgabe wieder geöffnet."
                }
            } else {
                _snackbarMessage.value = "Änderung konnte nicht gespeichert werden."
            }
        }
    }

    fun updateAccessibilitySetting(key: String, value: Any) {
        viewModelScope.launch {
            val result = repository.updateProfileFields(mapOf(key to value))
            if (result.isFailure) {
                _snackbarMessage.value = "Einstellung konnte nicht gespeichert werden."
            }
        }
    }

    fun applyAccessibilityPreset(presetName: String) {
        val fields: Map<String, Any> = when (presetName) {
            "EXTRA_KLAR" -> mapOf(
                "largeButtons" to true,
                "simpleNavigation" to true,
                "simplifiedLanguage" to true,
                "pictureSupport" to true,
                "highContrast" to true,
                "reducedMotion" to true,
                "fontScale" to 1.25,
                "ttsEnabled" to true
            )
            "VORLESEN" -> mapOf(
                "ttsEnabled" to true,
                "autoRead" to true,
                "speechRate" to 0.85,
                "simplifiedLanguage" to true,
                "pictureSupport" to true,
                "largeButtons" to true
            )
            "SCHALTER" -> mapOf(
                "alternativeInput" to true,
                "largeButtons" to true,
                "simpleNavigation" to true,
                "reducedMotion" to true,
                "highContrast" to false
            )
            else -> mapOf(
                "largeButtons" to false,
                "simpleNavigation" to false,
                "simplifiedLanguage" to true,
                "ttsEnabled" to true,
                "autoRead" to false,
                "speechRate" to 0.9,
                "pictureSupport" to true,
                "highContrast" to false,
                "reducedMotion" to false,
                "fontScale" to 1.0,
                "alternativeInput" to false
            )
        }
        viewModelScope.launch {
            val result = repository.updateProfileFields(fields)
            _snackbarMessage.value = if (result.isSuccess) {
                "Unterstützungs-Profil wurde direkt übernommen."
            } else {
                "Profil konnte nicht gespeichert werden."
            }
        }
    }

    fun updateLearnerName(newName: String) {
        viewModelScope.launch {
            val clean = newName.trim()
            if (clean.isEmpty()) {
                _snackbarMessage.value = "Bitte einen Namen eingeben."
                return@launch
            }
            val result = repository.updateProfileFields(mapOf("learnerName" to clean))
            _snackbarMessage.value = if (result.isSuccess) {
                "Name gespeichert."
            } else {
                "Name konnte nicht gespeichert werden."
            }
        }
    }

    fun updateCaregiverPin(newPin: String) {
        viewModelScope.launch {
            val clean = newPin.trim()
            if (clean.length !in 4..8 || !clean.all { it.isDigit() }) {
                _snackbarMessage.value = "Bitte 4 bis 8 Ziffern für die PIN eingeben."
                return@launch
            }
            val result = repository.updateProfileFields(mapOf("caregiverPin" to clean))
            _snackbarMessage.value = if (result.isSuccess) {
                "Betreuer-PIN wurde aktualisiert."
            } else {
                "PIN konnte nicht geändert werden."
            }
        }
    }

    fun toggleDomainUnlocked(domainId: String) {
        viewModelScope.launch {
            val current = uiState.value.unlockedDomains.toMutableList()
            if (domainId in current) {
                if (current.size <= 1) {
                    _snackbarMessage.value = "Mindestens ein Lernbereich muss freigeschaltet bleiben."
                    return@launch
                }
                current.remove(domainId)
            } else {
                current.add(domainId)
            }
            val result = repository.updateProfileFields(mapOf("unlockedDomains" to current))
            if (result.isFailure) {
                _snackbarMessage.value = "Freischaltung konnte nicht gespeichert werden."
            }
        }
    }

    fun createLearningGoal(
        title: String,
        description: String,
        domainId: String,
        targetUnitId: String,
        targetSessions: Int
    ) {
        viewModelScope.launch {
            val result = repository.createLearningGoal(
                title = title,
                description = description,
                domainId = domainId,
                targetUnitId = targetUnitId,
                targetSessions = targetSessions
            )
            _snackbarMessage.value = if (result.isSuccess) {
                "Persönliches Lernziel gespeichert."
            } else {
                result.exceptionOrNull()?.message ?: "Lernziel konnte nicht gespeichert werden."
            }
        }
    }

    fun toggleGoalAchieved(goal: LearningGoal, achieved: Boolean) {
        viewModelScope.launch {
            val result = repository.toggleGoalAchieved(goal, achieved)
            if (result.isFailure) {
                _snackbarMessage.value = "Lernziel konnte nicht aktualisiert werden."
            }
        }
    }

    fun deleteLearningGoal(goalId: String) {
        viewModelScope.launch {
            val result = repository.deleteLearningGoal(goalId)
            _snackbarMessage.value = if (result.isSuccess) {
                "Lernziel entfernt."
            } else {
                "Lernziel konnte nicht gelöscht werden."
            }
        }
    }

    fun createDevelopmentNote(
        title: String,
        observation: String,
        domainId: String,
        supportLevel: SupportLevel,
        strengthHighlight: String
    ) {
        viewModelScope.launch {
            val result = repository.createDevelopmentNote(
                title = title,
                observation = observation,
                domainId = domainId,
                supportLevel = supportLevel,
                strengthHighlight = strengthHighlight
            )
            _snackbarMessage.value = if (result.isSuccess) {
                "Entwicklungs-Eintrag gespeichert."
            } else {
                result.exceptionOrNull()?.message ?: "Eintrag konnte nicht gespeichert werden."
            }
        }
    }

    fun deleteDevelopmentNote(noteId: String) {
        viewModelScope.launch {
            val result = repository.deleteDevelopmentNote(noteId)
            _snackbarMessage.value = if (result.isSuccess) {
                "Dokumentations-Eintrag gelöscht."
            } else {
                "Eintrag konnte nicht gelöscht werden."
            }
        }
    }

    // --- EVERYDAY COMPANION ACTIONS (AAC, ROUTINES, SAFETY CARD, LABS) ---

    fun createCommCard(label: String, spokenText: String, category: String, iconKey: String) {
        viewModelScope.launch {
            val result = repository.createCommCard(label, spokenText, category, iconKey)
            _snackbarMessage.value = if (result.isSuccess) {
                "Eigene Sprach-Karte gespeichert."
            } else {
                result.exceptionOrNull()?.message ?: "Karte konnte nicht gespeichert werden."
            }
        }
    }

    fun deleteCommCard(cardId: String) {
        viewModelScope.launch {
            val result = repository.deleteCommCard(cardId)
            _snackbarMessage.value = if (result.isSuccess) {
                "Sprach-Karte entfernt."
            } else {
                "Karte konnte nicht gelöscht werden."
            }
        }
    }

    fun createRoutine(title: String, timeOfDay: String, steps: List<String>) {
        viewModelScope.launch {
            val result = repository.createRoutine(title, timeOfDay, steps)
            _snackbarMessage.value = if (result.isSuccess) {
                "Neue Alltags-Routine gespeichert."
            } else {
                result.exceptionOrNull()?.message ?: "Routine konnte nicht gespeichert werden."
            }
        }
    }

    fun completeCustomRoutine(routine: EverydayRoutine) {
        viewModelScope.launch {
            val result = repository.completeCustomRoutine(routine)
            _snackbarMessage.value = if (result.isSuccess) {
                "Routine abgeschlossen! +2 Lern-Sterne gesammelt."
            } else {
                "Routine konnte nicht aktualisiert werden."
            }
        }
    }

    fun completeTemplateRoutine(title: String) {
        viewModelScope.launch {
            repository.awardCompanionStars(2)
            _snackbarMessage.value = "„$title“ geschafft! +2 Lern-Sterne."
        }
    }

    fun deleteRoutine(routineId: String) {
        viewModelScope.launch {
            val result = repository.deleteRoutine(routineId)
            _snackbarMessage.value = if (result.isSuccess) {
                "Routine entfernt."
            } else {
                "Routine konnte nicht gelöscht werden."
            }
        }
    }

    fun saveSafetyCard(
        fullName: String,
        addressInfo: String,
        contactOneName: String,
        contactOnePhone: String,
        contactTwoName: String,
        contactTwoPhone: String,
        medicalNote: String,
        supportNote: String
    ) {
        viewModelScope.launch {
            val result = repository.saveSafetyCard(
                fullName = fullName,
                addressInfo = addressInfo,
                contactOneName = contactOneName,
                contactOnePhone = contactOnePhone,
                contactTwoName = contactTwoName,
                contactTwoPhone = contactTwoPhone,
                medicalNote = medicalNote,
                supportNote = supportNote
            )
            _snackbarMessage.value = if (result.isSuccess) {
                "Persönliche Notfall-Karte sicher gespeichert."
            } else {
                "Notfall-Karte konnte nicht gespeichert werden."
            }
        }
    }

    fun awardLabStars(stars: Int, message: String) {
        viewModelScope.launch {
            repository.awardCompanionStars(stars)
            _snackbarMessage.value = message
        }
    }

    fun unlockAllDomains() {
        viewModelScope.launch {
            val result = repository.updateProfileFields(mapOf("unlockedDomains" to ALL_DOMAIN_IDS))
            if (result.isSuccess) {
                _snackbarMessage.value = "Alle 10 Lernbereiche sind jetzt freigeschaltet."
            }
        }
    }
}
