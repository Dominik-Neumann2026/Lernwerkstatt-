package com.example.ui.screens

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
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.automirrored.filled.Chat
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.EmojiEvents
import androidx.compose.material.icons.filled.Flag
import androidx.compose.material.icons.filled.GridView
import androidx.compose.material.icons.filled.HealthAndSafety
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.RecordVoiceOver
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.filled.TaskAlt
import androidx.compose.material.icons.filled.Today
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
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
import com.example.ui.components.AccessibleCard
import com.example.ui.components.AccessiblePrimaryButton
import com.example.ui.components.AccessibleSecondaryButton
import com.example.ui.components.AccessibleTabBar
import com.example.ui.components.AccessibleTabItem
import com.example.ui.components.DomainBadgeCircle
import com.example.ui.components.MasteryProgressBar
import com.example.ui.components.SpeakButton
import com.example.ui.components.iconForKey
import com.example.ui.theme.LocalAccessibilityUiConfig
import com.example.viewmodel.LernWegUiState

@Composable
fun HomeScreen(
    uiState: LernWegUiState,
    isSpeaking: Boolean,
    onOpenUnit: (String) -> Unit,
    onStartPractice: (String) -> Unit,
    onStartSmartReview: () -> Unit,
    onStartConfidenceMix: () -> Unit,
    onOpenCommBoard: () -> Unit,
    onOpenSafetyToolkit: () -> Unit,
    onOpenReadAloudGuide: () -> Unit,
    onOpenDomainInHub: (String) -> Unit,
    onOpenAccessibility: () -> Unit,
    onSpeak: (String) -> Unit,
    onStopSpeaking: () -> Unit
) {
    val a11y = LocalAccessibilityUiConfig.current
    val profile = uiState.profile
    val recommendation = uiState.recommendation
    val activeGoals = uiState.learningGoals.filter { !it.achieved }
    val unlockedDomainObjects = CurriculumRegistry.domains.filter { it.id in uiState.unlockedDomains }
    val earnedBadgeObjects = CurriculumRegistry.badges.filter { it.id in profile.earnedBadges }

    var activeTab by rememberSaveable { mutableIntStateOf(0) }

    val homeTabs = listOf(
        AccessibleTabItem("Heute", Icons.Filled.Today, "home_tab_today"),
        AccessibleTabItem("Bereiche", Icons.Filled.GridView, "home_tab_domains"),
        AccessibleTabItem("Erfolge", Icons.Filled.EmojiEvents, "home_tab_achievements")
    )

    val summarySpeech = buildString {
        append("Hallo ${profile.learnerName}. ")
        append("Du hast schon ${profile.totalStars} Lern-Sterne und ${uiState.totalMasteredTasks} Aufgaben sicher gemeistert. ")
        if (recommendation != null) {
            append("Dein nächster empfohlener Lernschritt ist: ${recommendation.unit.title}. ${recommendation.reasonDetail}")
        }
    }

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .testTag("home_screen_list"),
        contentPadding = PaddingValues(horizontal = 16.dp, vertical = 14.dp),
        verticalArrangement = Arrangement.spacedBy(a11y.sectionSpacing),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        // Compact Greeting Header + Tab Bar
        item {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .widthIn(max = 680.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = "Hallo, ${profile.learnerName}",
                            style = MaterialTheme.typography.headlineMedium,
                            color = MaterialTheme.colorScheme.onBackground
                        )
                        Text(
                            text = "Lerne heute ganz in deinem Tempo.",
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                    SpeakButton(
                        textToSpeak = summarySpeech,
                        ttsEnabled = profile.ttsEnabled,
                        isSpeaking = isSpeaking,
                        onSpeak = onSpeak,
                        onStop = onStopSpeaking,
                        label = "Vorlesen",
                        compact = true,
                        testTag = "home_speak_button"
                    )
                }

                AccessibleTabBar(
                    tabs = homeTabs,
                    selectedIndex = activeTab,
                    onSelect = { activeTab = it }
                )
            }
        }

        when (activeTab) {
            // TAB 0: HEUTE — Calm, focused daily start
            0 -> {
                item {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .widthIn(max = 680.dp),
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        StatTile(
                            icon = Icons.Filled.Star,
                            value = "${profile.totalStars}",
                            label = "Sterne",
                            modifier = Modifier.weight(1f)
                        )
                        StatTile(
                            icon = Icons.Filled.TaskAlt,
                            value = "${uiState.totalMasteredTasks}",
                            label = "Gemeistert",
                            modifier = Modifier.weight(1f)
                        )
                        if (!a11y.simpleNavigation) {
                            StatTile(
                                icon = Icons.Filled.Flag,
                                value = "${uiState.completedMissionsCount}",
                                label = "Alltag",
                                modifier = Modifier.weight(1f)
                            )
                        }
                    }
                }

                if (recommendation != null) {
                    item {
                        val unit = recommendation.unit
                        val domain = CurriculumRegistry.getDomain(unit.domainId)
                        AccessibleCard(
                            modifier = Modifier
                                .fillMaxWidth()
                                .widthIn(max = 680.dp),
                            containerColor = MaterialTheme.colorScheme.primaryContainer.copy(
                                alpha = if (a11y.highContrast) 1f else 0.52f
                            ),
                            accentBorderColor = MaterialTheme.colorScheme.primary
                        ) {
                            if (a11y.pictureSupport) {
                                Image(
                                    painter = painterResource(id = unit.illustrationRes),
                                    contentDescription = "Illustration zum Thema ${unit.title}",
                                    contentScale = ContentScale.Crop,
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .height(132.dp)
                                        .clip(MaterialTheme.shapes.medium)
                                )
                                Spacer(Modifier.height(12.dp))
                            }

                            Text(
                                text = recommendation.reasonTitle.uppercase(),
                                style = MaterialTheme.typography.labelMedium,
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.primary
                            )
                            Spacer(Modifier.height(4.dp))
                            Text(
                                text = "Einheit ${unit.number}: ${unit.title}",
                                style = MaterialTheme.typography.titleLarge,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                            Spacer(Modifier.height(4.dp))
                            Text(
                                text = recommendation.reasonDetail,
                                style = MaterialTheme.typography.bodyLarge,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                            if (domain != null) {
                                Spacer(Modifier.height(4.dp))
                                Text(
                                    text = "Bereich: ${domain.title}",
                                    style = MaterialTheme.typography.labelLarge,
                                    color = MaterialTheme.colorScheme.primary
                                )
                            }
                            Spacer(Modifier.height(14.dp))
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.spacedBy(10.dp)
                            ) {
                                AccessiblePrimaryButton(
                                    text = "Jetzt üben",
                                    onClick = { onStartPractice(unit.id) },
                                    icon = Icons.Filled.PlayArrow,
                                    testTag = "home_start_recommended_practice",
                                    modifier = Modifier.weight(1f)
                                )
                                AccessibleSecondaryButton(
                                    text = "Erklärung",
                                    onClick = { onOpenUnit(unit.id) },
                                    testTag = "home_open_recommended_unit",
                                    modifier = Modifier.weight(1f)
                                )
                            }
                        }
                    }
                }

                // Compact Quick Actions
                item {
                    AccessibleCard(
                        modifier = Modifier
                            .fillMaxWidth()
                            .widthIn(max = 680.dp),
                        containerColor = MaterialTheme.colorScheme.secondaryContainer.copy(
                            alpha = if (a11y.highContrast) 1f else 0.48f
                        )
                    ) {
                        Text(
                            text = if (uiState.totalReviewTasks > 0) {
                                "Schnell starten (${uiState.totalReviewTasks} zum Wiederholen)"
                            } else {
                                "Schnell starten"
                            },
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold
                        )
                        Spacer(Modifier.height(10.dp))
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            if (uiState.totalReviewTasks > 0) {
                                AccessiblePrimaryButton(
                                    text = "Wiederholen",
                                    onClick = onStartSmartReview,
                                    icon = Icons.Filled.Refresh,
                                    testTag = "home_smart_review_button",
                                    modifier = Modifier.weight(1f)
                                )
                            }
                            AccessibleSecondaryButton(
                                text = "Alltags-Mix",
                                onClick = onStartConfidenceMix,
                                icon = Icons.Filled.AutoAwesome,
                                testTag = "home_confidence_mix_button",
                                modifier = Modifier.weight(1f)
                            )
                        }
                        Spacer(Modifier.height(8.dp))
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            AccessibleSecondaryButton(
                                text = "Sprach-Tafel",
                                onClick = onOpenCommBoard,
                                icon = Icons.AutoMirrored.Filled.Chat,
                                testTag = "home_quick_aac",
                                modifier = Modifier.weight(1f)
                            )
                            AccessibleSecondaryButton(
                                text = "Notfall & Ruhe",
                                onClick = onOpenSafetyToolkit,
                                icon = Icons.Filled.HealthAndSafety,
                                testTag = "home_quick_safety",
                                modifier = Modifier.weight(1f)
                            )
                        }
                        Spacer(Modifier.height(8.dp))
                        AccessibleSecondaryButton(
                            text = "Vorlese-Leitfaden (Alle Bereiche)",
                            onClick = onOpenReadAloudGuide,
                            icon = Icons.Filled.RecordVoiceOver,
                            testTag = "home_quick_read_aloud_guide",
                            modifier = Modifier.fillMaxWidth()
                        )
                    }
                }
            }

            // TAB 1: BEREICHE — Clean list of unlocked life domains
            1 -> {
                item {
                    Text(
                        text = "${unlockedDomainObjects.size} freigeschaltete Lernbereiche",
                        style = MaterialTheme.typography.titleMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        modifier = Modifier
                            .fillMaxWidth()
                            .widthIn(max = 680.dp)
                    )
                }

                items(unlockedDomainObjects, key = { it.id }) { domain ->
                    val stats = uiState.domainStats[domain.id]
                    AccessibleCard(
                        modifier = Modifier
                            .fillMaxWidth()
                            .widthIn(max = 680.dp)
                            .testTag("home_domain_card_${domain.id}"),
                        onClick = { onOpenDomainInHub(domain.id) }
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            DomainBadgeCircle(
                                iconKey = domain.iconKey,
                                accentColor = domain.accentColor,
                                sizeDp = 46
                            )
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = domain.title,
                                    style = MaterialTheme.typography.titleMedium,
                                    fontWeight = FontWeight.Bold
                                )
                                Text(
                                    text = domain.description,
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                            Icon(
                                imageVector = Icons.AutoMirrored.Filled.ArrowForward,
                                contentDescription = "${domain.title} öffnen",
                                tint = MaterialTheme.colorScheme.primary
                            )
                        }
                        if (stats != null) {
                            Spacer(Modifier.height(10.dp))
                            MasteryProgressBar(
                                progress = stats.masteryFraction,
                                label = "${stats.totalUnits} Einheiten",
                                detail = "${stats.masteredTasks}/${stats.totalTasks}",
                                accentColor = if (a11y.highContrast) MaterialTheme.colorScheme.primary else domain.accentColor
                            )
                        }
                    }
                }
            }

            // TAB 2: ERFOLGE — Goals, Badges & quick Accessibility link
            2 -> {
                item {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .widthIn(max = 680.dp),
                        verticalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Text(
                            text = "Deine Lernziele",
                            style = MaterialTheme.typography.titleLarge,
                            color = MaterialTheme.colorScheme.onBackground
                        )
                        if (activeGoals.isEmpty()) {
                            AccessibleCard {
                                Text(
                                    text = "Du hast aktuell keine offenen Lernziele. Im Bereich „Begleitung“ können bei Bedarf persönliche Ziele angelegt werden.",
                                    style = MaterialTheme.typography.bodyLarge,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                        } else {
                            activeGoals.forEach { goal ->
                                val ratio = if (goal.targetSessions > 0) {
                                    (goal.completedSessions.toFloat() / goal.targetSessions.toFloat()).coerceIn(0f, 1f)
                                } else 0f
                                AccessibleCard(
                                    onClick = {
                                        if (goal.targetUnitId.isNotEmpty()) {
                                            onOpenUnit(goal.targetUnitId)
                                        } else {
                                            onOpenDomainInHub(goal.domainId)
                                        }
                                    }
                                ) {
                                    Text(
                                        text = goal.title,
                                        style = MaterialTheme.typography.titleMedium,
                                        fontWeight = FontWeight.Bold
                                    )
                                    if (goal.description.isNotBlank()) {
                                        Spacer(Modifier.height(4.dp))
                                        Text(
                                            text = goal.description,
                                            style = MaterialTheme.typography.bodyMedium,
                                            color = MaterialTheme.colorScheme.onSurfaceVariant
                                        )
                                    }
                                    Spacer(Modifier.height(10.dp))
                                    MasteryProgressBar(
                                        progress = ratio,
                                        label = "Fortschritt",
                                        detail = "${goal.completedSessions} von ${goal.targetSessions} Übungen"
                                    )
                                }
                            }
                        }
                    }
                }

                item {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .widthIn(max = 680.dp),
                        verticalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Text(
                            text = "Auszeichnungen (${earnedBadgeObjects.size}/${CurriculumRegistry.badges.size})",
                            style = MaterialTheme.typography.titleLarge,
                            color = MaterialTheme.colorScheme.onBackground
                        )
                        if (earnedBadgeObjects.isEmpty()) {
                            AccessibleCard {
                                Text(
                                    text = "Schließe deine erste Übungsrunde ab, um deine erste Auszeichnung zu sammeln — ganz ohne Zeitdruck.",
                                    style = MaterialTheme.typography.bodyLarge
                                )
                            }
                        } else {
                            LazyRow(
                                horizontalArrangement = Arrangement.spacedBy(10.dp)
                            ) {
                                items(earnedBadgeObjects, key = { it.id }) { badge ->
                                    Surface(
                                        shape = MaterialTheme.shapes.large,
                                        color = MaterialTheme.colorScheme.secondaryContainer,
                                        modifier = Modifier.widthIn(min = 160.dp, max = 210.dp)
                                    ) {
                                        Column(
                                            modifier = Modifier.padding(14.dp),
                                            verticalArrangement = Arrangement.spacedBy(6.dp)
                                        ) {
                                            Icon(
                                                imageVector = iconForKey(badge.iconKey),
                                                contentDescription = badge.title,
                                                tint = MaterialTheme.colorScheme.secondary,
                                                modifier = Modifier.size(28.dp)
                                            )
                                            Text(
                                                text = badge.title,
                                                style = MaterialTheme.typography.titleMedium,
                                                fontWeight = FontWeight.Bold,
                                                color = MaterialTheme.colorScheme.onSecondaryContainer
                                            )
                                            Text(
                                                text = badge.description,
                                                style = MaterialTheme.typography.bodyMedium,
                                                color = MaterialTheme.colorScheme.onSecondaryContainer
                                            )
                                        }
                                    }
                                }
                            }
                        }
                    }
                }

                item {
                    AccessibleSecondaryButton(
                        text = "Schrift, Vorlesen & Hilfen anpassen",
                        onClick = onOpenAccessibility,
                        testTag = "home_open_accessibility",
                        modifier = Modifier
                            .fillMaxWidth()
                            .widthIn(max = 680.dp)
                    )
                }
            }
        }

        item { Spacer(Modifier.height(20.dp)) }
    }
}

@Composable
private fun StatTile(
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    value: String,
    label: String,
    modifier: Modifier = Modifier
) {
    AccessibleCard(modifier = modifier) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Icon(
                imageVector = icon,
                contentDescription = label,
                tint = MaterialTheme.colorScheme.primary,
                modifier = Modifier.size(22.dp)
            )
            Column {
                Text(
                    text = value,
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onSurface
                )
                Text(
                    text = label,
                    style = MaterialTheme.typography.labelMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
    }
}
