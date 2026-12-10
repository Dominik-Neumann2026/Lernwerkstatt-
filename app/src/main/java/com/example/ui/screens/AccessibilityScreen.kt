package com.example.ui.screens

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
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.VolumeUp
import androidx.compose.material.icons.filled.TouchApp
import androidx.compose.material.icons.filled.Visibility
import androidx.compose.material3.FilterChip
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Slider
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.engine.VoiceOption
import com.example.ui.components.AccessibleCard
import com.example.ui.components.AccessibleTabBar
import com.example.ui.components.AccessibleTabItem
import com.example.ui.components.SpeakButton
import com.example.ui.theme.LocalAccessibilityUiConfig
import com.example.viewmodel.LernWegUiState
import kotlin.math.roundToInt

@Composable
fun AccessibilityScreen(
    uiState: LernWegUiState,
    availableVoices: List<VoiceOption>,
    isSpeaking: Boolean,
    onUpdateSetting: (String, Any) -> Unit,
    onApplyPreset: (String) -> Unit,
    onSpeakSample: (String, Float, String) -> Unit,
    onStopSpeaking: () -> Unit
) {
    val a11y = LocalAccessibilityUiConfig.current
    val profile = uiState.profile
    val currentRate = profile.speechRate.toFloat().coerceIn(0.6f, 1.4f)
    val currentFontScale = profile.fontScale.toFloat().coerceIn(1.0f, 1.45f)

    var activeTab by rememberSaveable { mutableIntStateOf(0) }

    val a11yTabs = listOf(
        AccessibleTabItem("Sehen", Icons.Filled.Visibility, "a11y_tab_visual"),
        AccessibleTabItem("Vorlesen", Icons.AutoMirrored.Filled.VolumeUp, "a11y_tab_speech"),
        AccessibleTabItem("Bedienung", Icons.Filled.TouchApp, "a11y_tab_input")
    )

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .testTag("accessibility_screen_list"),
        contentPadding = PaddingValues(horizontal = 16.dp, vertical = 14.dp),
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
                    text = "Persönliche Lern-Hilfen",
                    style = MaterialTheme.typography.headlineMedium,
                    color = MaterialTheme.colorScheme.onBackground
                )
                Text(
                    text = "Alle Änderungen wirken sofort — wähle einfach einen Bereich aus.",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                AccessibleTabBar(
                    tabs = a11yTabs,
                    selectedIndex = activeTab,
                    onSelect = { activeTab = it }
                )
            }
        }

        when (activeTab) {
            // TAB 0: SEHEN & SCHNELL-PROFILE
            0 -> {
                item {
                    AccessibleCard(
                        modifier = Modifier
                            .fillMaxWidth()
                            .widthIn(max = 680.dp)
                    ) {
                        Text(
                            text = "Schnell-Profile",
                            style = MaterialTheme.typography.titleLarge
                        )
                        Spacer(Modifier.height(6.dp))
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            FilterChip(
                                selected = !profile.highContrast && !profile.largeButtons && !profile.alternativeInput,
                                onClick = { onApplyPreset("STANDARD") },
                                label = { Text("Standard") },
                                modifier = Modifier
                                    .weight(1f)
                                    .testTag("preset_standard")
                            )
                            FilterChip(
                                selected = profile.highContrast && profile.largeButtons,
                                onClick = { onApplyPreset("EXTRA_KLAR") },
                                label = { Text("Extra Klar") },
                                modifier = Modifier
                                    .weight(1f)
                                    .testTag("preset_extra_klar")
                            )
                        }
                        Spacer(Modifier.height(6.dp))
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            FilterChip(
                                selected = profile.autoRead && profile.ttsEnabled,
                                onClick = { onApplyPreset("VORLESEN") },
                                label = { Text("Vorlese-Modus") },
                                modifier = Modifier
                                    .weight(1f)
                                    .testTag("preset_vorlesen")
                            )
                            FilterChip(
                                selected = profile.alternativeInput,
                                onClick = { onApplyPreset("SCHALTER") },
                                label = { Text("Tasten-Hilfe") },
                                modifier = Modifier
                                    .weight(1f)
                                    .testTag("preset_schalter")
                            )
                        }
                    }
                }

                item {
                    AccessibleCard(
                        modifier = Modifier
                            .fillMaxWidth()
                            .widthIn(max = 680.dp)
                    ) {
                        Text(
                            text = "Schrift & Darstellung",
                            style = MaterialTheme.typography.titleLarge,
                            color = MaterialTheme.colorScheme.primary
                        )
                        Spacer(Modifier.height(10.dp))

                        Text(
                            text = "Schriftgröße: ${(currentFontScale * 100).roundToInt()} %",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold
                        )
                        Slider(
                            value = currentFontScale,
                            onValueChange = { newVal ->
                                val snapped = (newVal * 20f).roundToInt() / 20.0
                                onUpdateSetting("fontScale", snapped.coerceIn(1.0, 1.45))
                            },
                            valueRange = 1.0f..1.45f,
                            steps = 8,
                            modifier = Modifier.testTag("font_scale_slider")
                        )
                        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            FilterChip(
                                selected = currentFontScale <= 1.05f,
                                onClick = { onUpdateSetting("fontScale", 1.0) },
                                label = { Text("Normal") }
                            )
                            FilterChip(
                                selected = currentFontScale in 1.15f..1.28f,
                                onClick = { onUpdateSetting("fontScale", 1.2) },
                                label = { Text("Groß") }
                            )
                            FilterChip(
                                selected = currentFontScale >= 1.35f,
                                onClick = { onUpdateSetting("fontScale", 1.4) },
                                label = { Text("Sehr groß") }
                            )
                        }

                        Spacer(Modifier.height(10.dp))
                        HorizontalDivider()
                        Spacer(Modifier.height(8.dp))

                        A11yToggleRow(
                            title = "Hoher Kontrast",
                            description = "Sehr deutliche dunkle Schrift, klare Rahmen und starke Farben.",
                            checked = profile.highContrast,
                            onCheckedChange = { onUpdateSetting("highContrast", it) },
                            testTag = "toggle_high_contrast"
                        )
                        A11yToggleRow(
                            title = "Leichte Sprache bevorzugen",
                            description = "Zeigt kurze Sätze und einfache Aufgaben zuerst.",
                            checked = profile.simplifiedLanguage,
                            onCheckedChange = { onUpdateSetting("simplifiedLanguage", it) },
                            testTag = "toggle_simplified_language"
                        )
                        A11yToggleRow(
                            title = "Bildgestützte Erklärungen",
                            description = "Zeigt Beispielbilder und Schaubilder zu jeder Lerneinheit.",
                            checked = profile.pictureSupport,
                            onCheckedChange = { onUpdateSetting("pictureSupport", it) },
                            testTag = "toggle_picture_support"
                        )
                        A11yToggleRow(
                            title = "Reduzierte Animationen",
                            description = "Verzichtet auf unnötige Bewegungen für ein ruhiges Bild.",
                            checked = profile.reducedMotion,
                            onCheckedChange = { onUpdateSetting("reducedMotion", it) },
                            testTag = "toggle_reduced_motion"
                        )
                    }
                }
            }

            // TAB 1: VORLESEN & STIMME
            1 -> {
                item {
                    AccessibleCard(
                        modifier = Modifier
                            .fillMaxWidth()
                            .widthIn(max = 680.dp)
                    ) {
                        Text(
                            text = "Sprachausgabe & Tempo",
                            style = MaterialTheme.typography.titleLarge,
                            color = MaterialTheme.colorScheme.primary
                        )
                        Spacer(Modifier.height(8.dp))

                        A11yToggleRow(
                            title = "Vorlesefunktion aktivieren",
                            description = "Zeigt auf allen Seiten einen gut erreichbaren Vorlese-Knopf.",
                            checked = profile.ttsEnabled,
                            onCheckedChange = { onUpdateSetting("ttsEnabled", it) },
                            testTag = "toggle_tts_enabled"
                        )
                        A11yToggleRow(
                            title = "Aufgaben automatisch vorlesen",
                            description = "Liest neue Lerneinheiten und Übungsfragen sofort laut vor.",
                            checked = profile.autoRead,
                            onCheckedChange = { onUpdateSetting("autoRead", it) },
                            testTag = "toggle_auto_read"
                        )

                        Spacer(Modifier.height(10.dp))
                        Text(
                            text = "Lesegeschwindigkeit: ${speedLabel(currentRate)} (${(currentRate * 100).roundToInt()} %)",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold
                        )
                        Slider(
                            value = currentRate,
                            onValueChange = { newRate ->
                                val snapped = (newRate * 20f).roundToInt() / 20.0
                                onUpdateSetting("speechRate", snapped.coerceIn(0.6, 1.4))
                            },
                            valueRange = 0.6f..1.4f,
                            steps = 15,
                            modifier = Modifier.testTag("speech_rate_slider")
                        )
                        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            FilterChip(
                                selected = currentRate <= 0.78f,
                                onClick = { onUpdateSetting("speechRate", 0.7) },
                                label = { Text("Langsam") }
                            )
                            FilterChip(
                                selected = currentRate in 0.82f..1.02f,
                                onClick = { onUpdateSetting("speechRate", 0.9) },
                                label = { Text("Ruhig") }
                            )
                            FilterChip(
                                selected = currentRate >= 1.08f,
                                onClick = { onUpdateSetting("speechRate", 1.15) },
                                label = { Text("Flott") }
                            )
                        }

                        Spacer(Modifier.height(12.dp))
                        SpeakButton(
                            textToSpeak = "Hallo! So klingt die gewählte Stimme mit deiner eingestellten Lesegeschwindigkeit in LernWeg.",
                            ttsEnabled = true,
                            isSpeaking = isSpeaking,
                            onSpeak = { sample -> onSpeakSample(sample, currentRate, profile.selectedVoice) },
                            onStop = onStopSpeaking,
                            label = "Stimme jetzt testen",
                            testTag = "test_voice_button",
                            modifier = Modifier.fillMaxWidth()
                        )
                    }
                }

                item {
                    AccessibleCard(
                        modifier = Modifier
                            .fillMaxWidth()
                            .widthIn(max = 680.dp)
                    ) {
                        Text(
                            text = "Sprachstimme wählen",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold
                        )
                        Spacer(Modifier.height(8.dp))
                        availableVoices.forEach { voice ->
                            val isSelected = profile.selectedVoice == voice.id
                            Surface(
                                onClick = {
                                    onUpdateSetting("selectedVoice", voice.id)
                                    onSpeakSample("Hallo, das ist ${voice.displayLabel}.", currentRate, voice.id)
                                },
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(vertical = 4.dp)
                                    .testTag("voice_option_${voice.id.ifEmpty { "default" }}"),
                                shape = MaterialTheme.shapes.medium,
                                color = if (isSelected) {
                                    MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.6f)
                                } else {
                                    MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.4f)
                                },
                                border = BorderStroke(
                                    width = if (isSelected) 2.dp else 1.dp,
                                    color = if (isSelected) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.outline.copy(alpha = 0.5f)
                                )
                            ) {
                                Row(
                                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp),
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                                ) {
                                    RadioButton(
                                        selected = isSelected,
                                        onClick = {
                                            onUpdateSetting("selectedVoice", voice.id)
                                            onSpeakSample("Hallo, das ist ${voice.displayLabel}.", currentRate, voice.id)
                                        }
                                    )
                                    Column(modifier = Modifier.weight(1f)) {
                                        Text(
                                            text = voice.displayLabel,
                                            style = MaterialTheme.typography.bodyLarge,
                                            fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal
                                        )
                                        Text(
                                            text = voice.regionLabel,
                                            style = MaterialTheme.typography.labelMedium,
                                            color = MaterialTheme.colorScheme.onSurfaceVariant
                                        )
                                    }
                                }
                            }
                        }
                    }
                }
            }

            // TAB 2: BEDIENUNG & EINGABE
            2 -> {
                item {
                    AccessibleCard(
                        modifier = Modifier
                            .fillMaxWidth()
                            .widthIn(max = 680.dp)
                    ) {
                        Text(
                            text = "Bedienung & Eingabe",
                            style = MaterialTheme.typography.titleLarge,
                            color = MaterialTheme.colorScheme.primary
                        )
                        Spacer(Modifier.height(10.dp))

                        A11yToggleRow(
                            title = "Große Schaltflächen",
                            description = "Macht alle Knöpfe und Antwortfelder besonders groß und leicht treffbar.",
                            checked = profile.largeButtons,
                            onCheckedChange = { onUpdateSetting("largeButtons", it) },
                            testTag = "toggle_large_buttons"
                        )
                        A11yToggleRow(
                            title = "Einfache Navigation",
                            description = "Reduziert Neben-Elemente für eine besonders übersichtliche Oberfläche.",
                            checked = profile.simpleNavigation,
                            onCheckedChange = { onUpdateSetting("simpleNavigation", it) },
                            testTag = "toggle_simple_navigation"
                        )
                        A11yToggleRow(
                            title = "Alternative Eingabemöglichkeiten",
                            description = "Blendet bei Übungen Zahlen-Tasten (1 bis 4) und eine 2-Tasten-Schrittauswahl (Weiter / Auswählen) ein.",
                            checked = profile.alternativeInput,
                            onCheckedChange = { onUpdateSetting("alternativeInput", it) },
                            testTag = "toggle_alternative_input"
                        )
                    }
                }
            }
        }

        item { Spacer(Modifier.height(24.dp)) }
    }
}

@Composable
private fun A11yToggleRow(
    title: String,
    description: String,
    checked: Boolean,
    onCheckedChange: (Boolean) -> Unit,
    testTag: String
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Column(modifier = Modifier.weight(1f)) {
            Text(
                text = title,
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onSurface
            )
            Text(
                text = description,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
        Switch(
            checked = checked,
            onCheckedChange = onCheckedChange,
            modifier = Modifier.testTag(testTag)
        )
    }
}

private fun speedLabel(rate: Float): String = when {
    rate < 0.78f -> "Langsam"
    rate <= 1.02f -> "Ruhig"
    else -> "Flott"
}
