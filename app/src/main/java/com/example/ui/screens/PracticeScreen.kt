package com.example.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.defaultMinSize
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.automirrored.filled.MenuBook
import androidx.compose.material.icons.automirrored.filled.VolumeUp
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.EmojiEvents
import androidx.compose.material.icons.filled.Explore
import androidx.compose.material.icons.filled.Lightbulb
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.engine.DetailedTaskExplanation
import com.example.engine.TaskExplanationBuilder
import com.example.model.AdaptiveSession
import com.example.model.LearningTask
import com.example.model.TaskType
import com.example.ui.components.AccessibleCard
import com.example.ui.components.AccessiblePrimaryButton
import com.example.ui.components.AccessibleSecondaryButton
import com.example.ui.components.AccessibleTabBar
import com.example.ui.components.AccessibleTabItem
import com.example.ui.components.AlternativeInputBar
import com.example.ui.components.EncouragingFeedbackBanner
import com.example.ui.components.SpeakButton
import com.example.ui.components.iconForKey
import com.example.ui.theme.LocalAccessibilityUiConfig
import com.example.ui.theme.SuccessGreen
import com.example.ui.theme.SuccessGreenContainer
import com.example.viewmodel.PracticeCompletionResult

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PracticeScreen(
    session: AdaptiveSession,
    completionResult: PracticeCompletionResult?,
    ttsEnabled: Boolean,
    autoRead: Boolean,
    isSpeaking: Boolean,
    onCompleteSession: (
        masteredInSession: List<String>,
        neededHelpInSession: List<String>,
        firstTryCorrectCount: Int,
        totalTasksCount: Int
    ) -> Unit,
    onPracticeAgain: () -> Unit,
    onExit: () -> Unit,
    onSpeak: (String) -> Unit,
    onStopSpeaking: () -> Unit,
    onOpenReadAloudGuide: ((String) -> Unit)? = null
) {
    val a11y = LocalAccessibilityUiConfig.current

    var currentIndex by remember(session) { mutableIntStateOf(0) }
    var showHint by remember(session, currentIndex) { mutableStateOf(session.simplifiedModeSuggested) }
    var solvedCurrent by remember(session, currentIndex) { mutableStateOf(false) }
    var hadRetryOnCurrent by remember(session, currentIndex) { mutableStateOf(false) }
    var feedbackVisible by remember(session, currentIndex) { mutableStateOf(false) }
    var feedbackIsSuccess by remember(session, currentIndex) { mutableStateOf(false) }
    var feedbackTitle by remember(session, currentIndex) { mutableStateOf("") }
    var feedbackMessage by remember(session, currentIndex) { mutableStateOf("") }
    var detailedSuccessExplanation by remember(session, currentIndex) {
        mutableStateOf<DetailedTaskExplanation?>(null)
    }
    var selectedOptionIndex by remember(session, currentIndex) { mutableIntStateOf(-1) }
    var altFocusedIndex by remember(session, currentIndex) { mutableIntStateOf(0) }

    val chosenSequence = remember(session, currentIndex) { mutableStateListOf<Int>() }
    val masteredInSession = remember(session) { mutableStateListOf<String>() }
    val neededHelpInSession = remember(session) { mutableStateListOf<String>() }
    var firstTryCorrectCount by remember(session) { mutableIntStateOf(0) }
    val listState = rememberLazyListState()

    val currentTask: LearningTask? = session.tasks.getOrNull(currentIndex)

    LaunchedEffect(solvedCurrent, currentIndex) {
        if (solvedCurrent) {
            if (a11y.reducedMotion) {
                listState.scrollToItem(3)
            } else {
                listState.animateScrollToItem(3)
            }
        } else {
            listState.scrollToItem(0)
        }
    }

    LaunchedEffect(currentTask?.id, autoRead, ttsEnabled, completionResult) {
        if (completionResult == null && currentTask != null && autoRead && ttsEnabled) {
            val optionsSpeech = currentTask.options.mapIndexed { idx, opt -> "Antwort ${idx + 1}: $opt." }
                .joinToString(" ")
            onSpeak("${currentTask.prompt} $optionsSpeech")
        }
    }

    fun evaluateChoice(index: Int) {
        val task = currentTask ?: return
        if (solvedCurrent) return
        selectedOptionIndex = index
        if (index == task.correctIndex) {
            solvedCurrent = true
            feedbackVisible = true
            feedbackIsSuccess = true
            val explanation = TaskExplanationBuilder.buildForCorrectAnswer(
                task = task,
                fallbackUnit = session.unit,
                hadRetry = hadRetryOnCurrent
            )
            detailedSuccessExplanation = explanation
            feedbackTitle = explanation.headline
            feedbackMessage = explanation.coreExplanation
            if (!hadRetryOnCurrent) {
                firstTryCorrectCount++
                if (task.id !in masteredInSession) masteredInSession += task.id
            } else {
                if (task.id !in neededHelpInSession) neededHelpInSession += task.id
            }
            if (autoRead && ttsEnabled) {
                onSpeak(explanation.fullSpeakableText)
            }
        } else {
            hadRetryOnCurrent = true
            showHint = true
            feedbackVisible = true
            feedbackIsSuccess = false
            detailedSuccessExplanation = null
            feedbackTitle = "Kein Problem — probiere es gern noch einmal!"
            feedbackMessage = "Tipp: ${task.simplifiedHint}"
            if (task.id !in neededHelpInSession) neededHelpInSession += task.id
            if (autoRead && ttsEnabled) {
                onSpeak("$feedbackTitle $feedbackMessage")
            }
        }
    }

    fun toggleSequenceStep(index: Int) {
        if (solvedCurrent) return
        if (index in chosenSequence) {
            chosenSequence.remove(index)
        } else {
            chosenSequence.add(index)
        }
    }

    fun checkSequenceOrder() {
        val task = currentTask ?: return
        if (solvedCurrent) return
        val targetOrder = task.correctOrder.ifEmpty { task.options.indices.toList() }
        if (chosenSequence.toList() == targetOrder) {
            solvedCurrent = true
            feedbackVisible = true
            feedbackIsSuccess = true
            val explanation = TaskExplanationBuilder.buildForCorrectAnswer(
                task = task,
                fallbackUnit = session.unit,
                hadRetry = hadRetryOnCurrent
            )
            detailedSuccessExplanation = explanation
            feedbackTitle = explanation.headline
            feedbackMessage = explanation.coreExplanation
            if (!hadRetryOnCurrent) {
                firstTryCorrectCount++
                if (task.id !in masteredInSession) masteredInSession += task.id
            } else {
                if (task.id !in neededHelpInSession) neededHelpInSession += task.id
            }
            if (autoRead && ttsEnabled) {
                onSpeak(explanation.fullSpeakableText)
            }
        } else {
            hadRetryOnCurrent = true
            showHint = true
            feedbackVisible = true
            feedbackIsSuccess = false
            detailedSuccessExplanation = null
            feedbackTitle = "Fast! Schau dir die Reihenfolge noch einmal an."
            feedbackMessage = "Tipp: ${task.simplifiedHint}"
            chosenSequence.clear()
            if (task.id !in neededHelpInSession) neededHelpInSession += task.id
            if (autoRead && ttsEnabled) {
                onSpeak("$feedbackTitle $feedbackMessage")
            }
        }
    }

    fun advanceOrFinish() {
        onStopSpeaking()
        if (currentIndex + 1 < session.tasks.size) {
            currentIndex++
        } else {
            onCompleteSession(
                masteredInSession.toList(),
                neededHelpInSession.toList(),
                firstTryCorrectCount,
                session.tasks.size
            )
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Column {
                        Text(
                            text = session.unit.title,
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            text = session.focusLabel,
                            style = MaterialTheme.typography.labelMedium,
                            color = MaterialTheme.colorScheme.primary
                        )
                    }
                },
                navigationIcon = {
                    IconButton(
                        onClick = {
                            onStopSpeaking()
                            onExit()
                        },
                        modifier = Modifier.testTag("practice_back_button")
                    ) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Übung verlassen"
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.background
                )
            )
        }
    ) { innerPadding ->
        if (completionResult != null) {
            PracticeCompletionView(
                result = completionResult,
                ttsEnabled = ttsEnabled,
                isSpeaking = isSpeaking,
                onSpeak = onSpeak,
                onStopSpeaking = onStopSpeaking,
                onPracticeAgain = onPracticeAgain,
                onExit = onExit,
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding)
            )
            return@Scaffold
        }

        if (currentTask == null) return@Scaffold

        val progressFraction = (currentIndex + if (solvedCurrent) 1 else 0).toFloat() /
            session.tasks.size.coerceAtLeast(1).toFloat()

        LazyColumn(
            state = listState,
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .testTag("practice_screen_list"),
            contentPadding = PaddingValues(horizontal = 16.dp, vertical = 12.dp),
            verticalArrangement = Arrangement.spacedBy(a11y.sectionSpacing),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // 1. Calm Progress Header
            item {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .widthIn(max = 680.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "Aufgabe ${currentIndex + 1} von ${session.tasks.size}",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold
                        )
                        Surface(
                            shape = MaterialTheme.shapes.small,
                            color = MaterialTheme.colorScheme.primaryContainer
                        ) {
                            Text(
                                text = taskTypeBadge(currentTask.type),
                                style = MaterialTheme.typography.labelMedium,
                                color = MaterialTheme.colorScheme.onPrimaryContainer,
                                modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                            )
                        }
                    }
                    LinearProgressIndicator(
                        progress = { progressFraction },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(10.dp)
                            .clip(MaterialTheme.shapes.small)
                    )
                }
            }

            // 2. Prompt Card with TTS + Hint toggle
            item {
                AccessibleCard(
                    modifier = Modifier
                        .fillMaxWidth()
                        .widthIn(max = 680.dp)
                ) {
                    Text(
                        text = currentTask.prompt,
                        style = MaterialTheme.typography.titleLarge,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    Spacer(Modifier.height(12.dp))
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(10.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        SpeakButton(
                            textToSpeak = currentTask.prompt,
                            ttsEnabled = ttsEnabled,
                            isSpeaking = isSpeaking,
                            onSpeak = onSpeak,
                            onStop = onStopSpeaking,
                            label = "Frage vorlesen",
                            compact = true,
                            testTag = "practice_speak_prompt"
                        )
                        if (!showHint) {
                            AccessibleSecondaryButton(
                                text = "Tipp",
                                onClick = { showHint = true },
                                icon = Icons.Filled.Lightbulb,
                                testTag = "practice_show_hint"
                            )
                        }
                    }

                    if (showHint) {
                        Spacer(Modifier.height(12.dp))
                        Surface(
                            shape = MaterialTheme.shapes.medium,
                            color = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.65f)
                        ) {
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(12.dp),
                                verticalAlignment = Alignment.Top,
                                horizontalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                Icon(
                                    imageVector = Icons.Filled.Lightbulb,
                                    contentDescription = "Hilfe-Tipp",
                                    tint = MaterialTheme.colorScheme.secondary
                                )
                                Text(
                                    text = "Hilfe-Tipp: ${currentTask.simplifiedHint}",
                                    style = MaterialTheme.typography.bodyLarge,
                                    color = MaterialTheme.colorScheme.onSecondaryContainer
                                )
                            }
                        }
                    }
                }
            }

            // 3. Interactive Answer Area
            item {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .widthIn(max = 680.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    if (currentTask.type == TaskType.SEQUENCE_ORDER) {
                        Text(
                            text = "Tippe die Schritte in der richtigen Reihenfolge an (1, 2, 3):",
                            style = MaterialTheme.typography.bodyLarge,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }

                    currentTask.options.forEachIndexed { idx, optionText ->
                        val isSequence = currentTask.type == TaskType.SEQUENCE_ORDER
                        val orderPosition = chosenSequence.indexOf(idx)
                        val isAltFocused = a11y.alternativeInput && altFocusedIndex == idx && !solvedCurrent

                        val isCorrectHighlight = solvedCurrent && !isSequence && idx == currentTask.correctIndex
                        val isSelected = if (isSequence) orderPosition >= 0 else selectedOptionIndex == idx

                        val borderColor = when {
                            isCorrectHighlight -> SuccessGreen
                            isAltFocused -> MaterialTheme.colorScheme.secondary
                            isSelected -> MaterialTheme.colorScheme.primary
                            else -> MaterialTheme.colorScheme.outline
                        }
                        val cardColor = when {
                            isCorrectHighlight -> MaterialTheme.colorScheme.primaryContainer
                            isAltFocused -> MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.7f)
                            isSelected -> MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.55f)
                            else -> MaterialTheme.colorScheme.surface
                        }

                        Surface(
                            onClick = {
                                if (isSequence) toggleSequenceStep(idx) else evaluateChoice(idx)
                            },
                            enabled = !solvedCurrent,
                            modifier = Modifier
                                .fillMaxWidth()
                                .defaultMinSize(minHeight = a11y.buttonMinHeight)
                                .testTag("practice_option_$idx"),
                            shape = MaterialTheme.shapes.large,
                            color = cardColor,
                            border = BorderStroke(
                                width = if (isAltFocused || isCorrectHighlight || a11y.highContrast) 3.dp else 1.5.dp,
                                color = borderColor
                            )
                        ) {
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(horizontal = 14.dp, vertical = 14.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(12.dp)
                            ) {
                                Surface(
                                    shape = CircleShape,
                                    color = if (isSequence && orderPosition >= 0) {
                                        MaterialTheme.colorScheme.primary
                                    } else {
                                        MaterialTheme.colorScheme.surfaceVariant
                                    },
                                    modifier = Modifier.size(36.dp)
                                ) {
                                    Box(contentAlignment = Alignment.Center) {
                                        Text(
                                            text = if (isSequence && orderPosition >= 0) {
                                                "${orderPosition + 1}"
                                            } else {
                                                "${idx + 1}"
                                            },
                                            style = MaterialTheme.typography.titleMedium,
                                            fontWeight = FontWeight.Bold,
                                            color = if (isSequence && orderPosition >= 0) {
                                                MaterialTheme.colorScheme.onPrimary
                                            } else {
                                                MaterialTheme.colorScheme.onSurface
                                            }
                                        )
                                    }
                                }

                                Text(
                                    text = optionText,
                                    style = MaterialTheme.typography.bodyLarge,
                                    fontWeight = if (isSelected || isCorrectHighlight) FontWeight.Bold else FontWeight.Normal,
                                    color = MaterialTheme.colorScheme.onSurface,
                                    modifier = Modifier.weight(1f)
                                )

                                if (ttsEnabled) {
                                    IconButton(
                                        onClick = { onSpeak(optionText) },
                                        modifier = Modifier
                                            .size(48.dp)
                                            .testTag("practice_speak_option_$idx")
                                    ) {
                                        Icon(
                                            imageVector = Icons.AutoMirrored.Filled.VolumeUp,
                                            contentDescription = "Antwort ${idx + 1} vorlesen",
                                            tint = MaterialTheme.colorScheme.primary
                                        )
                                    }
                                }
                            }
                        }
                    }

                    if (currentTask.type == TaskType.SEQUENCE_ORDER && !solvedCurrent) {
                        Spacer(Modifier.height(6.dp))
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            AccessibleSecondaryButton(
                                text = "Zurücksetzen",
                                onClick = { chosenSequence.clear() },
                                icon = Icons.Filled.Refresh,
                                testTag = "sequence_reset_button",
                                modifier = Modifier.weight(1f)
                            )
                            AccessiblePrimaryButton(
                                text = "Prüfen",
                                onClick = { checkSequenceOrder() },
                                enabled = chosenSequence.size == currentTask.options.size,
                                icon = Icons.Filled.CheckCircle,
                                testTag = "sequence_check_button",
                                modifier = Modifier.weight(1f)
                            )
                        }
                    }

                    // Alternative input bar when enabled in Accessibility settings
                    if (a11y.alternativeInput && !solvedCurrent) {
                        Spacer(Modifier.height(8.dp))
                        AlternativeInputBar(
                            optionCount = currentTask.options.size,
                            highlightedIndex = altFocusedIndex.coerceIn(0, (currentTask.options.size - 1).coerceAtLeast(0)),
                            onStepNext = {
                                altFocusedIndex = (altFocusedIndex + 1) % currentTask.options.size
                            },
                            onConfirmHighlighted = {
                                val target = altFocusedIndex.coerceIn(0, currentTask.options.lastIndex)
                                if (currentTask.type == TaskType.SEQUENCE_ORDER) {
                                    toggleSequenceStep(target)
                                } else {
                                    evaluateChoice(target)
                                }
                            },
                            onQuickSelect = { idx ->
                                altFocusedIndex = idx
                                if (currentTask.type == TaskType.SEQUENCE_ORDER) {
                                    toggleSequenceStep(idx)
                                } else {
                                    evaluateChoice(idx)
                                }
                            },
                            enabled = !solvedCurrent
                        )
                    }
                }
            }

            // 4. Detailed Explanation on Correct Answer OR Gentle Hint on Retry + Next CTA
            item {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .widthIn(max = 680.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    val detailed = detailedSuccessExplanation
                    if (feedbackVisible && feedbackIsSuccess && detailed != null) {
                        DetailedSuccessExplanationCard(
                            explanation = detailed,
                            ttsEnabled = ttsEnabled,
                            isSpeaking = isSpeaking,
                            onSpeak = onSpeak,
                            onStop = onStopSpeaking,
                            onOpenReadAloudGuide = onOpenReadAloudGuide?.let { opener ->
                                {
                                    onStopSpeaking()
                                    opener(detailed.domainId)
                                }
                            }
                        )
                    } else {
                        EncouragingFeedbackBanner(
                            visible = feedbackVisible,
                            isSuccess = feedbackIsSuccess,
                            title = feedbackTitle,
                            message = feedbackMessage,
                            ttsEnabled = ttsEnabled,
                            isSpeaking = isSpeaking,
                            onSpeak = onSpeak,
                            onStop = onStopSpeaking
                        )
                    }

                    if (solvedCurrent) {
                        AccessiblePrimaryButton(
                            text = if (currentIndex + 1 < session.tasks.size) {
                                "Nächste Aufgabe"
                            } else {
                                "Übung abschließen"
                            },
                            onClick = { advanceOrFinish() },
                            icon = Icons.AutoMirrored.Filled.ArrowForward,
                            testTag = "practice_next_button",
                            modifier = Modifier.fillMaxWidth()
                        )
                    }
                    Spacer(Modifier.height(24.dp))
                }
            }
        }
    }
}

@Composable
private fun DetailedSuccessExplanationCard(
    explanation: DetailedTaskExplanation,
    ttsEnabled: Boolean,
    isSpeaking: Boolean,
    onSpeak: (String) -> Unit,
    onStop: () -> Unit,
    onOpenReadAloudGuide: (() -> Unit)?
) {
    val a11y = LocalAccessibilityUiConfig.current
    var activeTab by remember(explanation) { mutableIntStateOf(0) }

    val explanationTabs = listOf(
        AccessibleTabItem("Erklärung", Icons.Filled.AutoAwesome, "explanation_tab_why"),
        AccessibleTabItem("Merksatz & Alltag", Icons.Filled.Lightbulb, "explanation_tab_everyday")
    )

    val containerColor = if (a11y.highContrast) {
        MaterialTheme.colorScheme.secondaryContainer
    } else {
        SuccessGreenContainer
    }
    val accentTint = if (a11y.highContrast) {
        MaterialTheme.colorScheme.onBackground
    } else {
        SuccessGreen
    }

    val cardContent: @Composable () -> Unit = {
        Surface(
            modifier = Modifier
                .fillMaxWidth()
                .testTag("practice_detailed_explanation_card"),
            shape = MaterialTheme.shapes.large,
            color = containerColor,
            border = BorderStroke(
                width = if (a11y.highContrast) 3.dp else 2.dp,
                color = accentTint.copy(alpha = 0.85f)
            )
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                // Header with CheckCircle & Domain Chip
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.Top,
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Icon(
                        imageVector = Icons.Filled.CheckCircle,
                        contentDescription = "Richtig gelöst",
                        tint = accentTint,
                        modifier = Modifier
                            .padding(top = 2.dp)
                            .size(28.dp)
                    )
                    Column(
                        modifier = Modifier.weight(1f),
                        verticalArrangement = Arrangement.spacedBy(2.dp)
                    ) {
                        Text(
                            text = "${explanation.domainTitle} • ${explanation.unitTitle}",
                            style = MaterialTheme.typography.labelMedium,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.primary
                        )
                        Text(
                            text = explanation.headline,
                            style = MaterialTheme.typography.titleLarge,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                    }
                }

                // 2 Clean Tabs inside explanation card
                AccessibleTabBar(
                    tabs = explanationTabs,
                    selectedIndex = activeTab,
                    onSelect = { activeTab = it }
                )

                if (activeTab == 0) {
                    // TAB 0: Confirmed Answer + Why It Is Right
                    if (explanation.correctAnswerSummary.isNotBlank()) {
                        Surface(
                            shape = MaterialTheme.shapes.medium,
                            color = MaterialTheme.colorScheme.surface,
                            border = BorderStroke(1.dp, accentTint.copy(alpha = 0.45f))
                        ) {
                            Column(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(12.dp),
                                verticalArrangement = Arrangement.spacedBy(6.dp)
                            ) {
                                Text(
                                    text = explanation.correctAnswerTitle,
                                    style = MaterialTheme.typography.labelLarge,
                                    fontWeight = FontWeight.Bold,
                                    color = accentTint
                                )
                                if (explanation.orderedSteps.isNotEmpty()) {
                                    explanation.orderedSteps.forEachIndexed { idx, step ->
                                        Text(
                                            text = "${idx + 1}. $step",
                                            style = MaterialTheme.typography.bodyLarge,
                                            fontWeight = FontWeight.SemiBold,
                                            color = MaterialTheme.colorScheme.onSurface
                                        )
                                    }
                                } else {
                                    Text(
                                        text = explanation.correctAnswerSummary,
                                        style = MaterialTheme.typography.bodyLarge,
                                        fontWeight = FontWeight.SemiBold,
                                        color = MaterialTheme.colorScheme.onSurface
                                    )
                                }
                            }
                        }
                    }

                    Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                        Text(
                            text = "Warum ist das richtig?",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                        Text(
                            text = explanation.coreExplanation,
                            style = MaterialTheme.typography.bodyLarge,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                        if (explanation.backgroundParagraph.isNotBlank()) {
                            Spacer(Modifier.height(2.dp))
                            Text(
                                text = explanation.backgroundParagraph,
                                style = MaterialTheme.typography.bodyLarge,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }
                } else {
                    // TAB 1: Merksatz + Everyday Application + Guide Link
                    Surface(
                        shape = MaterialTheme.shapes.medium,
                        color = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.85f)
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(12.dp),
                            verticalAlignment = Alignment.Top,
                            horizontalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Filled.Lightbulb,
                                contentDescription = "Merksatz",
                                tint = MaterialTheme.colorScheme.secondary,
                                modifier = Modifier
                                    .padding(top = 2.dp)
                                    .size(22.dp)
                            )
                            Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
                                Text(
                                    text = "Merksatz zum Behalten",
                                    style = MaterialTheme.typography.labelLarge,
                                    fontWeight = FontWeight.Bold,
                                    color = MaterialTheme.colorScheme.onSecondaryContainer
                                )
                                Text(
                                    text = explanation.keyRuleToRemember,
                                    style = MaterialTheme.typography.bodyLarge,
                                    color = MaterialTheme.colorScheme.onSecondaryContainer
                                )
                            }
                        }
                    }

                    if (explanation.everydayApplication.isNotBlank()) {
                        Surface(
                            shape = MaterialTheme.shapes.medium,
                            color = MaterialTheme.colorScheme.surface.copy(alpha = 0.94f)
                        ) {
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(12.dp),
                                verticalAlignment = Alignment.Top,
                                horizontalArrangement = Arrangement.spacedBy(10.dp)
                            ) {
                                Icon(
                                    imageVector = Icons.Filled.Explore,
                                    contentDescription = "Alltags-Bezug",
                                    tint = MaterialTheme.colorScheme.primary,
                                    modifier = Modifier
                                        .padding(top = 2.dp)
                                        .size(22.dp)
                                )
                                Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
                                    Text(
                                        text = "So hilft dir das im Alltag (${explanation.everydayTopic})",
                                        style = MaterialTheme.typography.labelLarge,
                                        fontWeight = FontWeight.Bold,
                                        color = MaterialTheme.colorScheme.primary
                                    )
                                    Text(
                                        text = explanation.everydayApplication,
                                        style = MaterialTheme.typography.bodyLarge,
                                        color = MaterialTheme.colorScheme.onSurface
                                    )
                                }
                            }
                        }
                    }

                    if (onOpenReadAloudGuide != null) {
                        AccessibleSecondaryButton(
                            text = "Vorlese-Leitfaden: ${explanation.domainTitle}",
                            onClick = onOpenReadAloudGuide,
                            icon = Icons.AutoMirrored.Filled.MenuBook,
                            testTag = "explanation_open_read_aloud_guide",
                            modifier = Modifier.fillMaxWidth()
                        )
                    }
                }

                // Always-reachable Read-Aloud button
                if (ttsEnabled) {
                    SpeakButton(
                        textToSpeak = explanation.fullSpeakableText,
                        ttsEnabled = ttsEnabled,
                        isSpeaking = isSpeaking,
                        onSpeak = onSpeak,
                        onStop = onStop,
                        label = "Ausführliche Erklärung vorlesen",
                        compact = false,
                        testTag = "feedback_speak_button",
                        modifier = Modifier.fillMaxWidth()
                    )
                }
            }
        }
    }

    if (a11y.reducedMotion) {
        cardContent()
    } else {
        AnimatedVisibility(
            visible = true,
            enter = fadeIn(),
            exit = fadeOut()
        ) {
            cardContent()
        }
    }
}

@Composable
private fun PracticeCompletionView(
    result: PracticeCompletionResult,
    ttsEnabled: Boolean,
    isSpeaking: Boolean,
    onSpeak: (String) -> Unit,
    onStopSpeaking: () -> Unit,
    onPracticeAgain: () -> Unit,
    onExit: () -> Unit,
    modifier: Modifier = Modifier
) {
    LazyColumn(
        modifier = modifier.testTag("practice_completion_view"),
        contentPadding = PaddingValues(horizontal = 16.dp, vertical = 20.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        item {
            AccessibleCard(
                modifier = Modifier
                    .fillMaxWidth()
                    .widthIn(max = 620.dp),
                containerColor = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.65f),
                accentBorderColor = MaterialTheme.colorScheme.primary
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Icon(
                        imageVector = Icons.Filled.EmojiEvents,
                        contentDescription = "Übung abgeschlossen",
                        tint = MaterialTheme.colorScheme.secondary,
                        modifier = Modifier.size(40.dp)
                    )
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = "Übung geschafft!",
                            style = MaterialTheme.typography.headlineMedium,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                        Text(
                            text = result.unitTitle,
                            style = MaterialTheme.typography.titleMedium,
                            color = MaterialTheme.colorScheme.primary
                        )
                    }
                }

                Spacer(Modifier.height(14.dp))
                Text(
                    text = result.encouragingMessage,
                    style = MaterialTheme.typography.bodyLarge,
                    color = MaterialTheme.colorScheme.onSurface
                )

                Spacer(Modifier.height(14.dp))
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Surface(
                        modifier = Modifier.weight(1f),
                        shape = MaterialTheme.shapes.medium,
                        color = MaterialTheme.colorScheme.surface
                    ) {
                        Column(
                            modifier = Modifier.padding(14.dp),
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            Icon(Icons.Filled.Star, contentDescription = null, tint = MaterialTheme.colorScheme.secondary)
                            Text(
                                text = "+${result.starsEarned} Sterne",
                                style = MaterialTheme.typography.titleLarge,
                                fontWeight = FontWeight.Bold
                            )
                            Text("Für deinen Einsatz", style = MaterialTheme.typography.labelMedium)
                        }
                    }
                    Surface(
                        modifier = Modifier.weight(1f),
                        shape = MaterialTheme.shapes.medium,
                        color = MaterialTheme.colorScheme.surface
                    ) {
                        Column(
                            modifier = Modifier.padding(14.dp),
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            Icon(Icons.Filled.CheckCircle, contentDescription = null, tint = SuccessGreen)
                            Text(
                                text = "${result.firstTryCorrect} / ${result.totalTasks}",
                                style = MaterialTheme.typography.titleLarge,
                                fontWeight = FontWeight.Bold
                            )
                            Text("Direkt sicher", style = MaterialTheme.typography.labelMedium)
                        }
                    }
                }

                Spacer(Modifier.height(12.dp))
                SpeakButton(
                    textToSpeak = "Übung geschafft! ${result.encouragingMessage} Du hast ${result.starsEarned} Lern-Sterne erhalten.",
                    ttsEnabled = ttsEnabled,
                    isSpeaking = isSpeaking,
                    onSpeak = onSpeak,
                    onStop = onStopSpeaking,
                    label = "Rückmeldung vorlesen",
                    compact = true,
                    testTag = "completion_speak_button"
                )
            }
        }

        if (result.newlyEarnedBadges.isNotEmpty()) {
            item {
                AccessibleCard(
                    modifier = Modifier
                        .fillMaxWidth()
                        .widthIn(max = 620.dp),
                    containerColor = MaterialTheme.colorScheme.secondaryContainer
                ) {
                    Text(
                        text = "Neue Auszeichnung freigeschaltet!",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold
                    )
                    Spacer(Modifier.height(10.dp))
                    result.newlyEarnedBadges.forEach { badge ->
                        Row(
                            modifier = Modifier.padding(vertical = 4.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            Icon(
                                imageVector = iconForKey(badge.iconKey),
                                contentDescription = badge.title,
                                tint = MaterialTheme.colorScheme.secondary,
                                modifier = Modifier.size(28.dp)
                            )
                            Column {
                                Text(badge.title, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                                Text(badge.description, style = MaterialTheme.typography.bodyMedium)
                            }
                        }
                    }
                }
            }
        }

        item {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .widthIn(max = 620.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                AccessiblePrimaryButton(
                    text = "Noch eine Runde üben",
                    onClick = onPracticeAgain,
                    icon = Icons.Filled.Refresh,
                    testTag = "completion_practice_again",
                    modifier = Modifier.fillMaxWidth()
                )
                AccessibleSecondaryButton(
                    text = "Zurück zur Lerneinheit",
                    onClick = onExit,
                    testTag = "completion_back_to_unit",
                    modifier = Modifier.fillMaxWidth()
                )
            }
        }
    }
}

private fun taskTypeBadge(type: TaskType): String = when (type) {
    TaskType.SINGLE_CHOICE -> "Auswahl"
    TaskType.TRUE_FALSE -> "Stimmt oder nicht?"
    TaskType.SEQUENCE_ORDER -> "Reihenfolge"
    TaskType.SCENARIO_DECISION -> "Alltags-Situation"
}
