package com.example.ui.screens

import android.content.Intent
import androidx.activity.compose.BackHandler
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.automirrored.filled.Chat
import androidx.compose.material.icons.automirrored.filled.List
import androidx.compose.material.icons.automirrored.filled.MenuBook
import androidx.compose.material.icons.automirrored.filled.VolumeUp
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.GridView
import androidx.compose.material.icons.filled.Lightbulb
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.RecordVoiceOver
import androidx.compose.material.icons.filled.Share
import androidx.compose.material.icons.filled.SkipNext
import androidx.compose.material.icons.filled.SkipPrevious
import androidx.compose.material.icons.filled.StopCircle
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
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
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.data.curriculum.ReadAloudGuideRegistry
import com.example.model.ReadAloudChapter
import com.example.model.ReadAloudSection
import com.example.ui.components.AccessibleCard
import com.example.ui.components.AccessiblePrimaryButton
import com.example.ui.components.AccessibleSecondaryButton
import com.example.ui.components.AccessibleTabBar
import com.example.ui.components.AccessibleTabItem
import com.example.ui.components.DomainBadgeCircle
import com.example.ui.components.SpeakButton
import com.example.ui.theme.LocalAccessibilityUiConfig
import com.example.ui.theme.SuccessGreen

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ReadAloudGuideScreen(
    initialChapterId: String?,
    defaultSpeechRate: Float,
    isSpeaking: Boolean,
    completedUtteranceId: String?,
    onSpeakWithRate: (text: String, rate: Float) -> String?,
    onStopSpeaking: () -> Unit,
    onOpenDomainInHub: (String) -> Unit,
    onBack: () -> Unit
) {
    val context = LocalContext.current

    var selectedChapterId by remember(initialChapterId) {
        mutableStateOf(
            if (!initialChapterId.isNullOrBlank() && initialChapterId != "all") {
                ReadAloudGuideRegistry.getChapter(initialChapterId)?.id
            } else {
                null
            }
        )
    }

    val activeChapter: ReadAloudChapter? = ReadAloudGuideRegistry.getChapter(selectedChapterId)

    DisposableEffect(Unit) {
        onDispose { onStopSpeaking() }
    }

    BackHandler(enabled = activeChapter != null && (initialChapterId.isNullOrBlank() || initialChapterId == "all")) {
        onStopSpeaking()
        selectedChapterId = null
    }

    if (activeChapter == null) {
        ReadAloudOverviewView(
            defaultSpeechRate = defaultSpeechRate,
            isSpeaking = isSpeaking,
            onSelectChapter = { id ->
                onStopSpeaking()
                selectedChapterId = id
            },
            onSpeak = { text -> onSpeakWithRate(text, defaultSpeechRate) },
            onStopSpeaking = onStopSpeaking,
            onBack = {
                onStopSpeaking()
                onBack()
            }
        )
    } else {
        ReadAloudChapterReaderView(
            chapter = activeChapter,
            defaultSpeechRate = defaultSpeechRate,
            isSpeaking = isSpeaking,
            completedUtteranceId = completedUtteranceId,
            onSpeakWithRate = onSpeakWithRate,
            onStopSpeaking = onStopSpeaking,
            onOpenDomainInHub = onOpenDomainInHub,
            onShareChapter = {
                runCatching {
                    val shareIntent = Intent(Intent.ACTION_SEND).apply {
                        type = "text/plain"
                        putExtra(Intent.EXTRA_SUBJECT, "LernWeg Vorlese-Leitfaden – ${activeChapter.title}")
                        putExtra(Intent.EXTRA_TEXT, activeChapter.buildShareableScript())
                    }
                    context.startActivity(Intent.createChooser(shareIntent, "Vorlese-Leitfaden teilen"))
                }
            },
            onShowAllChapters = {
                onStopSpeaking()
                selectedChapterId = null
            },
            onBack = {
                onStopSpeaking()
                if (initialChapterId.isNullOrBlank() || initialChapterId == "all") {
                    selectedChapterId = null
                } else {
                    onBack()
                }
            }
        )
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun ReadAloudOverviewView(
    defaultSpeechRate: Float,
    isSpeaking: Boolean,
    onSelectChapter: (String) -> Unit,
    onSpeak: (String) -> Unit,
    onStopSpeaking: () -> Unit,
    onBack: () -> Unit
) {
    val a11y = LocalAccessibilityUiConfig.current
    var overviewTab by rememberSaveable { mutableIntStateOf(0) }

    val allChapters = ReadAloudGuideRegistry.allChapters
    val foundationChapter = allChapters.firstOrNull { it.domainId == null }
    val domainChapters = allChapters.filter { it.domainId != null }

    val overviewTabs = listOf(
        AccessibleTabItem("10 Bereiche", Icons.Filled.GridView, "read_aloud_overview_domains"),
        AccessibleTabItem("Vorlese-Regeln", Icons.Filled.RecordVoiceOver, "read_aloud_overview_rules")
    )

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = "Vorlese-Leitfaden",
                        style = MaterialTheme.typography.titleLarge
                    )
                },
                navigationIcon = {
                    IconButton(
                        onClick = onBack,
                        modifier = Modifier.testTag("read_aloud_back")
                    ) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Zurück"
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.background
                )
            )
        }
    ) { innerPadding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .testTag("read_aloud_overview_list"),
            contentPadding = PaddingValues(horizontal = 16.dp, vertical = 12.dp),
            verticalArrangement = Arrangement.spacedBy(a11y.sectionSpacing),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            item {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .widthIn(max = 680.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Text(
                        text = "Zum Anhören oder gemeinsamen Vorlesen in Leichter Sprache.",
                        style = MaterialTheme.typography.bodyLarge,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    AccessibleTabBar(
                        tabs = overviewTabs,
                        selectedIndex = overviewTab,
                        onSelect = { overviewTab = it }
                    )
                }
            }

            if (overviewTab == 0) {
                items(domainChapters, key = { it.id }) { chapter ->
                    ReadAloudChapterCard(
                        chapter = chapter,
                        highlighted = false,
                        onClick = { onSelectChapter(chapter.id) },
                        modifier = Modifier
                            .fillMaxWidth()
                            .widthIn(max = 680.dp)
                    )
                }
            } else if (foundationChapter != null) {
                item {
                    AccessibleCard(
                        modifier = Modifier
                            .fillMaxWidth()
                            .widthIn(max = 680.dp),
                        containerColor = MaterialTheme.colorScheme.secondaryContainer.copy(
                            alpha = if (a11y.highContrast) 1f else 0.5f
                        )
                    ) {
                        Text(
                            text = foundationChapter.title,
                            style = MaterialTheme.typography.titleLarge,
                            fontWeight = FontWeight.Bold
                        )
                        Spacer(Modifier.height(6.dp))
                        Text(
                            text = foundationChapter.subtitle,
                            style = MaterialTheme.typography.bodyLarge,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                        Spacer(Modifier.height(12.dp))
                        foundationChapter.checklistSummary.forEach { rule ->
                            Row(
                                modifier = Modifier.padding(vertical = 4.dp),
                                verticalAlignment = Alignment.Top,
                                horizontalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                Icon(
                                    imageVector = Icons.Filled.CheckCircle,
                                    contentDescription = null,
                                    tint = SuccessGreen,
                                    modifier = Modifier
                                        .padding(top = 2.dp)
                                        .size(20.dp)
                                )
                                Text(
                                    text = rule,
                                    style = MaterialTheme.typography.bodyLarge
                                )
                            }
                        }
                        Spacer(Modifier.height(12.dp))
                        SpeakButton(
                            textToSpeak = "${foundationChapter.title}. " + foundationChapter.checklistSummary.joinToString(" "),
                            ttsEnabled = true,
                            isSpeaking = isSpeaking,
                            onSpeak = onSpeak,
                            onStop = onStopSpeaking,
                            label = "Regeln kurz vorlesen",
                            compact = false,
                            testTag = "read_aloud_intro_speak",
                            modifier = Modifier.fillMaxWidth()
                        )
                        Spacer(Modifier.height(8.dp))
                        AccessiblePrimaryButton(
                            text = "Ausführlichen Vorlese-Leitfaden öffnen",
                            onClick = { onSelectChapter(foundationChapter.id) },
                            icon = Icons.AutoMirrored.Filled.MenuBook,
                            testTag = "read_aloud_chapter_${foundationChapter.id}",
                            modifier = Modifier.fillMaxWidth()
                        )
                    }
                }
            }

            item { Spacer(Modifier.height(24.dp)) }
        }
    }
}

@Composable
private fun ReadAloudChapterCard(
    chapter: ReadAloudChapter,
    highlighted: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val a11y = LocalAccessibilityUiConfig.current
    val accent = if (a11y.highContrast) MaterialTheme.colorScheme.primary else chapter.accentColor
    AccessibleCard(
        modifier = modifier.testTag("read_aloud_chapter_${chapter.id}"),
        onClick = onClick,
        containerColor = if (highlighted) {
            MaterialTheme.colorScheme.secondaryContainer.copy(alpha = if (a11y.highContrast) 1f else 0.55f)
        } else {
            MaterialTheme.colorScheme.surface
        },
        accentBorderColor = accent.copy(alpha = if (a11y.highContrast) 1f else 0.55f)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            DomainBadgeCircle(
                iconKey = chapter.iconKey,
                accentColor = chapter.accentColor,
                sizeDp = 46
            )
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = "${chapter.sections.size} Abschnitte • ca. ${chapter.estimatedMinutes} Min.",
                    style = MaterialTheme.typography.labelMedium,
                    fontWeight = FontWeight.Bold,
                    color = accent
                )
                Text(
                    text = chapter.title,
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onSurface
                )
                Text(
                    text = chapter.subtitle,
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
            Icon(
                imageVector = Icons.AutoMirrored.Filled.ArrowForward,
                contentDescription = "${chapter.title} öffnen",
                tint = MaterialTheme.colorScheme.primary
            )
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun ReadAloudChapterReaderView(
    chapter: ReadAloudChapter,
    defaultSpeechRate: Float,
    isSpeaking: Boolean,
    completedUtteranceId: String?,
    onSpeakWithRate: (text: String, rate: Float) -> String?,
    onStopSpeaking: () -> Unit,
    onOpenDomainInHub: (String) -> Unit,
    onShareChapter: () -> Unit,
    onShowAllChapters: () -> Unit,
    onBack: () -> Unit
) {
    val a11y = LocalAccessibilityUiConfig.current

    var readerTab by rememberSaveable(chapter.id) { mutableIntStateOf(0) }
    var activeSectionIndex by remember(chapter.id) { mutableIntStateOf(0) }
    var showCompanionTips by remember(chapter.id) { mutableStateOf(true) }
    var localSpeechRate by remember(chapter.id, defaultSpeechRate) {
        mutableFloatStateOf(defaultSpeechRate.coerceIn(0.7f, 1.15f))
    }
    var isContinuousReading by remember(chapter.id) { mutableStateOf(false) }
    var pendingUtteranceId by remember(chapter.id) { mutableStateOf<String?>(null) }

    val readerTabs = listOf(
        AccessibleTabItem("Lesen & Hören", Icons.Filled.RecordVoiceOver, "reader_tab_focus"),
        AccessibleTabItem("Überblick & Teilen", Icons.AutoMirrored.Filled.List, "reader_tab_summary")
    )

    fun speakSection(index: Int, continuous: Boolean) {
        val section = chapter.sections.getOrNull(index) ?: return
        activeSectionIndex = index
        isContinuousReading = continuous
        val spoken = section.buildSpeakableText(includeQuestion = showCompanionTips)
        pendingUtteranceId = onSpeakWithRate(spoken, localSpeechRate)
    }

    fun stopAllPlayback() {
        isContinuousReading = false
        pendingUtteranceId = null
        onStopSpeaking()
    }

    LaunchedEffect(completedUtteranceId) {
        if (isContinuousReading &&
            completedUtteranceId != null &&
            completedUtteranceId == pendingUtteranceId
        ) {
            val nextIndex = activeSectionIndex + 1
            if (nextIndex < chapter.sections.size) {
                speakSection(nextIndex, continuous = true)
            } else {
                isContinuousReading = false
                pendingUtteranceId = null
                val summarySpeech = "Das Wichtigste aus ${chapter.title} auf einen Blick: " +
                    chapter.checklistSummary.joinToString(" ")
                onSpeakWithRate(summarySpeech, localSpeechRate)
            }
        }
    }

    val progressFraction = (activeSectionIndex + 1).toFloat() /
        chapter.sections.size.coerceAtLeast(1).toFloat()
    val currentSection = chapter.sections.getOrNull(activeSectionIndex) ?: chapter.sections.first()

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Column {
                        Text(
                            text = chapter.title,
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            text = "Abschnitt ${activeSectionIndex + 1} von ${chapter.sections.size}",
                            style = MaterialTheme.typography.labelMedium,
                            color = MaterialTheme.colorScheme.primary
                        )
                    }
                },
                navigationIcon = {
                    IconButton(
                        onClick = {
                            stopAllPlayback()
                            onBack()
                        },
                        modifier = Modifier.testTag("read_aloud_reader_back")
                    ) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Zurück"
                        )
                    }
                },
                actions = {
                    IconButton(
                        onClick = onShareChapter,
                        modifier = Modifier.testTag("read_aloud_share_top")
                    ) {
                        Icon(
                            imageVector = Icons.Filled.Share,
                            contentDescription = "Vorlese-Leitfaden teilen"
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.background
                )
            )
        }
    ) { innerPadding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .testTag("read_aloud_reader_list"),
            contentPadding = PaddingValues(horizontal = 16.dp, vertical = 12.dp),
            verticalArrangement = Arrangement.spacedBy(a11y.sectionSpacing),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // Compact Tab Bar + Progress
            item {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .widthIn(max = 680.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    AccessibleTabBar(
                        tabs = readerTabs,
                        selectedIndex = readerTab,
                        onSelect = { readerTab = it }
                    )
                    LinearProgressIndicator(
                        progress = { progressFraction },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(8.dp)
                            .clip(MaterialTheme.shapes.small)
                    )
                }
            }

            if (readerTab == 0) {
                // TAB 0: CALM SINGLE-SECTION FOCUS + COMPACT AUDIO BAR
                item {
                    ReadAloudSectionCard(
                        section = currentSection,
                        isCurrentlySpeaking = isSpeaking,
                        showCompanionTips = showCompanionTips,
                        accentColor = chapter.accentColor,
                        onToggleTips = { showCompanionTips = !showCompanionTips },
                        onSpeakThisSection = {
                            if (isSpeaking) stopAllPlayback() else speakSection(activeSectionIndex, continuous = false)
                        },
                        modifier = Modifier
                            .fillMaxWidth()
                            .widthIn(max = 680.dp)
                    )
                }

                // Clean Audio & Step Controls
                item {
                    AccessibleCard(
                        modifier = Modifier
                            .fillMaxWidth()
                            .widthIn(max = 680.dp),
                        containerColor = MaterialTheme.colorScheme.primaryContainer.copy(
                            alpha = if (a11y.highContrast) 1f else 0.42f
                        )
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            AccessibleSecondaryButton(
                                text = "Zurück",
                                onClick = {
                                    stopAllPlayback()
                                    activeSectionIndex = (activeSectionIndex - 1).coerceAtLeast(0)
                                },
                                enabled = activeSectionIndex > 0,
                                icon = Icons.Filled.SkipPrevious,
                                testTag = "read_aloud_prev_section",
                                modifier = Modifier.weight(1f)
                            )
                            AccessibleSecondaryButton(
                                text = "Weiter",
                                onClick = {
                                    stopAllPlayback()
                                    activeSectionIndex = (activeSectionIndex + 1).coerceAtMost(chapter.sections.lastIndex)
                                },
                                enabled = activeSectionIndex < chapter.sections.lastIndex,
                                icon = Icons.Filled.SkipNext,
                                testTag = "read_aloud_next_section",
                                modifier = Modifier.weight(1f)
                            )
                        }

                        Spacer(Modifier.height(10.dp))
                        if (isSpeaking || isContinuousReading) {
                            AccessiblePrimaryButton(
                                text = "Vorlesen stoppen",
                                onClick = { stopAllPlayback() },
                                icon = Icons.Filled.StopCircle,
                                testTag = "read_aloud_stop_all",
                                modifier = Modifier.fillMaxWidth()
                            )
                        } else {
                            AccessiblePrimaryButton(
                                text = "Ab hier automatisch vorlesen",
                                onClick = { speakSection(activeSectionIndex, continuous = true) },
                                icon = Icons.Filled.PlayArrow,
                                testTag = "read_aloud_play_all",
                                modifier = Modifier.fillMaxWidth()
                            )
                        }

                        Spacer(Modifier.height(10.dp))
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = "Tempo:",
                                style = MaterialTheme.typography.labelLarge
                            )
                            listOf(
                                0.75f to "Langsam",
                                0.90f to "Ruhig",
                                1.05f to "Normal"
                            ).forEach { (rate, label) ->
                                FilterChip(
                                    selected = kotlin.math.abs(localSpeechRate - rate) < 0.06f,
                                    onClick = { localSpeechRate = rate },
                                    label = { Text(label) },
                                    modifier = Modifier.testTag("read_aloud_speed_$label")
                                )
                            }
                        }
                    }
                }
            } else {
                // TAB 1: SECTION JUMPER + MERKSÄTZE SUMMARY + SHARE & UNITS
                item {
                    AccessibleCard(
                        modifier = Modifier
                            .fillMaxWidth()
                            .widthIn(max = 680.dp)
                    ) {
                        Text(
                            text = "Direkt zu einem Abschnitt springen",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold
                        )
                        Spacer(Modifier.height(8.dp))
                        chapter.sections.forEachIndexed { idx, section ->
                            val isSelected = idx == activeSectionIndex
                            Surface(
                                onClick = {
                                    stopAllPlayback()
                                    activeSectionIndex = idx
                                    readerTab = 0
                                },
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(vertical = 4.dp),
                                shape = MaterialTheme.shapes.medium,
                                color = if (isSelected) {
                                    MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.65f)
                                } else {
                                    MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.5f)
                                }
                            ) {
                                Row(
                                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 12.dp),
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.SpaceBetween
                                ) {
                                    Text(
                                        text = section.heading,
                                        style = MaterialTheme.typography.bodyLarge,
                                        fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal,
                                        modifier = Modifier.weight(1f)
                                    )
                                    Icon(
                                        imageVector = Icons.AutoMirrored.Filled.ArrowForward,
                                        contentDescription = "Abschnitt öffnen",
                                        tint = MaterialTheme.colorScheme.primary
                                    )
                                }
                            }
                        }
                    }
                }

                item {
                    AccessibleCard(
                        modifier = Modifier
                            .fillMaxWidth()
                            .widthIn(max = 680.dp),
                        containerColor = MaterialTheme.colorScheme.secondaryContainer.copy(
                            alpha = if (a11y.highContrast) 1f else 0.55f
                        ),
                        accentBorderColor = SuccessGreen
                    ) {
                        Text(
                            text = "Das Wichtigste auf einen Blick",
                            style = MaterialTheme.typography.titleLarge,
                            fontWeight = FontWeight.Bold
                        )
                        Spacer(Modifier.height(10.dp))
                        chapter.checklistSummary.forEach { bullet ->
                            Row(
                                modifier = Modifier.padding(vertical = 4.dp),
                                verticalAlignment = Alignment.Top,
                                horizontalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                Icon(
                                    imageVector = Icons.Filled.CheckCircle,
                                    contentDescription = null,
                                    tint = SuccessGreen,
                                    modifier = Modifier
                                        .padding(top = 2.dp)
                                        .size(20.dp)
                                )
                                Text(
                                    text = bullet,
                                    style = MaterialTheme.typography.bodyLarge,
                                    color = MaterialTheme.colorScheme.onSurface
                                )
                            }
                        }

                        Spacer(Modifier.height(12.dp))
                        val summarySpeech = "Das Wichtigste aus ${chapter.title}: " +
                            chapter.checklistSummary.joinToString(" ")
                        SpeakButton(
                            textToSpeak = summarySpeech,
                            ttsEnabled = true,
                            isSpeaking = isSpeaking,
                            onSpeak = {
                                isContinuousReading = false
                                onSpeakWithRate(it, localSpeechRate)
                            },
                            onStop = { stopAllPlayback() },
                            label = "Zusammenfassung vorlesen",
                            compact = false,
                            testTag = "read_aloud_speak_summary",
                            modifier = Modifier.fillMaxWidth()
                        )

                        Spacer(Modifier.height(10.dp))
                        AccessibleSecondaryButton(
                            text = "Vorlese-Leitfaden teilen / drucken",
                            onClick = onShareChapter,
                            icon = Icons.Filled.Share,
                            testTag = "read_aloud_share_bottom",
                            modifier = Modifier.fillMaxWidth()
                        )

                        if (chapter.domainId != null) {
                            Spacer(Modifier.height(10.dp))
                            AccessiblePrimaryButton(
                                text = "Passende Lerneinheiten öffnen",
                                onClick = {
                                    stopAllPlayback()
                                    onOpenDomainInHub(chapter.domainId)
                                },
                                icon = Icons.AutoMirrored.Filled.MenuBook,
                                testTag = "read_aloud_open_domain_units",
                                modifier = Modifier.fillMaxWidth()
                            )
                        }

                        Spacer(Modifier.height(10.dp))
                        AccessibleSecondaryButton(
                            text = "Alle 11 Vorlese-Bereiche anzeigen",
                            onClick = onShowAllChapters,
                            testTag = "read_aloud_all_chapters",
                            modifier = Modifier.fillMaxWidth()
                        )
                    }
                }
            }

            item { Spacer(Modifier.height(24.dp)) }
        }
    }
}

@Composable
private fun ReadAloudSectionCard(
    section: ReadAloudSection,
    isCurrentlySpeaking: Boolean,
    showCompanionTips: Boolean,
    accentColor: androidx.compose.ui.graphics.Color,
    onToggleTips: () -> Unit,
    onSpeakThisSection: () -> Unit,
    modifier: Modifier = Modifier
) {
    val a11y = LocalAccessibilityUiConfig.current
    val resolvedAccent = if (a11y.highContrast) MaterialTheme.colorScheme.primary else accentColor

    AccessibleCard(
        modifier = modifier.testTag("read_aloud_section_${section.id}"),
        accentBorderColor = resolvedAccent
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = section.heading,
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onSurface,
                modifier = Modifier.weight(1f)
            )
            IconButton(
                onClick = onSpeakThisSection,
                modifier = Modifier.testTag("read_aloud_speak_${section.id}")
            ) {
                Icon(
                    imageVector = if (isCurrentlySpeaking) Icons.Filled.StopCircle else Icons.AutoMirrored.Filled.VolumeUp,
                    contentDescription = if (isCurrentlySpeaking) "Stopp" else "Abschnitt vorlesen",
                    tint = resolvedAccent,
                    modifier = Modifier.size(28.dp)
                )
            }
        }

        Spacer(Modifier.height(10.dp))
        section.readAloudParagraphs.forEachIndexed { idx, paragraph ->
            Text(
                text = paragraph,
                style = MaterialTheme.typography.bodyLarge,
                color = MaterialTheme.colorScheme.onSurface
            )
            if (idx < section.readAloudParagraphs.lastIndex) {
                Spacer(Modifier.height(10.dp))
            }
        }

        Spacer(Modifier.height(14.dp))
        Surface(
            shape = MaterialTheme.shapes.medium,
            color = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.78f),
            border = BorderStroke(1.dp, resolvedAccent.copy(alpha = 0.35f))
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
                        .size(20.dp)
                )
                Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
                    Text(
                        text = "Merksatz",
                        style = MaterialTheme.typography.labelLarge,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onSecondaryContainer
                    )
                    Text(
                        text = section.keySentence,
                        style = MaterialTheme.typography.bodyLarge,
                        fontWeight = FontWeight.SemiBold,
                        color = MaterialTheme.colorScheme.onSecondaryContainer
                    )
                }
            }
        }

        Spacer(Modifier.height(10.dp))
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            FilterChip(
                selected = showCompanionTips,
                onClick = onToggleTips,
                label = {
                    Text(if (showCompanionTips) "Vorlese-Tipps & Fragen ausblenden" else "Vorlese-Tipps & Fragen zeigen")
                },
                modifier = Modifier.testTag("read_aloud_mode_companion")
            )
        }

        if (showCompanionTips) {
            Spacer(Modifier.height(10.dp))
            Surface(
                shape = MaterialTheme.shapes.medium,
                color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.75f)
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(12.dp),
                    verticalAlignment = Alignment.Top,
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Icon(
                        imageVector = Icons.Filled.RecordVoiceOver,
                        contentDescription = "Tipp fürs Vorlesen",
                        tint = MaterialTheme.colorScheme.primary,
                        modifier = Modifier
                            .padding(top = 2.dp)
                            .size(20.dp)
                    )
                    Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
                        Text(
                            text = "Tipp fürs Vorlesen",
                            style = MaterialTheme.typography.labelLarge,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.primary
                        )
                        Text(
                            text = section.readerTip,
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                    }
                }
            }

            Spacer(Modifier.height(8.dp))
            Surface(
                shape = MaterialTheme.shapes.medium,
                color = MaterialTheme.colorScheme.surface,
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.45f))
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(12.dp),
                    verticalAlignment = Alignment.Top,
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.Chat,
                        contentDescription = "Gemeinsam sprechen",
                        tint = resolvedAccent,
                        modifier = Modifier
                            .padding(top = 2.dp)
                            .size(20.dp)
                    )
                    Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
                        Text(
                            text = "Gemeinsam sprechen (ohne Druck)",
                            style = MaterialTheme.typography.labelLarge,
                            fontWeight = FontWeight.Bold,
                            color = resolvedAccent
                        )
                        Text(
                            text = section.conversationQuestion,
                            style = MaterialTheme.typography.bodyLarge,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                    }
                }
            }
        }
    }
}
