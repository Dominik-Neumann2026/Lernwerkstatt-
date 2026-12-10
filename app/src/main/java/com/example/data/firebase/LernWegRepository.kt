package com.example.data.firebase

import android.content.Context
import com.example.R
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
import com.google.firebase.Firebase
import com.google.firebase.FirebaseApp
import com.google.firebase.auth.auth
import com.google.firebase.firestore.DocumentSnapshot
import com.google.firebase.firestore.FieldValue
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.Query
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.channels.awaitClose
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.callbackFlow
import kotlinx.coroutines.tasks.await

class LernWegRepository(
    private val firestore: FirebaseFirestore
) : LernWegDataSource {

    companion object {
        fun createFirestore(context: Context): FirebaseFirestore {
            val databaseId = context.getString(R.string.firestore_database_id)
            return FirebaseFirestore.getInstance(FirebaseApp.getInstance(), databaseId)
        }
    }

    private fun requireUserId(): String =
        Firebase.auth.currentUser?.uid
            ?: throw IllegalStateException("Nicht angemeldet. Bitte zuerst anmelden.")

    private fun userDocRef(uid: String) =
        firestore.collection("users").document(uid)

    private fun unitProgressCollection(uid: String) =
        userDocRef(uid).collection("unitProgress")

    private fun goalsCollection(uid: String) =
        userDocRef(uid).collection("learningGoals")

    private fun notesCollection(uid: String) =
        userDocRef(uid).collection("developmentNotes")

    private fun commCardsCollection(uid: String) =
        userDocRef(uid).collection("commCards")

    private fun routinesCollection(uid: String) =
        userDocRef(uid).collection("routines")

    private fun safetyCardsCollection(uid: String) =
        userDocRef(uid).collection("safetyCards")

    override fun observeProfile(uid: String): Flow<UserProfile?> = callbackFlow {
        val docRef = userDocRef(uid)
        val listener = docRef.addSnapshotListener { snapshot, error ->
            if (error != null) {
                handleFirestoreError(error, OperationType.GET, "users/$uid")
                close(error)
                return@addSnapshotListener
            }
            val profile = if (snapshot != null && snapshot.exists()) {
                snapshot.toObject(
                    UserProfile::class.java,
                    DocumentSnapshot.ServerTimestampBehavior.ESTIMATE
                )
            } else {
                null
            }
            trySend(profile)
        }
        awaitClose { listener.remove() }
    }

    override fun observeUnitProgress(uid: String): Flow<Map<String, UnitProgress>> = callbackFlow {
        val listener = unitProgressCollection(uid).addSnapshotListener { snapshot, error ->
            if (error != null) {
                handleFirestoreError(error, OperationType.LIST, "users/$uid/unitProgress")
                close(error)
                return@addSnapshotListener
            }
            val map = snapshot?.documents.orEmpty()
                .mapNotNull { doc ->
                    doc.toObject(
                        UnitProgress::class.java,
                        DocumentSnapshot.ServerTimestampBehavior.ESTIMATE
                    )
                }
                .associateBy { it.unitId.ifEmpty { it.id } }
            trySend(map)
        }
        awaitClose { listener.remove() }
    }

    override fun observeLearningGoals(uid: String): Flow<List<LearningGoal>> = callbackFlow {
        val listener = goalsCollection(uid)
            .orderBy("createdAt", Query.Direction.DESCENDING)
            .addSnapshotListener { snapshot, error ->
                if (error != null) {
                    handleFirestoreError(error, OperationType.LIST, "users/$uid/learningGoals")
                    close(error)
                    return@addSnapshotListener
                }
                val list = snapshot?.documents.orEmpty().mapNotNull { doc ->
                    doc.toObject(
                        LearningGoal::class.java,
                        DocumentSnapshot.ServerTimestampBehavior.ESTIMATE
                    )
                }
                trySend(list)
            }
        awaitClose { listener.remove() }
    }

    override fun observeDevelopmentNotes(uid: String): Flow<List<DevelopmentNote>> = callbackFlow {
        val listener = notesCollection(uid)
            .orderBy("createdAt", Query.Direction.DESCENDING)
            .addSnapshotListener { snapshot, error ->
                if (error != null) {
                    handleFirestoreError(error, OperationType.LIST, "users/$uid/developmentNotes")
                    close(error)
                    return@addSnapshotListener
                }
                val list = snapshot?.documents.orEmpty().mapNotNull { doc ->
                    doc.toObject(
                        DevelopmentNote::class.java,
                        DocumentSnapshot.ServerTimestampBehavior.ESTIMATE
                    )
                }
                trySend(list)
            }
        awaitClose { listener.remove() }
    }

    override suspend fun ensureProfileExists(defaultDisplayName: String?): Result<Unit> {
        val uid = try {
            requireUserId()
        } catch (e: Exception) {
            return Result.failure(e)
        }
        val path = "users/$uid"
        return try {
            val docRef = userDocRef(uid)
            val snapshot = docRef.get().await()
            if (!snapshot.exists()) {
                val safeName = sanitizeLearnerName(defaultDisplayName)
                val data = mapOf(
                    "userId" to uid,
                    "learnerName" to safeName,
                    "totalStars" to 0L,
                    "completedSessions" to 0L,
                    "caregiverPin" to "2468",
                    "largeButtons" to false,
                    "simpleNavigation" to false,
                    "simplifiedLanguage" to true,
                    "ttsEnabled" to true,
                    "autoRead" to false,
                    "speechRate" to 0.9,
                    "selectedVoice" to "",
                    "pictureSupport" to true,
                    "highContrast" to false,
                    "reducedMotion" to false,
                    "fontScale" to 1.0,
                    "alternativeInput" to false,
                    "unlockedDomains" to ALL_DOMAIN_IDS,
                    "earnedBadges" to emptyList<String>(),
                    "createdAt" to FieldValue.serverTimestamp(),
                    "updatedAt" to FieldValue.serverTimestamp()
                )
                docRef.set(data).await()
            }
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.CREATE, path)
            Result.failure(e)
        }
    }

    override suspend fun updateProfileFields(fields: Map<String, Any>): Result<Unit> {
        val uid = try {
            requireUserId()
        } catch (e: Exception) {
            return Result.failure(e)
        }
        val path = "users/$uid"
        return try {
            val sanitized = mutableMapOf<String, Any>()
            fields.forEach { (key, value) ->
                when (key) {
                    "learnerName" -> sanitized[key] = sanitizeLearnerName(value as? String)
                    "caregiverPin" -> {
                        val pin = (value as? String)?.trim().orEmpty()
                        require(pin.length in 4..8 && pin.all { it.isDigit() }) {
                            "PIN muss aus 4 bis 8 Ziffern bestehen."
                        }
                        sanitized[key] = pin
                    }
                    "speechRate" -> {
                        val rate = (value as? Number)?.toDouble() ?: 0.9
                        sanitized[key] = rate.coerceIn(0.5, 1.6)
                    }
                    "fontScale" -> {
                        val scale = (value as? Number)?.toDouble() ?: 1.0
                        sanitized[key] = scale.coerceIn(0.9, 1.6)
                    }
                    "selectedVoice" -> {
                        sanitized[key] = ((value as? String) ?: "").take(120)
                    }
                    "unlockedDomains" -> {
                        @Suppress("UNCHECKED_CAST")
                        val rawList = (value as? List<String>).orEmpty()
                            .filter { it in ALL_DOMAIN_IDS }
                            .distinct()
                            .take(16)
                        sanitized[key] = rawList
                    }
                    "earnedBadges" -> {
                        @Suppress("UNCHECKED_CAST")
                        val rawBadges = (value as? List<String>).orEmpty()
                            .distinct()
                            .take(50)
                        sanitized[key] = rawBadges
                    }
                    "totalStars", "completedSessions" -> {
                        val count = ((value as? Number)?.toLong() ?: 0L).coerceIn(0L, 100000L)
                        sanitized[key] = count
                    }
                    "largeButtons", "simpleNavigation", "simplifiedLanguage",
                    "ttsEnabled", "autoRead", "pictureSupport", "highContrast",
                    "reducedMotion", "alternativeInput" -> {
                        sanitized[key] = (value as? Boolean) ?: false
                    }
                }
            }
            if (sanitized.isEmpty()) return Result.success(Unit)
            sanitized["updatedAt"] = FieldValue.serverTimestamp()
            userDocRef(uid).update(sanitized).await()
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.UPDATE, path)
            Result.failure(e)
        }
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
    ): Result<Unit> {
        val uid = try {
            requireUserId()
        } catch (e: Exception) {
            return Result.failure(e)
        }
        val safeUnitId = unitId.trim().take(60)
        val unitPath = "users/$uid/unitProgress/$safeUnitId"
        return try {
            val unitRef = unitProgressCollection(uid).document(safeUnitId)
            val existingUnitSnap = unitRef.get().await()

            if (!existingUnitSnap.exists()) {
                val reviewSet = needsReviewTaskIds.distinct().take(50)
                val masteredSet = newlyMasteredTaskIds
                    .filterNot { it in reviewSet }
                    .distinct()
                    .take(50)
                val data = mapOf(
                    "userId" to uid,
                    "unitId" to safeUnitId,
                    "masteredTaskIds" to masteredSet,
                    "reviewTaskIds" to reviewSet,
                    "practiceCount" to 1L,
                    "correctCount" to correctAnswers.toLong().coerceIn(0L, 100000L),
                    "starsEarned" to starsEarnedThisSession.toLong().coerceIn(0L, 1000L),
                    "everydayMissionDone" to false,
                    "simplifiedActive" to simplifiedActive,
                    "createdAt" to FieldValue.serverTimestamp(),
                    "updatedAt" to FieldValue.serverTimestamp()
                )
                unitRef.set(data).await()
            } else {
                val existing = existingUnitSnap.toObject(
                    UnitProgress::class.java,
                    DocumentSnapshot.ServerTimestampBehavior.ESTIMATE
                ) ?: UnitProgress(userId = uid, unitId = safeUnitId)

                val mergedMastered = (existing.masteredTaskIds + newlyMasteredTaskIds)
                    .filterNot { it in needsReviewTaskIds }
                    .distinct()
                    .take(50)
                val mergedReview = ((existing.reviewTaskIds - newlyMasteredTaskIds.toSet()) + needsReviewTaskIds)
                    .distinct()
                    .take(50)

                val updateMap = mapOf(
                    "masteredTaskIds" to mergedMastered,
                    "reviewTaskIds" to mergedReview,
                    "practiceCount" to (existing.practiceCount + 1L).coerceAtMost(100000L),
                    "correctCount" to (existing.correctCount + correctAnswers.toLong()).coerceIn(0L, 100000L),
                    "starsEarned" to (existing.starsEarned + starsEarnedThisSession.toLong()).coerceIn(0L, 1000L),
                    "simplifiedActive" to simplifiedActive,
                    "updatedAt" to FieldValue.serverTimestamp()
                )
                unitRef.update(updateMap).await()
            }

            // Update profile totals & earned badges
            val profileSnap = userDocRef(uid).get().await()
            val currentProfile = profileSnap.toObject(
                UserProfile::class.java,
                DocumentSnapshot.ServerTimestampBehavior.ESTIMATE
            )
            if (currentProfile != null) {
                val nextStars = (currentProfile.totalStars + starsEarnedThisSession.toLong()).coerceIn(0L, 100000L)
                val nextSessions = (currentProfile.completedSessions + 1L).coerceIn(0L, 100000L)
                val mergedBadges = (currentProfile.earnedBadges + updatedEarnedBadges)
                    .distinct()
                    .take(40)
                userDocRef(uid).update(
                    mapOf(
                        "totalStars" to nextStars,
                        "completedSessions" to nextSessions,
                        "earnedBadges" to mergedBadges,
                        "updatedAt" to FieldValue.serverTimestamp()
                    )
                ).await()
            }

            // Gently advance matching personal learning goals
            matchingGoals
                .filter { !it.achieved && (it.targetUnitId == safeUnitId || (it.targetUnitId.isEmpty() && it.domainId == domainId)) }
                .forEach { goal ->
                    val nextCompleted = (goal.completedSessions + 1L).coerceAtMost(goal.targetSessions.coerceIn(1L, 100L))
                    val nowAchieved = nextCompleted >= goal.targetSessions
                    goalsCollection(uid).document(goal.id).update(
                        mapOf(
                            "completedSessions" to nextCompleted,
                            "achieved" to nowAchieved,
                            "updatedAt" to FieldValue.serverTimestamp()
                        )
                    ).await()
                }

            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.WRITE, unitPath)
            Result.failure(e)
        }
    }

    override suspend fun setEverydayMissionDone(
        unitId: String,
        done: Boolean,
        awardBonusStar: Boolean
    ): Result<Unit> {
        val uid = try {
            requireUserId()
        } catch (e: Exception) {
            return Result.failure(e)
        }
        val safeUnitId = unitId.trim().take(60)
        val unitPath = "users/$uid/unitProgress/$safeUnitId"
        return try {
            val unitRef = unitProgressCollection(uid).document(safeUnitId)
            val snap = unitRef.get().await()
            if (!snap.exists()) {
                val bonus = if (done && awardBonusStar) 2L else 0L
                val data = mapOf(
                    "userId" to uid,
                    "unitId" to safeUnitId,
                    "masteredTaskIds" to emptyList<String>(),
                    "reviewTaskIds" to emptyList<String>(),
                    "practiceCount" to 0L,
                    "correctCount" to 0L,
                    "starsEarned" to bonus,
                    "everydayMissionDone" to done,
                    "simplifiedActive" to false,
                    "createdAt" to FieldValue.serverTimestamp(),
                    "updatedAt" to FieldValue.serverTimestamp()
                )
                unitRef.set(data).await()
                if (bonus > 0L) {
                    incrementProfileStars(uid, bonus)
                }
            } else {
                val existing = snap.toObject(
                    UnitProgress::class.java,
                    DocumentSnapshot.ServerTimestampBehavior.ESTIMATE
                ) ?: UnitProgress(userId = uid, unitId = safeUnitId)
                val shouldAward = done && !existing.everydayMissionDone && awardBonusStar
                val bonus = if (shouldAward) 2L else 0L
                unitRef.update(
                    mapOf(
                        "everydayMissionDone" to done,
                        "starsEarned" to (existing.starsEarned + bonus).coerceIn(0L, 1000L),
                        "updatedAt" to FieldValue.serverTimestamp()
                    )
                ).await()
                if (bonus > 0L) {
                    incrementProfileStars(uid, bonus)
                }
            }
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.WRITE, unitPath)
            Result.failure(e)
        }
    }

    private suspend fun incrementProfileStars(uid: String, bonus: Long) {
        val profileSnap = userDocRef(uid).get().await()
        val current = profileSnap.toObject(
            UserProfile::class.java,
            DocumentSnapshot.ServerTimestampBehavior.ESTIMATE
        ) ?: return
        userDocRef(uid).update(
            mapOf(
                "totalStars" to (current.totalStars + bonus).coerceIn(0L, 100000L),
                "updatedAt" to FieldValue.serverTimestamp()
            )
        ).await()
    }

    override suspend fun createLearningGoal(
        title: String,
        description: String,
        domainId: String,
        targetUnitId: String,
        targetSessions: Int
    ): Result<Unit> {
        val uid = try {
            requireUserId()
        } catch (e: Exception) {
            return Result.failure(e)
        }
        val cleanTitle = title.trim().take(120)
        if (cleanTitle.isEmpty()) {
            return Result.failure(IllegalArgumentException("Bitte gib einen Ziel-Titel ein."))
        }
        val docRef = goalsCollection(uid).document()
        val path = "users/$uid/learningGoals/${docRef.id}"
        return try {
            val safeDomain = if (domainId in ALL_DOMAIN_IDS) domainId else "alltag"
            val data = mapOf(
                "userId" to uid,
                "title" to cleanTitle,
                "description" to description.trim().take(400),
                "domainId" to safeDomain,
                "targetUnitId" to targetUnitId.trim().take(60),
                "targetSessions" to targetSessions.toLong().coerceIn(1L, 100L),
                "completedSessions" to 0L,
                "achieved" to false,
                "createdAt" to FieldValue.serverTimestamp(),
                "updatedAt" to FieldValue.serverTimestamp()
            )
            docRef.set(data).await()
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.CREATE, path)
            Result.failure(e)
        }
    }

    override suspend fun toggleGoalAchieved(goal: LearningGoal, achieved: Boolean): Result<Unit> {
        val uid = try {
            requireUserId()
        } catch (e: Exception) {
            return Result.failure(e)
        }
        val path = "users/$uid/learningGoals/${goal.id}"
        return try {
            val completed = if (achieved) {
                goal.targetSessions.coerceIn(1L, 100L)
            } else {
                goal.completedSessions.coerceIn(0L, (goal.targetSessions - 1L).coerceAtLeast(0L))
            }
            goalsCollection(uid).document(goal.id).update(
                mapOf(
                    "completedSessions" to completed,
                    "achieved" to achieved,
                    "updatedAt" to FieldValue.serverTimestamp()
                )
            ).await()
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.UPDATE, path)
            Result.failure(e)
        }
    }

    override suspend fun deleteLearningGoal(goalId: String): Result<Unit> {
        val uid = try {
            requireUserId()
        } catch (e: Exception) {
            return Result.failure(e)
        }
        val path = "users/$uid/learningGoals/$goalId"
        return try {
            goalsCollection(uid).document(goalId).delete().await()
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.DELETE, path)
            Result.failure(e)
        }
    }

    override suspend fun createDevelopmentNote(
        title: String,
        observation: String,
        domainId: String,
        supportLevel: SupportLevel,
        strengthHighlight: String
    ): Result<Unit> {
        val uid = try {
            requireUserId()
        } catch (e: Exception) {
            return Result.failure(e)
        }
        val cleanTitle = title.trim().take(120)
        val cleanObservation = observation.trim().take(2000)
        if (cleanTitle.isEmpty() || cleanObservation.isEmpty()) {
            return Result.failure(IllegalArgumentException("Bitte Titel und Beobachtung ausfüllen."))
        }
        val docRef = notesCollection(uid).document()
        val path = "users/$uid/developmentNotes/${docRef.id}"
        return try {
            val safeDomain = if (domainId in ALL_DOMAIN_IDS) domainId else "alltag"
            val data = mapOf(
                "userId" to uid,
                "title" to cleanTitle,
                "observation" to cleanObservation,
                "domainId" to safeDomain,
                "supportLevel" to supportLevel.name,
                "strengthHighlight" to strengthHighlight.trim().take(400),
                "createdAt" to FieldValue.serverTimestamp(),
                "updatedAt" to FieldValue.serverTimestamp()
            )
            docRef.set(data).await()
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.CREATE, path)
            Result.failure(e)
        }
    }

    override suspend fun deleteDevelopmentNote(noteId: String): Result<Unit> {
        val uid = try {
            requireUserId()
        } catch (e: Exception) {
            return Result.failure(e)
        }
        val path = "users/$uid/developmentNotes/$noteId"
        return try {
            notesCollection(uid).document(noteId).delete().await()
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.DELETE, path)
            Result.failure(e)
        }
    }

    // --- AAC COMMUNICATION CARDS ---

    override fun observeCommCards(uid: String): Flow<List<CommCard>> = callbackFlow {
        val listener = commCardsCollection(uid)
            .orderBy("createdAt", Query.Direction.DESCENDING)
            .addSnapshotListener { snapshot, error ->
                if (error != null) {
                    handleFirestoreError(error, OperationType.LIST, "users/$uid/commCards")
                    close(error)
                    return@addSnapshotListener
                }
                val list = snapshot?.documents.orEmpty().mapNotNull { doc ->
                    doc.toObject(
                        CommCard::class.java,
                        DocumentSnapshot.ServerTimestampBehavior.ESTIMATE
                    )
                }
                trySend(list)
            }
        awaitClose { listener.remove() }
    }

    override suspend fun createCommCard(
        label: String,
        spokenText: String,
        category: String,
        iconKey: String
    ): Result<Unit> {
        val uid = try {
            requireUserId()
        } catch (e: Exception) {
            return Result.failure(e)
        }
        val cleanLabel = label.trim().take(60)
        val cleanSpoken = spokenText.trim().take(240).ifEmpty { cleanLabel }
        if (cleanLabel.isEmpty()) {
            return Result.failure(IllegalArgumentException("Bitte einen kurzen Kartentitel eingeben."))
        }
        val docRef = commCardsCollection(uid).document()
        val path = "users/$uid/commCards/${docRef.id}"
        return try {
            val data = mapOf(
                "userId" to uid,
                "label" to cleanLabel,
                "spokenText" to cleanSpoken,
                "category" to category.trim().take(40).ifEmpty { "Eigene Karten" },
                "iconKey" to iconKey.trim().take(40).ifEmpty { "chat" },
                "createdAt" to FieldValue.serverTimestamp(),
                "updatedAt" to FieldValue.serverTimestamp()
            )
            docRef.set(data).await()
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.CREATE, path)
            Result.failure(e)
        }
    }

    override suspend fun deleteCommCard(cardId: String): Result<Unit> {
        val uid = try {
            requireUserId()
        } catch (e: Exception) {
            return Result.failure(e)
        }
        val path = "users/$uid/commCards/$cardId"
        return try {
            commCardsCollection(uid).document(cardId).delete().await()
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.DELETE, path)
            Result.failure(e)
        }
    }

    // --- GUIDED EVERYDAY ROUTINES ---

    override fun observeRoutines(uid: String): Flow<List<EverydayRoutine>> = callbackFlow {
        val listener = routinesCollection(uid)
            .orderBy("createdAt", Query.Direction.DESCENDING)
            .addSnapshotListener { snapshot, error ->
                if (error != null) {
                    handleFirestoreError(error, OperationType.LIST, "users/$uid/routines")
                    close(error)
                    return@addSnapshotListener
                }
                val list = snapshot?.documents.orEmpty().mapNotNull { doc ->
                    doc.toObject(
                        EverydayRoutine::class.java,
                        DocumentSnapshot.ServerTimestampBehavior.ESTIMATE
                    )
                }
                trySend(list)
            }
        awaitClose { listener.remove() }
    }

    override suspend fun createRoutine(
        title: String,
        timeOfDay: String,
        steps: List<String>
    ): Result<Unit> {
        val uid = try {
            requireUserId()
        } catch (e: Exception) {
            return Result.failure(e)
        }
        val cleanTitle = title.trim().take(100)
        val cleanSteps = steps.map { it.trim().take(160) }.filter { it.isNotEmpty() }.take(20)
        if (cleanTitle.isEmpty() || cleanSteps.isEmpty()) {
            return Result.failure(IllegalArgumentException("Bitte Titel und mindestens einen Schritt angeben."))
        }
        val docRef = routinesCollection(uid).document()
        val path = "users/$uid/routines/${docRef.id}"
        return try {
            val data = mapOf(
                "userId" to uid,
                "title" to cleanTitle,
                "timeOfDay" to timeOfDay.trim().take(40).ifEmpty { "Alltag" },
                "steps" to cleanSteps,
                "completedCount" to 0L,
                "createdAt" to FieldValue.serverTimestamp(),
                "updatedAt" to FieldValue.serverTimestamp()
            )
            docRef.set(data).await()
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.CREATE, path)
            Result.failure(e)
        }
    }

    override suspend fun completeCustomRoutine(routine: EverydayRoutine): Result<Unit> {
        val uid = try {
            requireUserId()
        } catch (e: Exception) {
            return Result.failure(e)
        }
        val path = "users/$uid/routines/${routine.id}"
        return try {
            routinesCollection(uid).document(routine.id).update(
                mapOf(
                    "completedCount" to (routine.completedCount + 1L).coerceAtMost(10000L),
                    "updatedAt" to FieldValue.serverTimestamp()
                )
            ).await()
            incrementProfileStars(uid, 2L)
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.UPDATE, path)
            Result.failure(e)
        }
    }

    override suspend fun deleteRoutine(routineId: String): Result<Unit> {
        val uid = try {
            requireUserId()
        } catch (e: Exception) {
            return Result.failure(e)
        }
        val path = "users/$uid/routines/$routineId"
        return try {
            routinesCollection(uid).document(routineId).delete().await()
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.DELETE, path)
            Result.failure(e)
        }
    }

    // --- PERSONAL SAFETY & EMERGENCY CARD ---

    override fun observeSafetyCard(uid: String): Flow<SafetyCard?> = callbackFlow {
        val docRef = safetyCardsCollection(uid).document("main")
        val listener = docRef.addSnapshotListener { snapshot, error ->
            if (error != null) {
                handleFirestoreError(error, OperationType.GET, "users/$uid/safetyCards/main")
                close(error)
                return@addSnapshotListener
            }
            val card = if (snapshot != null && snapshot.exists()) {
                snapshot.toObject(
                    SafetyCard::class.java,
                    DocumentSnapshot.ServerTimestampBehavior.ESTIMATE
                )
            } else {
                null
            }
            trySend(card)
        }
        awaitClose { listener.remove() }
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
    ): Result<Unit> {
        val uid = try {
            requireUserId()
        } catch (e: Exception) {
            return Result.failure(e)
        }
        val docRef = safetyCardsCollection(uid).document("main")
        val path = "users/$uid/safetyCards/main"
        return try {
            val snap = docRef.get().await()
            val updateFields = mapOf(
                "fullName" to fullName.trim().take(80),
                "addressInfo" to addressInfo.trim().take(200),
                "contactOneName" to contactOneName.trim().take(80),
                "contactOnePhone" to contactOnePhone.trim().take(40),
                "contactTwoName" to contactTwoName.trim().take(80),
                "contactTwoPhone" to contactTwoPhone.trim().take(40),
                "medicalNote" to medicalNote.trim().take(500),
                "supportNote" to supportNote.trim().take(500),
                "updatedAt" to FieldValue.serverTimestamp()
            )
            if (!snap.exists()) {
                val createData = updateFields + mapOf(
                    "userId" to uid,
                    "createdAt" to FieldValue.serverTimestamp()
                )
                docRef.set(createData).await()
            } else {
                docRef.update(updateFields).await()
            }
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.WRITE, path)
            Result.failure(e)
        }
    }

    override suspend fun awardCompanionStars(stars: Int): Result<Unit> {
        val uid = try {
            requireUserId()
        } catch (e: Exception) {
            return Result.failure(e)
        }
        return try {
            incrementProfileStars(uid, stars.toLong().coerceIn(1L, 10L))
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.UPDATE, "users/$uid")
            Result.failure(e)
        }
    }

    override suspend fun recordMixedPracticeOutcome(
        taskUnitLookup: Map<String, String>,
        newlyMasteredTaskIds: List<String>,
        needsReviewTaskIds: List<String>,
        correctAnswers: Int,
        starsEarnedThisSession: Int,
        updatedEarnedBadges: List<String>
    ): Result<Unit> {
        val uid = try {
            requireUserId()
        } catch (e: Exception) {
            return Result.failure(e)
        }
        val path = "users/$uid/unitProgress"
        return try {
            val allInvolvedUnitIds = (newlyMasteredTaskIds + needsReviewTaskIds)
                .mapNotNull { taskUnitLookup[it] }
                .distinct()

            allInvolvedUnitIds.forEach { realUnitId ->
                val unitMastered = newlyMasteredTaskIds.filter { taskUnitLookup[it] == realUnitId }
                val unitReview = needsReviewTaskIds.filter { taskUnitLookup[it] == realUnitId }
                val unitRef = unitProgressCollection(uid).document(realUnitId)
                val snap = unitRef.get().await()
                if (!snap.exists()) {
                    val cleanReview = unitReview.distinct().take(50)
                    val cleanMastered = unitMastered.filterNot { it in cleanReview }.distinct().take(50)
                    unitRef.set(
                        mapOf(
                            "userId" to uid,
                            "unitId" to realUnitId,
                            "masteredTaskIds" to cleanMastered,
                            "reviewTaskIds" to cleanReview,
                            "practiceCount" to 1L,
                            "correctCount" to cleanMastered.size.toLong(),
                            "starsEarned" to 1L,
                            "everydayMissionDone" to false,
                            "simplifiedActive" to (cleanReview.size >= 2),
                            "createdAt" to FieldValue.serverTimestamp(),
                            "updatedAt" to FieldValue.serverTimestamp()
                        )
                    ).await()
                } else {
                    val existing = snap.toObject(
                        UnitProgress::class.java,
                        DocumentSnapshot.ServerTimestampBehavior.ESTIMATE
                    ) ?: UnitProgress(userId = uid, unitId = realUnitId)
                    val mergedMastered = (existing.masteredTaskIds + unitMastered)
                        .filterNot { it in unitReview }
                        .distinct()
                        .take(50)
                    val mergedReview = ((existing.reviewTaskIds - unitMastered.toSet()) + unitReview)
                        .distinct()
                        .take(50)
                    unitRef.update(
                        mapOf(
                            "masteredTaskIds" to mergedMastered,
                            "reviewTaskIds" to mergedReview,
                            "practiceCount" to (existing.practiceCount + 1L).coerceAtMost(100000L),
                            "correctCount" to (existing.correctCount + unitMastered.size.toLong()).coerceAtMost(100000L),
                            "updatedAt" to FieldValue.serverTimestamp()
                        )
                    ).await()
                }
            }

            val profileSnap = userDocRef(uid).get().await()
            val currentProfile = profileSnap.toObject(
                UserProfile::class.java,
                DocumentSnapshot.ServerTimestampBehavior.ESTIMATE
            )
            if (currentProfile != null) {
                val mergedBadges = (currentProfile.earnedBadges + updatedEarnedBadges)
                    .distinct()
                    .take(50)
                userDocRef(uid).update(
                    mapOf(
                        "totalStars" to (currentProfile.totalStars + starsEarnedThisSession.toLong()).coerceIn(0L, 100000L),
                        "completedSessions" to (currentProfile.completedSessions + 1L).coerceIn(0L, 100000L),
                        "earnedBadges" to mergedBadges,
                        "updatedAt" to FieldValue.serverTimestamp()
                    )
                ).await()
            }
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.WRITE, path)
            Result.failure(e)
        }
    }

    private fun sanitizeLearnerName(raw: String?): String {
        val cleaned = raw?.trim().orEmpty().take(60)
        return cleaned.ifEmpty { "Lernende Person" }
    }
}
