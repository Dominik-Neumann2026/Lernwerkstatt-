package com.example

import android.app.Activity
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.MenuBook
import androidx.compose.material.icons.filled.AccessibilityNew
import androidx.compose.material.icons.filled.AdminPanelSettings
import androidx.compose.material.icons.filled.Explore
import androidx.compose.material.icons.filled.Home
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationRail
import androidx.compose.material3.NavigationRailItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.key
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.data.LernWegDataSource
import com.example.data.curriculum.CurriculumRegistry
import com.example.data.firebase.AuthResult
import com.example.data.firebase.GoogleAuthHelper
import com.example.data.firebase.LernWegRepository
import com.example.data.local.GuestModePreferences
import com.example.data.local.LocalGuestRepository
import com.example.engine.SpeechController
import com.example.ui.screens.AccessibilityScreen
import com.example.ui.screens.AuthScreen
import com.example.ui.screens.CaregiverScreen
import com.example.ui.screens.CommunicationBoardScreen
import com.example.ui.screens.EverydayCompanionHubScreen
import com.example.ui.screens.HomeScreen
import com.example.ui.screens.LearningHubScreen
import com.example.ui.screens.PracticalLabScreen
import com.example.ui.screens.PracticeScreen
import com.example.ui.screens.ReadAloudGuideScreen
import com.example.ui.screens.RoutineCompanionScreen
import com.example.ui.screens.SafetyToolkitScreen
import com.example.ui.screens.UnitDetailScreen
import com.example.ui.theme.LernWegTheme
import com.example.viewmodel.LernWegViewModel
import kotlinx.coroutines.launch

private const val ROUTE_HOME = "home"
private const val ROUTE_HUB = "hub"
private const val ROUTE_COMPANION = "companion"
private const val ROUTE_ACCESSIBILITY = "accessibility"
private const val ROUTE_CAREGIVER = "caregiver"
private const val ROUTE_UNIT_DETAIL = "unit/{unitId}"
private const val ROUTE_PRACTICE = "practice/{unitId}"
private const val ROUTE_SMART_REVIEW = "smart_review"
private const val ROUTE_CONFIDENCE_MIX = "confidence_mix"
private const val ROUTE_COMM_BOARD = "comm_board"
private const val ROUTE_ROUTINES = "routines"
private const val ROUTE_SAFETY = "safety"
private const val ROUTE_LAB = "lab/{mode}"
private const val ROUTE_READ_ALOUD_GUIDE = "read_aloud/{chapterId}"

private data class TopNavDestination(
    val route: String,
    val label: String,
    val icon: ImageVector,
    val testTag: String
)

private val TopNavDestinations = listOf(
    TopNavDestination(ROUTE_HOME, "Start", Icons.Filled.Home, "nav_home"),
    TopNavDestination(ROUTE_HUB, "Lernen", Icons.AutoMirrored.Filled.MenuBook, "nav_hub"),
    TopNavDestination(ROUTE_COMPANION, "Alltag", Icons.Filled.Explore, "nav_companion"),
    TopNavDestination(ROUTE_ACCESSIBILITY, "Hilfen", Icons.Filled.AccessibilityNew, "nav_accessibility"),
    TopNavDestination(ROUTE_CAREGIVER, "Begleitung", Icons.Filled.AdminPanelSettings, "nav_caregiver")
)

class MainActivity : ComponentActivity() {

    private lateinit var speechController: SpeechController
    private lateinit var localGuestRepository: LocalGuestRepository
    private var firebaseRepository: LernWegRepository? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        speechController = SpeechController(applicationContext)
        localGuestRepository = LocalGuestRepository(applicationContext)
        firebaseRepository = runCatching {
            LernWegRepository(LernWegRepository.createFirestore(applicationContext))
        }.getOrNull()

        setContent {
            LernWegRoot(
                activity = this,
                localGuestRepository = localGuestRepository,
                firebaseRepository = firebaseRepository,
                speechController = speechController
            )
        }
    }

    override fun onDestroy() {
        speechController.shutdown()
        super.onDestroy()
    }
}

@Composable
private fun LernWegRoot(
    activity: Activity,
    localGuestRepository: LocalGuestRepository,
    firebaseRepository: LernWegRepository?,
    speechController: SpeechController
) {
    val context = LocalContext.current
    val authUser by GoogleAuthHelper.authStateFlow()
        .collectAsStateWithLifecycle(initialValue = GoogleAuthHelper.currentUserOrNull())
    val isSpeaking by speechController.isSpeaking.collectAsStateWithLifecycle()

    var isGuestMode by remember { mutableStateOf(GuestModePreferences.isGuestMode(context)) }
    var isSigningIn by remember { mutableStateOf(false) }
    var authError by remember { mutableStateOf<String?>(null) }
    val scope = rememberCoroutineScope()

    val isCloudAvailable = firebaseRepository != null
    val currentUser = authUser

    when {
        currentUser != null && firebaseRepository != null -> {
            key("cloud_${currentUser.uid}") {
                SignedInLernWegShell(
                    uid = currentUser.uid,
                    initialDisplayName = currentUser.displayName,
                    userEmail = currentUser.email,
                    isGuestMode = false,
                    isCloudAvailable = true,
                    repository = firebaseRepository,
                    speechController = speechController,
                    onRequestGoogleSignIn = {},
                    onExitSession = {
                        speechController.stop()
                        scope.launch {
                            GuestModePreferences.setGuestMode(context, false)
                            isGuestMode = false
                            GoogleAuthHelper.signOut(context)
                        }
                    }
                )
            }
        }

        isGuestMode -> {
            key("guest_${LocalGuestRepository.GUEST_UID}") {
                SignedInLernWegShell(
                    uid = LocalGuestRepository.GUEST_UID,
                    initialDisplayName = "Gast",
                    userEmail = null,
                    isGuestMode = true,
                    isCloudAvailable = isCloudAvailable,
                    repository = localGuestRepository,
                    speechController = speechController,
                    onRequestGoogleSignIn = { onResultMessage ->
                        scope.launch {
                            when (val res = GoogleAuthHelper.onGoogleSignInClicked(activity)) {
                                is AuthResult.Success -> {
                                    GuestModePreferences.setGuestMode(context, false)
                                    isGuestMode = false
                                }
                                is AuthResult.Error -> onResultMessage(res.message)
                                AuthResult.Cancelled -> Unit
                                AuthResult.NoSavedAccount -> onResultMessage("Kein Google-Konto gefunden.")
                            }
                        }
                    },
                    onExitSession = {
                        speechController.stop()
                        GuestModePreferences.setGuestMode(context, false)
                        isGuestMode = false
                    }
                )
            }
        }

        else -> {
            LernWegTheme {
                AuthScreen(
                    isSigningIn = isSigningIn,
                    errorMessage = authError,
                    isSpeaking = isSpeaking,
                    isCloudAvailable = isCloudAvailable,
                    onContinueAsGuestClick = {
                        speechController.stop()
                        authError = null
                        GuestModePreferences.setGuestMode(context, true)
                        isGuestMode = true
                    },
                    onSignInClick = {
                        scope.launch {
                            authError = null
                            isSigningIn = true
                            when (val res = GoogleAuthHelper.onGoogleSignInClicked(activity)) {
                                is AuthResult.Success -> {
                                    GuestModePreferences.setGuestMode(context, false)
                                    isGuestMode = false
                                    authError = null
                                }
                                is AuthResult.Error -> authError = res.message
                                AuthResult.Cancelled -> authError = null
                                AuthResult.NoSavedAccount -> authError = "Kein Google-Konto gefunden."
                            }
                            isSigningIn = false
                        }
                    },
                    onSpeak = { text -> speechController.speak(text, speechRate = 0.9f) },
                    onStopSpeaking = { speechController.stop() }
                )
            }
        }
    }
}

@Composable
private fun SignedInLernWegShell(
    uid: String,
    initialDisplayName: String?,
    userEmail: String?,
    isGuestMode: Boolean,
    isCloudAvailable: Boolean,
    repository: LernWegDataSource,
    speechController: SpeechController,
    onRequestGoogleSignIn: (onMessage: (String) -> Unit) -> Unit,
    onExitSession: () -> Unit
) {
    val scope = rememberCoroutineScope()
    val viewModelKey = if (isGuestMode) "guest_$uid" else "cloud_$uid"
    val viewModel: LernWegViewModel = viewModel(
        key = viewModelKey,
        factory = viewModelFactory {
            initializer {
                LernWegViewModel(
                    repository = repository,
                    uid = uid,
                    initialDisplayName = initialDisplayName
                )
            }
        }
    )

    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    val snackbarMessage by viewModel.snackbarMessage.collectAsStateWithLifecycle()
    val lastPracticeResult by viewModel.lastPracticeResult.collectAsStateWithLifecycle()
    val isSpeaking by speechController.isSpeaking.collectAsStateWithLifecycle()
    val completedUtteranceId by speechController.completedUtteranceId.collectAsStateWithLifecycle()
    val availableVoices by speechController.availableVoices.collectAsStateWithLifecycle()

    val snackbarHostState = remember { SnackbarHostState() }
    val navController = rememberNavController()
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = navBackStackEntry?.destination?.route ?: ROUTE_HOME
    var selectedHubDomainId by remember { mutableStateOf<String?>(null) }

    LaunchedEffect(snackbarMessage) {
        val msg = snackbarMessage
        if (!msg.isNullOrBlank()) {
            snackbarHostState.showSnackbar(msg)
            viewModel.clearSnackbar()
        }
    }

    val speakWithSettings: (String) -> Unit = { text ->
        if (uiState.profile.ttsEnabled) {
            speechController.speak(
                text = text,
                speechRate = uiState.profile.speechRate.toFloat(),
                voiceId = uiState.profile.selectedVoice
            )
        }
    }

    val isTopLevelRoute = currentRoute in TopNavDestinations.map { it.route }

    fun navigateToTopLevel(route: String) {
        speechController.stop()
        navController.navigate(route) {
            popUpTo(navController.graph.findStartDestination().id) {
                saveState = true
            }
            launchSingleTop = true
            restoreState = true
        }
    }

    LernWegTheme(config = uiState.accessibilityConfig) {
        Surface(
            modifier = Modifier.fillMaxSize(),
            color = MaterialTheme.colorScheme.background
        ) {
            if (uiState.isLoading) {
                Box(
                    modifier = Modifier.fillMaxSize(),
                    contentAlignment = Alignment.Center
                ) {
                    CircularProgressIndicator()
                }
                return@Surface
            }

            BoxWithConstraints(modifier = Modifier.fillMaxSize()) {
                val useNavigationRail = maxWidth >= 680.dp

                Scaffold(
                    contentWindowInsets = WindowInsets.safeDrawing,
                    snackbarHost = { SnackbarHost(hostState = snackbarHostState) },
                    bottomBar = {
                        if (isTopLevelRoute && !useNavigationRail) {
                            NavigationBar {
                                TopNavDestinations.forEach { dest ->
                                    NavigationBarItem(
                                        selected = currentRoute == dest.route,
                                        onClick = { navigateToTopLevel(dest.route) },
                                        icon = {
                                            Icon(
                                                imageVector = dest.icon,
                                                contentDescription = dest.label
                                            )
                                        },
                                        label = { Text(dest.label) },
                                        modifier = Modifier.testTag(dest.testTag)
                                    )
                                }
                            }
                        }
                    }
                ) { innerPadding ->
                    Row(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(innerPadding)
                    ) {
                        if (isTopLevelRoute && useNavigationRail) {
                            NavigationRail {
                                TopNavDestinations.forEach { dest ->
                                    NavigationRailItem(
                                        selected = currentRoute == dest.route,
                                        onClick = { navigateToTopLevel(dest.route) },
                                        icon = {
                                            Icon(
                                                imageVector = dest.icon,
                                                contentDescription = dest.label
                                            )
                                        },
                                        label = { Text(dest.label) },
                                        modifier = Modifier.testTag(dest.testTag)
                                    )
                                }
                            }
                        }

                        NavHost(
                            navController = navController,
                            startDestination = ROUTE_HOME,
                            modifier = Modifier.weight(1f)
                        ) {
                            composable(ROUTE_HOME) {
                                HomeScreen(
                                    uiState = uiState,
                                    isSpeaking = isSpeaking,
                                    onOpenUnit = { unitId ->
                                        speechController.stop()
                                        navController.navigate("unit/$unitId")
                                    },
                                    onStartPractice = { unitId ->
                                        speechController.stop()
                                        viewModel.clearPracticeResult()
                                        navController.navigate("practice/$unitId")
                                    },
                                    onStartSmartReview = {
                                        speechController.stop()
                                        viewModel.clearPracticeResult()
                                        navController.navigate(ROUTE_SMART_REVIEW)
                                    },
                                    onStartConfidenceMix = {
                                        speechController.stop()
                                        viewModel.clearPracticeResult()
                                        navController.navigate(ROUTE_CONFIDENCE_MIX)
                                    },
                                    onOpenCommBoard = {
                                        speechController.stop()
                                        navController.navigate(ROUTE_COMM_BOARD)
                                    },
                                    onOpenSafetyToolkit = {
                                        speechController.stop()
                                        navController.navigate(ROUTE_SAFETY)
                                    },
                                    onOpenReadAloudGuide = {
                                        speechController.stop()
                                        navController.navigate("read_aloud/all")
                                    },
                                    onOpenDomainInHub = { domainId ->
                                        selectedHubDomainId = domainId
                                        navigateToTopLevel(ROUTE_HUB)
                                    },
                                    onOpenAccessibility = {
                                        navigateToTopLevel(ROUTE_ACCESSIBILITY)
                                    },
                                    onSpeak = speakWithSettings,
                                    onStopSpeaking = { speechController.stop() }
                                )
                            }

                            composable(ROUTE_HUB) {
                                LearningHubScreen(
                                    uiState = uiState,
                                    selectedDomainId = selectedHubDomainId,
                                    onSelectDomain = { selectedHubDomainId = it },
                                    isSpeaking = isSpeaking,
                                    onOpenUnit = { unitId ->
                                        speechController.stop()
                                        navController.navigate("unit/$unitId")
                                    },
                                    onSpeak = speakWithSettings,
                                    onStopSpeaking = { speechController.stop() }
                                )
                            }

                            composable(ROUTE_COMPANION) {
                                EverydayCompanionHubScreen(
                                    uiState = uiState,
                                    isSpeaking = isSpeaking,
                                    onOpenReadAloudGuide = {
                                        speechController.stop()
                                        navController.navigate("read_aloud/all")
                                    },
                                    onOpenCommBoard = {
                                        speechController.stop()
                                        navController.navigate(ROUTE_COMM_BOARD)
                                    },
                                    onOpenRoutines = {
                                        speechController.stop()
                                        navController.navigate(ROUTE_ROUTINES)
                                    },
                                    onOpenSafetyToolkit = {
                                        speechController.stop()
                                        navController.navigate(ROUTE_SAFETY)
                                    },
                                    onOpenPracticalLab = { mode ->
                                        speechController.stop()
                                        navController.navigate("lab/$mode")
                                    },
                                    onSpeak = speakWithSettings,
                                    onStopSpeaking = { speechController.stop() }
                                )
                            }

                            composable(ROUTE_ACCESSIBILITY) {
                                AccessibilityScreen(
                                    uiState = uiState,
                                    availableVoices = availableVoices,
                                    isSpeaking = isSpeaking,
                                    onUpdateSetting = { key, value ->
                                        viewModel.updateAccessibilitySetting(key, value)
                                    },
                                    onApplyPreset = { preset ->
                                        viewModel.applyAccessibilityPreset(preset)
                                    },
                                    onSpeakSample = { text, rate, voiceId ->
                                        speechController.speak(text, rate, voiceId)
                                    },
                                    onStopSpeaking = { speechController.stop() }
                                )
                            }

                            composable(ROUTE_CAREGIVER) {
                                CaregiverScreen(
                                    uiState = uiState,
                                    userEmail = userEmail,
                                    isGuestMode = isGuestMode,
                                    isCloudAvailable = isCloudAvailable,
                                    onCreateGoal = { title, desc, domainId, targetUnitId, targetSessions ->
                                        viewModel.createLearningGoal(title, desc, domainId, targetUnitId, targetSessions)
                                    },
                                    onToggleGoalAchieved = { goal, achieved ->
                                        viewModel.toggleGoalAchieved(goal, achieved)
                                    },
                                    onDeleteGoal = { goalId ->
                                        viewModel.deleteLearningGoal(goalId)
                                    },
                                    onToggleDomainUnlocked = { domainId ->
                                        viewModel.toggleDomainUnlocked(domainId)
                                    },
                                    onUnlockAllDomains = {
                                        viewModel.unlockAllDomains()
                                    },
                                    onOpenSafetyToolkit = {
                                        speechController.stop()
                                        navController.navigate(ROUTE_SAFETY)
                                    },
                                    onOpenReadAloudGuide = {
                                        speechController.stop()
                                        navController.navigate("read_aloud/grundlagen")
                                    },
                                    onCreateNote = { title, observation, domainId, supportLevel, strength ->
                                        viewModel.createDevelopmentNote(title, observation, domainId, supportLevel, strength)
                                    },
                                    onDeleteNote = { noteId ->
                                        viewModel.deleteDevelopmentNote(noteId)
                                    },
                                    onUpdateLearnerName = { name ->
                                        viewModel.updateLearnerName(name)
                                    },
                                    onUpdateCaregiverPin = { pin ->
                                        viewModel.updateCaregiverPin(pin)
                                    },
                                    onApplyPreset = { preset ->
                                        viewModel.applyAccessibilityPreset(preset)
                                    },
                                    onSignInWithGoogle = {
                                        onRequestGoogleSignIn { msg ->
                                            scope.launch {
                                                snackbarHostState.showSnackbar(msg)
                                            }
                                        }
                                    },
                                    onSignOut = onExitSession
                                )
                            }

                            composable(
                                route = ROUTE_UNIT_DETAIL,
                                arguments = listOf(navArgument("unitId") { type = NavType.StringType })
                            ) { entry ->
                                val unitId = entry.arguments?.getString("unitId").orEmpty()
                                val unit = CurriculumRegistry.getUnit(unitId)
                                if (unit != null) {
                                    UnitDetailScreen(
                                        unit = unit,
                                        progress = uiState.unitProgressMap[unit.id],
                                        ttsEnabled = uiState.profile.ttsEnabled,
                                        autoRead = uiState.profile.autoRead,
                                        isSpeaking = isSpeaking,
                                        onBack = { navController.popBackStack() },
                                        onStartPractice = {
                                            viewModel.clearPracticeResult()
                                            navController.navigate("practice/${unit.id}")
                                        },
                                        onToggleEverydayMission = { done ->
                                            viewModel.toggleEverydayMission(unit.id, done)
                                        },
                                        onOpenReadAloudGuide = { domainId ->
                                            speechController.stop()
                                            navController.navigate("read_aloud/$domainId")
                                        },
                                        onSpeak = speakWithSettings,
                                        onStopSpeaking = { speechController.stop() }
                                    )
                                }
                            }

                            composable(
                                route = ROUTE_PRACTICE,
                                arguments = listOf(navArgument("unitId") { type = NavType.StringType })
                            ) { entry ->
                                val unitId = entry.arguments?.getString("unitId").orEmpty()
                                val unit = CurriculumRegistry.getUnit(unitId)
                                if (unit != null) {
                                    var roundNonce by remember(unitId) { mutableIntStateOf(0) }
                                    val session = remember(unitId, roundNonce) {
                                        viewModel.createAdaptiveSession(unit)
                                    }
                                    PracticeScreen(
                                        session = session,
                                        completionResult = lastPracticeResult,
                                        ttsEnabled = uiState.profile.ttsEnabled,
                                        autoRead = uiState.profile.autoRead,
                                        isSpeaking = isSpeaking,
                                        onCompleteSession = { mastered, neededHelp, firstTryCorrect, totalCount ->
                                            viewModel.completePracticeSession(
                                                session = session,
                                                masteredInSession = mastered,
                                                neededHelpInSession = neededHelp,
                                                firstTryCorrectCount = firstTryCorrect,
                                                totalTasksCount = totalCount
                                            )
                                        },
                                        onPracticeAgain = {
                                            viewModel.clearPracticeResult()
                                            roundNonce++
                                        },
                                        onExit = {
                                            viewModel.clearPracticeResult()
                                            navController.popBackStack()
                                        },
                                        onSpeak = speakWithSettings,
                                        onStopSpeaking = { speechController.stop() },
                                        onOpenReadAloudGuide = { domainId ->
                                            speechController.stop()
                                            navController.navigate("read_aloud/$domainId")
                                        }
                                    )
                                }
                            }

                            composable(ROUTE_SMART_REVIEW) {
                                var roundNonce by remember { mutableIntStateOf(0) }
                                val session = remember(roundNonce) { viewModel.createSmartReviewSession() }
                                PracticeScreen(
                                    session = session,
                                    completionResult = lastPracticeResult,
                                    ttsEnabled = uiState.profile.ttsEnabled,
                                    autoRead = uiState.profile.autoRead,
                                    isSpeaking = isSpeaking,
                                    onCompleteSession = { mastered, neededHelp, firstTryCorrect, totalCount ->
                                        viewModel.completePracticeSession(
                                            session = session,
                                            masteredInSession = mastered,
                                            neededHelpInSession = neededHelp,
                                            firstTryCorrectCount = firstTryCorrect,
                                            totalTasksCount = totalCount
                                        )
                                    },
                                    onPracticeAgain = {
                                        viewModel.clearPracticeResult()
                                        roundNonce++
                                    },
                                    onExit = {
                                        viewModel.clearPracticeResult()
                                        navController.popBackStack()
                                    },
                                    onSpeak = speakWithSettings,
                                    onStopSpeaking = { speechController.stop() },
                                    onOpenReadAloudGuide = { domainId ->
                                        speechController.stop()
                                        navController.navigate("read_aloud/$domainId")
                                    }
                                )
                            }

                            composable(ROUTE_CONFIDENCE_MIX) {
                                var roundNonce by remember { mutableIntStateOf(0) }
                                val session = remember(roundNonce) { viewModel.createConfidenceMixSession() }
                                PracticeScreen(
                                    session = session,
                                    completionResult = lastPracticeResult,
                                    ttsEnabled = uiState.profile.ttsEnabled,
                                    autoRead = uiState.profile.autoRead,
                                    isSpeaking = isSpeaking,
                                    onCompleteSession = { mastered, neededHelp, firstTryCorrect, totalCount ->
                                        viewModel.completePracticeSession(
                                            session = session,
                                            masteredInSession = mastered,
                                            neededHelpInSession = neededHelp,
                                            firstTryCorrectCount = firstTryCorrect,
                                            totalTasksCount = totalCount
                                        )
                                    },
                                    onPracticeAgain = {
                                        viewModel.clearPracticeResult()
                                        roundNonce++
                                    },
                                    onExit = {
                                        viewModel.clearPracticeResult()
                                        navController.popBackStack()
                                    },
                                    onSpeak = speakWithSettings,
                                    onStopSpeaking = { speechController.stop() },
                                    onOpenReadAloudGuide = { domainId ->
                                        speechController.stop()
                                        navController.navigate("read_aloud/$domainId")
                                    }
                                )
                            }

                            composable(ROUTE_COMM_BOARD) {
                                CommunicationBoardScreen(
                                    customCards = uiState.customCommCards,
                                    isSpeaking = isSpeaking,
                                    onCreateCustomCard = { label, spoken, category, iconKey ->
                                        viewModel.createCommCard(label, spoken, category, iconKey)
                                    },
                                    onDeleteCustomCard = { id ->
                                        viewModel.deleteCommCard(id)
                                    },
                                    onSpeak = { text ->
                                        speechController.speak(
                                            text = text,
                                            speechRate = uiState.profile.speechRate.toFloat(),
                                            voiceId = uiState.profile.selectedVoice
                                        )
                                    },
                                    onStopSpeaking = { speechController.stop() },
                                    onBack = { navController.popBackStack() }
                                )
                            }

                            composable(ROUTE_ROUTINES) {
                                RoutineCompanionScreen(
                                    customRoutines = uiState.customRoutines,
                                    ttsEnabled = uiState.profile.ttsEnabled,
                                    autoRead = uiState.profile.autoRead,
                                    isSpeaking = isSpeaking,
                                    onCreateRoutine = { title, timeOfDay, steps ->
                                        viewModel.createRoutine(title, timeOfDay, steps)
                                    },
                                    onCompleteCustomRoutine = { routine ->
                                        viewModel.completeCustomRoutine(routine)
                                    },
                                    onCompleteTemplateRoutine = { title ->
                                        viewModel.completeTemplateRoutine(title)
                                    },
                                    onDeleteRoutine = { id ->
                                        viewModel.deleteRoutine(id)
                                    },
                                    onSpeak = speakWithSettings,
                                    onStopSpeaking = { speechController.stop() },
                                    onBack = { navController.popBackStack() }
                                )
                            }

                            composable(ROUTE_SAFETY) {
                                SafetyToolkitScreen(
                                    safetyCard = uiState.safetyCard,
                                    defaultLearnerName = uiState.profile.learnerName,
                                    ttsEnabled = uiState.profile.ttsEnabled,
                                    isSpeaking = isSpeaking,
                                    onSaveSafetyCard = { name, addr, c1n, c1p, c2n, c2p, med, sup ->
                                        viewModel.saveSafetyCard(name, addr, c1n, c1p, c2n, c2p, med, sup)
                                    },
                                    onCompleteCalmSession = {
                                        viewModel.awardLabStars(1, "3 ruhige Atemrunden geschafft! +1 Ruhe-Stern.")
                                    },
                                    onSpeak = speakWithSettings,
                                    onStopSpeaking = { speechController.stop() },
                                    onBack = { navController.popBackStack() }
                                )
                            }

                            composable(
                                route = ROUTE_LAB,
                                arguments = listOf(navArgument("mode") { type = NavType.StringType })
                            ) { entry ->
                                val mode = entry.arguments?.getString("mode") ?: "euro"
                                PracticalLabScreen(
                                    initialMode = mode,
                                    ttsEnabled = uiState.profile.ttsEnabled,
                                    isSpeaking = isSpeaking,
                                    onAwardLabStars = { stars, msg ->
                                        viewModel.awardLabStars(stars, msg)
                                    },
                                    onOpenSafetyToolkit = {
                                        speechController.stop()
                                        navController.navigate(ROUTE_SAFETY)
                                    },
                                    onOpenCommBoard = {
                                        speechController.stop()
                                        navController.navigate(ROUTE_COMM_BOARD)
                                    },
                                    onOpenLearningHub = {
                                        navigateToTopLevel(ROUTE_HUB)
                                    },
                                    onSpeak = speakWithSettings,
                                    onStopSpeaking = { speechController.stop() },
                                    onBack = { navController.popBackStack() }
                                )
                            }

                            composable(
                                route = ROUTE_READ_ALOUD_GUIDE,
                                arguments = listOf(navArgument("chapterId") { type = NavType.StringType })
                            ) { entry ->
                                val chapterId = entry.arguments?.getString("chapterId")
                                ReadAloudGuideScreen(
                                    initialChapterId = chapterId,
                                    defaultSpeechRate = uiState.profile.speechRate.toFloat(),
                                    isSpeaking = isSpeaking,
                                    completedUtteranceId = completedUtteranceId,
                                    onSpeakWithRate = { text, rate ->
                                        speechController.speak(
                                            text = text,
                                            speechRate = rate,
                                            voiceId = uiState.profile.selectedVoice
                                        )
                                    },
                                    onStopSpeaking = { speechController.stop() },
                                    onOpenDomainInHub = { domainId ->
                                        selectedHubDomainId = domainId
                                        navigateToTopLevel(ROUTE_HUB)
                                    },
                                    onBack = { navController.popBackStack() }
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}
