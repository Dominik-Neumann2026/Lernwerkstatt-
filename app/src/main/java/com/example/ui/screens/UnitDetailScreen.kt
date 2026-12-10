package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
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
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.MenuBook
import androidx.compose.material.icons.filled.CheckBox
import androidx.compose.material.icons.filled.CheckBoxOutlineBlank
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Flag
import androidx.compose.material.icons.filled.Image
import androidx.compose.material.icons.filled.Lightbulb
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.RecordVoiceOver
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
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
import androidx.compose.runtime.mutableStateMapOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.data.curriculum.CurriculumRegistry
import com.example.engine.AdaptiveLearningEngine
import com.example.model.LearningUnit
import com.example.model.UnitProgress
import com.example.ui.components.AccessibleCard
import com.example.ui.components.AccessiblePrimaryButton
import com.example.ui.components.AccessibleSecondaryButton
import com.example.ui.components.AccessibleTabBar
import com.example.ui.components.AccessibleTabItem
import com.example.ui.components.MasteryProgressBar
import com.example.ui.components.SpeakButton
import com.example.ui.components.UnitVisualDiagramCard
import com.example.ui.theme.LocalAccessibilityUiConfig
import com.example.ui.theme.SuccessGreen

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun UnitDetailScreen(
    unit: LearningUnit,
    progress: UnitProgress?,
    ttsEnabled: Boolean,
    autoRead: Boolean,
    isSpeaking: Boolean,
    onBack: () -> Unit,
    onStartPractice: () -> Unit,
    onToggleEverydayMission: (Boolean) -> Unit,
    onOpenReadAloudGuide: (String) -> Unit,
    onSpeak: (String) -> Unit,
    onStopSpeaking: () -> Unit
) {
    val a11y = LocalAccessibilityUiConfig.current
    val domain = CurriculumRegistry.getDomain(unit.domainId)
    var activeTab by rememberSaveable(unit.id) { mutableIntStateOf(0) }
    var useUltraSimple by remember(unit.id) {
        mutableStateOf(progress?.simplifiedActive == true)
    }
    val checkedMissionSteps = remember(unit.id) { mutableStateMapOf<Int, Boolean>() }

    val masteryFraction = AdaptiveLearningEngine.computeUnitMasteryFraction(unit, progress)
    val masteredCount = progress?.masteredTaskIds?.count { id -> unit.tasks.any { it.id == id } } ?: 0
    val reviewCount = progress?.reviewTaskIds?.size ?: 0
    val missionDone = progress?.everydayMissionDone == true

    val explanationParagraphs = if (useUltraSimple) unit.ultraSimpleSummary else unit.easyExplanation
    val fullExplanationSpeech = remember(unit.id, useUltraSimple) {
        buildString {
            append("${unit.title}. ")
            explanationParagraphs.forEach { append("$it ") }
            append("Wichtige Regeln: ")
            unit.keyRules.forEach { append("$it ") }
        }
    }

    val unitTabs = listOf(
        AccessibleTabItem("Erklärung", Icons.AutoMirrored.Filled.MenuBook, "unit_tab_explanation"),
        AccessibleTabItem("Schaubild", Icons.Filled.Image, "unit_tab_visual"),
        AccessibleTabItem("Mitmachen", Icons.Filled.Flag, "unit_tab_mission")
    )

    LaunchedEffect(unit.id, autoRead, ttsEnabled) {
        if (autoRead && ttsEnabled) {
            onSpeak("Einheit ${unit.number}: ${unit.title}. ${explanationParagraphs.joinToString(" ")}")
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Column {
                        Text(
                            text = "Einheit ${unit.number}",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold
                        )
                        if (domain != null) {
                            Text(
                                text = domain.shortTitle,
                                style = MaterialTheme.typography.labelMedium,
                                color = MaterialTheme.colorScheme.primary
                            )
                        }
                    }
                },
                navigationIcon = {
                    IconButton(
                        onClick = {
                            onStopSpeaking()
                            onBack()
                        },
                        modifier = Modifier.testTag("unit_detail_back")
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
                .testTag("unit_detail_list"),
            contentPadding = PaddingValues(horizontal = 16.dp, vertical = 12.dp),
            verticalArrangement = Arrangement.spacedBy(a11y.sectionSpacing),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // Compact Title + Progress + Primary CTA + 3 Tabs
            item {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .widthIn(max = 680.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Text(
                        text = unit.title,
                        style = MaterialTheme.typography.headlineMedium,
                        color = MaterialTheme.colorScheme.onBackground
                    )
                    Text(
                        text = unit.subtitle,
                        style = MaterialTheme.typography.bodyLarge,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )

                    AccessibleCard {
                        MasteryProgressBar(
                            progress = masteryFraction,
                            label = "Dein Lernstand (${unit.tasks.size} Aufgaben)",
                            detail = "$masteredCount gemeistert",
                            accentColor = if (a11y.highContrast) MaterialTheme.colorScheme.primary else (domain?.accentColor ?: MaterialTheme.colorScheme.primary)
                        )
                        if (reviewCount > 0) {
                            Spacer(Modifier.height(6.dp))
                            Text(
                                text = "$reviewCount Aufgaben werden beim nächsten Üben sanft wiederholt.",
                                style = MaterialTheme.typography.bodyMedium,
                                color = MaterialTheme.colorScheme.secondary
                            )
                        }
                        Spacer(Modifier.height(12.dp))
                        AccessiblePrimaryButton(
                            text = if (masteredCount > 0) "Weiterüben (6 Aufgaben)" else "Übungen starten (6 Aufgaben)",
                            onClick = {
                                onStopSpeaking()
                                onStartPractice()
                            },
                            icon = Icons.Filled.PlayArrow,
                            testTag = "unit_start_practice_top",
                            modifier = Modifier.fillMaxWidth()
                        )
                    }

                    AccessibleTabBar(
                        tabs = unitTabs,
                        selectedIndex = activeTab,
                        onSelect = { activeTab = it }
                    )
                }
            }

            when (activeTab) {
                // TAB 0: ERKLÄRUNG — Leichte Sprache & Merksätze
                0 -> {
                    item {
                        AccessibleCard(
                            modifier = Modifier
                                .fillMaxWidth()
                                .widthIn(max = 680.dp)
                        ) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text(
                                    text = "Leichte Sprache",
                                    style = MaterialTheme.typography.titleLarge,
                                    modifier = Modifier.weight(1f)
                                )
                                SpeakButton(
                                    textToSpeak = fullExplanationSpeech,
                                    ttsEnabled = ttsEnabled,
                                    isSpeaking = isSpeaking,
                                    onSpeak = onSpeak,
                                    onStop = onStopSpeaking,
                                    label = "Vorlesen",
                                    compact = true,
                                    testTag = "unit_speak_explanation"
                                )
                            }

                            Spacer(Modifier.height(10.dp))
                            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                FilterChip(
                                    selected = !useUltraSimple,
                                    onClick = { useUltraSimple = false },
                                    label = { Text("Ausführlich") },
                                    modifier = Modifier.testTag("unit_mode_detailed")
                                )
                                FilterChip(
                                    selected = useUltraSimple,
                                    onClick = { useUltraSimple = true },
                                    label = { Text("Extra einfach") },
                                    modifier = Modifier.testTag("unit_mode_simple")
                                )
                            }

                            Spacer(Modifier.height(12.dp))
                            explanationParagraphs.forEachIndexed { idx, paragraph ->
                                Text(
                                    text = paragraph,
                                    style = MaterialTheme.typography.bodyLarge,
                                    color = MaterialTheme.colorScheme.onSurface
                                )
                                if (idx < explanationParagraphs.lastIndex) {
                                    Spacer(Modifier.height(10.dp))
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
                                alpha = if (a11y.highContrast) 1f else 0.45f
                            )
                        ) {
                            Text(
                                text = "Wichtige Merksätze",
                                style = MaterialTheme.typography.titleMedium,
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.primary
                            )
                            Spacer(Modifier.height(8.dp))
                            unit.keyRules.forEach { rule ->
                                Row(
                                    modifier = Modifier.padding(vertical = 4.dp),
                                    verticalAlignment = Alignment.Top,
                                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                                ) {
                                    Icon(
                                        imageVector = Icons.Filled.Lightbulb,
                                        contentDescription = null,
                                        tint = MaterialTheme.colorScheme.secondary,
                                        modifier = Modifier
                                            .padding(top = 2.dp)
                                            .size(20.dp)
                                    )
                                    Text(
                                        text = rule,
                                        style = MaterialTheme.typography.bodyLarge,
                                        color = MaterialTheme.colorScheme.onSurface
                                    )
                                }
                            }

                            Spacer(Modifier.height(14.dp))
                            AccessibleSecondaryButton(
                                text = "Vorlese-Leitfaden: ${domain?.shortTitle ?: "Alle Bereiche"}",
                                onClick = {
                                    onStopSpeaking()
                                    onOpenReadAloudGuide(unit.domainId)
                                },
                                icon = Icons.Filled.RecordVoiceOver,
                                testTag = "unit_open_read_aloud_guide",
                                modifier = Modifier.fillMaxWidth()
                            )
                        }
                    }
                }

                // TAB 1: SCHAUBILD — Illustration, Visual Diagram & Everyday Story
                1 -> {
                    if (a11y.pictureSupport) {
                        item {
                            Image(
                                painter = painterResource(id = unit.illustrationRes),
                                contentDescription = "Beispielbild zur Einheit ${unit.title}",
                                contentScale = ContentScale.Crop,
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .widthIn(max = 680.dp)
                                    .height(170.dp)
                                    .clip(MaterialTheme.shapes.extraLarge)
                            )
                        }
                    }

                    item {
                        UnitVisualDiagramCard(
                            diagramType = unit.diagramType,
                            modifier = Modifier
                                .fillMaxWidth()
                                .widthIn(max = 680.dp)
                        )
                    }

                    item {
                        AccessibleCard(
                            modifier = Modifier
                                .fillMaxWidth()
                                .widthIn(max = 680.dp),
                            containerColor = MaterialTheme.colorScheme.secondaryContainer.copy(
                                alpha = if (a11y.highContrast) 1f else 0.55f
                            )
                        ) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text(
                                    text = "Aus dem Alltag",
                                    style = MaterialTheme.typography.titleLarge,
                                    modifier = Modifier.weight(1f)
                                )
                                SpeakButton(
                                    textToSpeak = "Aus dem Alltag: ${unit.everydaySituation}",
                                    ttsEnabled = ttsEnabled,
                                    isSpeaking = isSpeaking,
                                    onSpeak = onSpeak,
                                    onStop = onStopSpeaking,
                                    label = "Anhören",
                                    compact = true,
                                    testTag = "unit_speak_everyday"
                                )
                            }
                            Spacer(Modifier.height(10.dp))
                            Text(
                                text = unit.everydaySituation,
                                style = MaterialTheme.typography.bodyLarge,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                        }
                    }
                }

                // TAB 2: MITMACHEN — Practical Everyday Mission Checklist
                2 -> {
                    item {
                        AccessibleCard(
                            modifier = Modifier
                                .fillMaxWidth()
                                .widthIn(max = 680.dp),
                            accentBorderColor = if (missionDone) SuccessGreen else MaterialTheme.colorScheme.primary
                        ) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Column(modifier = Modifier.weight(1f)) {
                                    Text(
                                        text = "Im Alltag anwenden",
                                        style = MaterialTheme.typography.labelLarge,
                                        color = MaterialTheme.colorScheme.primary
                                    )
                                    Text(
                                        text = unit.mission.title,
                                        style = MaterialTheme.typography.titleLarge
                                    )
                                }
                                if (missionDone) {
                                    Icon(
                                        imageVector = Icons.Filled.CheckCircle,
                                        contentDescription = "Alltags-Aufgabe erledigt",
                                        tint = SuccessGreen,
                                        modifier = Modifier.size(32.dp)
                                    )
                                }
                            }

                            Spacer(Modifier.height(8.dp))
                            Text(
                                text = unit.mission.scenario,
                                style = MaterialTheme.typography.bodyLarge,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                            Spacer(Modifier.height(12.dp))

                            unit.mission.steps.forEachIndexed { idx, stepText ->
                                val isChecked = missionDone || (checkedMissionSteps[idx] == true)
                                Surface(
                                    onClick = {
                                        checkedMissionSteps[idx] = !isChecked
                                    },
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(vertical = 4.dp)
                                        .testTag("mission_step_$idx"),
                                    shape = MaterialTheme.shapes.medium,
                                    color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.6f),
                                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.5f))
                                ) {
                                    Row(
                                        modifier = Modifier.padding(12.dp),
                                        verticalAlignment = Alignment.CenterVertically,
                                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                                    ) {
                                        Icon(
                                            imageVector = if (isChecked) Icons.Filled.CheckBox else Icons.Filled.CheckBoxOutlineBlank,
                                            contentDescription = if (isChecked) "Schritt abgehakt" else "Schritt noch offen",
                                            tint = if (isChecked) SuccessGreen else MaterialTheme.colorScheme.primary
                                        )
                                        Text(
                                            text = "${idx + 1}. $stepText",
                                            style = MaterialTheme.typography.bodyLarge,
                                            color = MaterialTheme.colorScheme.onSurface
                                        )
                                    }
                                }
                            }

                            Spacer(Modifier.height(14.dp))
                            if (missionDone) {
                                AccessibleSecondaryButton(
                                    text = "Alltags-Aufgabe erledigt (Wieder öffnen)",
                                    onClick = { onToggleEverydayMission(false) },
                                    testTag = "mission_toggle_done",
                                    modifier = Modifier.fillMaxWidth()
                                )
                            } else {
                                AccessiblePrimaryButton(
                                    text = "Im Alltag geschafft! (+2 Sterne)",
                                    onClick = { onToggleEverydayMission(true) },
                                    icon = Icons.Filled.Star,
                                    testTag = "mission_toggle_done",
                                    modifier = Modifier.fillMaxWidth()
                                )
                            }
                        }
                    }
                }
            }

            item { Spacer(Modifier.height(24.dp)) }
        }
    }
}
