package com.example.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.automirrored.filled.Chat
import androidx.compose.material.icons.filled.Build
import androidx.compose.material.icons.filled.Checklist
import androidx.compose.material.icons.filled.Euro
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.HealthAndSafety
import androidx.compose.material.icons.filled.RecordVoiceOver
import androidx.compose.material.icons.filled.Schedule
import androidx.compose.material.icons.filled.SupportAgent
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.ui.components.AccessibleCard
import com.example.ui.components.AccessiblePrimaryButton
import com.example.ui.components.AccessibleTabBar
import com.example.ui.components.AccessibleTabItem
import com.example.ui.components.SpeakButton
import com.example.ui.theme.DomainAlltagColor
import com.example.ui.theme.DomainGesundheitColor
import com.example.ui.theme.DomainKommunikationColor
import com.example.ui.theme.DomainLesenColor
import com.example.ui.theme.DomainRechnenColor
import com.example.ui.theme.DomainSicherheitColor
import com.example.ui.theme.LocalAccessibilityUiConfig
import com.example.viewmodel.LernWegUiState

@Composable
fun EverydayCompanionHubScreen(
    uiState: LernWegUiState,
    isSpeaking: Boolean,
    onOpenReadAloudGuide: () -> Unit,
    onOpenCommBoard: () -> Unit,
    onOpenRoutines: () -> Unit,
    onOpenSafetyToolkit: () -> Unit,
    onOpenPracticalLab: (String) -> Unit,
    onSpeak: (String) -> Unit,
    onStopSpeaking: () -> Unit
) {
    val a11y = LocalAccessibilityUiConfig.current
    var activeTab by rememberSaveable { mutableIntStateOf(0) }

    val companionTabs = listOf(
        AccessibleTabItem("Hilfen", Icons.Filled.SupportAgent, "companion_tab_tools"),
        AccessibleTabItem("Üben", Icons.Filled.Build, "companion_tab_lab"),
        AccessibleTabItem("Sicherheit", Icons.Filled.HealthAndSafety, "companion_tab_safety")
    )

    val overviewSpeech = "Dein Alltags-Begleiter in drei übersichtlichen Bereichen: Alltags-Hilfen mit Vorlese-Leitfaden, Sprach-Tafel und Routinen, praktische Trainer für Euro, Uhrzeit und Gefühle sowie Sicherheit mit Notfall-Karte und Atem-Übung."

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .testTag("companion_hub_list"),
        contentPadding = PaddingValues(horizontal = 16.dp, vertical = 14.dp),
        verticalArrangement = Arrangement.spacedBy(a11y.sectionSpacing),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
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
                            text = "Alltags-Begleiter",
                            style = MaterialTheme.typography.headlineMedium,
                            color = MaterialTheme.colorScheme.onBackground
                        )
                        Text(
                            text = "Praktische Hilfen für jeden Tag.",
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                    SpeakButton(
                        textToSpeak = overviewSpeech,
                        ttsEnabled = uiState.profile.ttsEnabled,
                        isSpeaking = isSpeaking,
                        onSpeak = onSpeak,
                        onStop = onStopSpeaking,
                        label = "Vorlesen",
                        compact = true,
                        testTag = "companion_hub_speak"
                    )
                }

                AccessibleTabBar(
                    tabs = companionTabs,
                    selectedIndex = activeTab,
                    onSelect = { activeTab = it }
                )
            }
        }

        when (activeTab) {
            // TAB 0: HILFEN — 3 core daily tools
            0 -> {
                item {
                    CompanionFeatureCard(
                        title = "Vorlese-Leitfaden (Alle Bereiche)",
                        subtitle = "11 Kapitel in Leichter Sprache zum Anhören oder gemeinsamen Vorlesen mit Tipps und Fragen.",
                        badge = "Vorlesen & Verstehen",
                        icon = Icons.Filled.RecordVoiceOver,
                        accentColor = DomainLesenColor,
                        onClick = onOpenReadAloudGuide,
                        testTag = "companion_open_read_aloud_guide"
                    )
                }

                item {
                    CompanionFeatureCard(
                        title = "Kommunikations-Tafel (UK)",
                        subtitle = "Mit klaren Symbolkarten sprechen, Sätze zusammenstellen oder groß anzeigen (${uiState.customCommCards.size} eigene Karten).",
                        badge = "Sprechen & Zeigen",
                        icon = Icons.AutoMirrored.Filled.Chat,
                        accentColor = DomainKommunikationColor,
                        onClick = onOpenCommBoard,
                        testTag = "companion_open_aac"
                    )
                }

                item {
                    CompanionFeatureCard(
                        title = "Schritt-für-Schritt-Routinen",
                        subtitle = "Geführte Checklisten für Morgen, Einkauf, Bus, Küche & Abend plus ${uiState.customRoutines.size} eigene Routinen.",
                        badge = "Alltag meistern",
                        icon = Icons.Filled.Checklist,
                        accentColor = DomainAlltagColor,
                        onClick = onOpenRoutines,
                        testTag = "companion_open_routines"
                    )
                }
            }

            // TAB 1: ÜBEN — 3 interactive everyday trainers
            1 -> {
                item {
                    CompanionFeatureCard(
                        title = "Euro- & Kassen-Trainer",
                        subtitle = "Mit echten Euro-Münzen und Scheinen Beträge legen, bezahlen und Rückgeld üben.",
                        badge = "Geld praktisch üben",
                        icon = Icons.Filled.Euro,
                        accentColor = DomainRechnenColor,
                        onClick = { onOpenPracticalLab("euro") },
                        testTag = "companion_open_euro_lab"
                    )
                }

                item {
                    CompanionFeatureCard(
                        title = "Uhrzeit- & Termin-Trainer",
                        subtitle = "Zeiger der analogen und digitalen Uhr einstellen und Alltags-Termine ablesen.",
                        badge = "Zeit praktisch üben",
                        icon = Icons.Filled.Schedule,
                        accentColor = DomainGesundheitColor,
                        onClick = { onOpenPracticalLab("clock") },
                        testTag = "companion_open_clock_lab"
                    )
                }

                item {
                    CompanionFeatureCard(
                        title = "Gefühle- & Wohlfühl-Check",
                        subtitle = "Wie geht es dir gerade? Erhalte sofort passende, beruhigende Tipps in Leichter Sprache.",
                        badge = "Selbstfürsorge",
                        icon = Icons.Filled.Favorite,
                        accentColor = DomainKommunikationColor,
                        onClick = { onOpenPracticalLab("emotion") },
                        testTag = "companion_open_emotion_lab"
                    )
                }
            }

            // TAB 2: SICHERHEIT — Dedicated calm safety & calm-down hub
            2 -> {
                item {
                    val hasSafetyCard = uiState.safetyCard != null && uiState.safetyCard.fullName.isNotBlank()
                    AccessibleCard(
                        modifier = Modifier
                            .fillMaxWidth()
                            .widthIn(max = 680.dp),
                        containerColor = MaterialTheme.colorScheme.secondaryContainer.copy(
                            alpha = if (a11y.highContrast) 1f else 0.45f
                        ),
                        accentBorderColor = if (a11y.highContrast) MaterialTheme.colorScheme.primary else DomainSicherheitColor
                    ) {
                        Text(
                            text = "SICHERHEIT & RUHE",
                            style = MaterialTheme.typography.labelMedium,
                            fontWeight = FontWeight.Bold,
                            color = if (a11y.highContrast) MaterialTheme.colorScheme.primary else DomainSicherheitColor
                        )
                        Spacer(Modifier.height(4.dp))
                        Text(
                            text = "Notfall-Karte, 112/110 & Beruhigung",
                            style = MaterialTheme.typography.titleLarge,
                            fontWeight = FontWeight.Bold
                        )
                        Spacer(Modifier.height(6.dp))
                        Text(
                            text = if (hasSafetyCard) {
                                "Deine persönliche Notfall-Karte ist gespeichert. Hier findest du Schnellwahl 112 & 110, deine Kontaktdaten in Großschrift, die 4-6 Atem-Übung und die 5-4-3-2-1 Ruhe-Hilfe."
                            } else {
                                "Lege deine persönliche Notfall-Karte an, erreiche schnell 112 oder 110 und nutze die geführte 4-6 Atem-Übung bei Unruhe."
                            },
                            style = MaterialTheme.typography.bodyLarge,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                        Spacer(Modifier.height(14.dp))
                        AccessiblePrimaryButton(
                            text = "Notfall- & Ruhe-Bereich öffnen",
                            onClick = onOpenSafetyToolkit,
                            icon = Icons.Filled.HealthAndSafety,
                            testTag = "companion_open_safety",
                            modifier = Modifier.fillMaxWidth()
                        )
                    }
                }
            }
        }

        item { Spacer(Modifier.height(24.dp)) }
    }
}

@Composable
private fun CompanionFeatureCard(
    title: String,
    subtitle: String,
    badge: String,
    icon: ImageVector,
    accentColor: Color,
    onClick: () -> Unit,
    testTag: String
) {
    val a11y = LocalAccessibilityUiConfig.current
    val tint = if (a11y.highContrast) MaterialTheme.colorScheme.primary else accentColor

    AccessibleCard(
        modifier = Modifier
            .fillMaxWidth()
            .widthIn(max = 680.dp)
            .testTag(testTag),
        onClick = onClick,
        accentBorderColor = tint.copy(alpha = if (a11y.highContrast) 1f else 0.55f)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            Icon(
                imageVector = icon,
                contentDescription = title,
                tint = tint,
                modifier = Modifier.align(Alignment.Top)
            )
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = badge.uppercase(),
                    style = MaterialTheme.typography.labelMedium,
                    fontWeight = FontWeight.Bold,
                    color = tint
                )
                Spacer(Modifier.height(2.dp))
                Text(
                    text = title,
                    style = MaterialTheme.typography.titleLarge,
                    color = MaterialTheme.colorScheme.onSurface
                )
                Spacer(Modifier.height(4.dp))
                Text(
                    text = subtitle,
                    style = MaterialTheme.typography.bodyLarge,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
            Icon(
                imageVector = Icons.AutoMirrored.Filled.ArrowForward,
                contentDescription = "$title öffnen",
                tint = MaterialTheme.colorScheme.primary
            )
        }
    }
}
