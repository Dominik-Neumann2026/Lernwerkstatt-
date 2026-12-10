package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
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
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.Backspace
import androidx.compose.material.icons.automirrored.filled.VolumeUp
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Clear
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Fullscreen
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.model.CommCard
import com.example.ui.components.AccessibleCard
import com.example.ui.components.AccessiblePrimaryButton
import com.example.ui.components.AccessibleSecondaryButton
import com.example.ui.components.iconForKey
import com.example.ui.theme.LocalAccessibilityUiConfig

private data class BuiltInAacCard(
    val id: String,
    val label: String,
    val spokenText: String,
    val category: String,
    val iconKey: String
)

private val AacCategories = listOf(
    "Alle",
    "Bedürfnisse",
    "Gefühle",
    "Gesundheit",
    "Unterwegs",
    "Hilfe & Grenzen",
    "Eigene Karten"
)

private val BuiltInAacCards = listOf(
    // Bedürfnisse
    BuiltInAacCard("b1", "Ja", "Ja, bitte.", "Bedürfnisse", "star"),
    BuiltInAacCard("b2", "Nein", "Nein, danke.", "Bedürfnisse", "shield"),
    BuiltInAacCard("b3", "Trinken", "Ich möchte bitte etwas trinken.", "Bedürfnisse", "heart"),
    BuiltInAacCard("b4", "Essen", "Ich habe Hunger und möchte etwas essen.", "Bedürfnisse", "home"),
    BuiltInAacCard("b5", "Toilette", "Ich muss bitte kurz zur Toilette.", "Bedürfnisse", "home"),
    BuiltInAacCard("b6", "Pause", "Ich brauche bitte kurz eine ruhige Pause.", "Bedürfnisse", "spark"),
    // Gefühle
    BuiltInAacCard("g1", "Mir geht es gut", "Mir geht es heute gut.", "Gefühle", "star"),
    BuiltInAacCard("g2", "Ich bin müde", "Ich bin gerade müde und brauche Ruhe.", "Gefühle", "heart"),
    BuiltInAacCard("g3", "Zu laut", "Es ist mir hier gerade zu laut.", "Gefühle", "shield"),
    BuiltInAacCard("g4", "Überfordert", "Es ist mir gerade zu viel. Bitte kurz warten.", "Gefühle", "chat"),
    BuiltInAacCard("g5", "Ich bin unsicher", "Ich bin unsicher und hätte gern Unterstützung.", "Gefühle", "chat"),
    BuiltInAacCard("g6", "Danke!", "Vielen Dank für deine Hilfe!", "Gefühle", "star"),
    // Gesundheit
    BuiltInAacCard("h1", "Schmerzen", "Ich habe Schmerzen.", "Gesundheit", "heart"),
    BuiltInAacCard("h2", "Kopfweh", "Mein Kopf tut mir weh.", "Gesundheit", "heart"),
    BuiltInAacCard("h3", "Mir ist schwindelig", "Mir ist schwindelig. Ich muss mich kurz hinsetzen.", "Gesundheit", "shield"),
    BuiltInAacCard("h4", "Medikamente", "Ich brauche meine Medikamente.", "Gesundheit", "heart"),
    BuiltInAacCard("h5", "Arzt / Hilfe", "Bitte hol medizinische Hilfe oder eine Begleitperson.", "Gesundheit", "shield"),
    BuiltInAacCard("h6", "Mir ist kalt / warm", "Mir ist gerade zu kalt oder zu warm.", "Gesundheit", "heart"),
    // Unterwegs & Einkauf
    BuiltInAacCard("u1", "Ich möchte zahlen", "Ich möchte bitte bezahlen.", "Unterwegs", "money"),
    BuiltInAacCard("u2", "Wie viel kostet das?", "Entschuldigung, wie viel kostet das bitte?", "Unterwegs", "money"),
    BuiltInAacCard("u3", "Wo ist ...?", "Entschuldigung, wo finde ich das bitte?", "Unterwegs", "bus"),
    BuiltInAacCard("u4", "Nach Hause", "Ich möchte jetzt gern nach Hause.", "Unterwegs", "home"),
    BuiltInAacCard("u5", "Aussteigen", "Ich möchte an der nächsten Haltestelle aussteigen.", "Unterwegs", "bus"),
    BuiltInAacCard("u6", "Mit Karte zahlen", "Ich möchte gern mit Karte bezahlen.", "Unterwegs", "money"),
    // Hilfe & Grenzen
    BuiltInAacCard("s1", "Bitte langsamer", "Bitte sprechen Sie langsamer und in kurzen Sätzen.", "Hilfe & Grenzen", "chat"),
    BuiltInAacCard("s2", "Nicht verstanden", "Ich habe das nicht verstanden. Bitte noch einmal erklären.", "Hilfe & Grenzen", "chat"),
    BuiltInAacCard("s3", "Bitte Hilfe", "Entschuldigung, können Sie mir bitte helfen?", "Hilfe & Grenzen", "shield"),
    BuiltInAacCard("s4", "Stopp — das möchte ich nicht", "Stopp! Das möchte ich nicht.", "Hilfe & Grenzen", "shield"),
    BuiltInAacCard("s5", "Mehr Zeit bitte", "Bitte geben Sie mir kurz einen Moment Zeit.", "Hilfe & Grenzen", "spark"),
    BuiltInAacCard("s6", "Aufschreiben", "Können Sie das bitte kurz für mich aufschreiben?", "Hilfe & Grenzen", "book")
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CommunicationBoardScreen(
    customCards: List<CommCard>,
    isSpeaking: Boolean,
    onCreateCustomCard: (label: String, spokenText: String, category: String, iconKey: String) -> Unit,
    onDeleteCustomCard: (String) -> Unit,
    onSpeak: (String) -> Unit,
    onStopSpeaking: () -> Unit,
    onBack: () -> Unit
) {
    val a11y = LocalAccessibilityUiConfig.current
    var selectedCategory by remember { mutableStateOf("Alle") }
    var instantSpeakMode by remember { mutableStateOf(true) }
    val sentenceParts = remember { mutableStateListOf<String>() }
    var fullScreenText by remember { mutableStateOf<String?>(null) }
    var showCreateDialog by remember { mutableStateOf(false) }

    val combinedSentence = sentenceParts.joinToString(" ")

    val visibleBuiltIn = remember(selectedCategory) {
        if (selectedCategory == "Eigene Karten") emptyList()
        else if (selectedCategory == "Alle") BuiltInAacCards
        else BuiltInAacCards.filter { it.category == selectedCategory }
    }
    val visibleCustom = remember(selectedCategory, customCards) {
        if (selectedCategory == "Alle" || selectedCategory == "Eigene Karten") customCards
        else customCards.filter { it.category == selectedCategory }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Kommunikations-Tafel (UK)") },
                navigationIcon = {
                    IconButton(
                        onClick = {
                            onStopSpeaking()
                            onBack()
                        },
                        modifier = Modifier.testTag("aac_back_button")
                    ) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Zurück")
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
                .testTag("aac_board_list"),
            contentPadding = PaddingValues(horizontal = 16.dp, vertical = 12.dp),
            verticalArrangement = Arrangement.spacedBy(a11y.sectionSpacing),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // 1. Sentence Strip + Speak / Fullscreen controls
            item {
                AccessibleCard(
                    modifier = Modifier
                        .fillMaxWidth()
                        .widthIn(max = 700.dp),
                    containerColor = MaterialTheme.colorScheme.primaryContainer.copy(
                        alpha = if (a11y.highContrast) 1f else 0.55f
                    ),
                    accentBorderColor = MaterialTheme.colorScheme.primary
                ) {
                    Text(
                        text = "Satz-Leiste",
                        style = MaterialTheme.typography.labelLarge,
                        color = MaterialTheme.colorScheme.primary
                    )
                    Spacer(Modifier.height(6.dp))
                    Text(
                        text = combinedSentence.ifBlank {
                            "Tippe unten auf eine Karte, um sie laut vorlesen zu lassen oder einen Satz zusammenzustellen."
                        },
                        style = MaterialTheme.typography.titleLarge,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    Spacer(Modifier.height(12.dp))
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        AccessiblePrimaryButton(
                            text = if (isSpeaking) "Stopp" else "Sprechen",
                            onClick = {
                                if (isSpeaking) onStopSpeaking()
                                else if (combinedSentence.isNotBlank()) onSpeak(combinedSentence)
                            },
                            enabled = combinedSentence.isNotBlank() || isSpeaking,
                            icon = Icons.AutoMirrored.Filled.VolumeUp,
                            testTag = "aac_speak_sentence",
                            modifier = Modifier.weight(1f)
                        )
                        AccessibleSecondaryButton(
                            text = "Groß zeigen",
                            onClick = {
                                if (combinedSentence.isNotBlank()) {
                                    fullScreenText = combinedSentence
                                }
                            },
                            enabled = combinedSentence.isNotBlank(),
                            icon = Icons.Filled.Fullscreen,
                            testTag = "aac_show_fullscreen",
                            modifier = Modifier.weight(1f)
                        )
                    }
                    if (sentenceParts.isNotEmpty()) {
                        Spacer(Modifier.height(8.dp))
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            AccessibleSecondaryButton(
                                text = "Zurück",
                                onClick = { if (sentenceParts.isNotEmpty()) sentenceParts.removeAt(sentenceParts.lastIndex) },
                                icon = Icons.AutoMirrored.Filled.Backspace,
                                testTag = "aac_undo_word",
                                modifier = Modifier.weight(1f)
                            )
                            AccessibleSecondaryButton(
                                text = "Leeren",
                                onClick = { sentenceParts.clear() },
                                icon = Icons.Filled.Clear,
                                testTag = "aac_clear_sentence",
                                modifier = Modifier.weight(1f)
                            )
                        }
                    }
                    Spacer(Modifier.height(10.dp))
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "Karte beim Antippen direkt vorlesen",
                            style = MaterialTheme.typography.bodyMedium,
                            modifier = Modifier.weight(1f)
                        )
                        Switch(
                            checked = instantSpeakMode,
                            onCheckedChange = { instantSpeakMode = it },
                            modifier = Modifier.testTag("aac_instant_speak_switch")
                        )
                    }
                }
            }

            // 2. Category Chips + Add Custom Card button
            item {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .widthIn(max = 700.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        items(AacCategories) { category ->
                            FilterChip(
                                selected = selectedCategory == category,
                                onClick = { selectedCategory = category },
                                label = { Text(category) },
                                modifier = Modifier.testTag("aac_cat_$category")
                            )
                        }
                    }

                    AccessibleSecondaryButton(
                        text = "Eigene Sprach-Karte erstellen",
                        onClick = { showCreateDialog = true },
                        icon = Icons.Filled.Add,
                        testTag = "aac_add_custom_card",
                        modifier = Modifier.fillMaxWidth()
                    )
                }
            }

            // 3. Custom User Cards
            if (visibleCustom.isNotEmpty()) {
                item {
                    Text(
                        text = "Deine eigenen Karten (${visibleCustom.size})",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier
                            .fillMaxWidth()
                            .widthIn(max = 700.dp)
                    )
                }
                items(visibleCustom.chunked(2), key = { row -> row.joinToString("_") { it.id } }) { pair ->
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .widthIn(max = 700.dp),
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        pair.forEach { card ->
                            AacCardTile(
                                label = card.label,
                                spokenText = card.spokenText,
                                iconKey = card.iconKey,
                                isCustom = true,
                                onTap = {
                                    sentenceParts += card.spokenText
                                    if (instantSpeakMode) onSpeak(card.spokenText)
                                },
                                onDelete = { onDeleteCustomCard(card.id) },
                                modifier = Modifier.weight(1f)
                            )
                        }
                        if (pair.size == 1) Spacer(Modifier.weight(1f))
                    }
                }
            }

            // 4. Built-in AAC Symbol Cards (2-column accessible grid)
            items(visibleBuiltIn.chunked(2), key = { row -> row.joinToString("_") { it.id } }) { pair ->
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .widthIn(max = 700.dp),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    pair.forEach { card ->
                        AacCardTile(
                            label = card.label,
                            spokenText = card.spokenText,
                            iconKey = card.iconKey,
                            isCustom = false,
                            onTap = {
                                sentenceParts += card.spokenText
                                if (instantSpeakMode) onSpeak(card.spokenText)
                            },
                            onDelete = null,
                            modifier = Modifier.weight(1f)
                        )
                    }
                    if (pair.size == 1) Spacer(Modifier.weight(1f))
                }
            }

            item { Spacer(Modifier.height(24.dp)) }
        }
    }

    if (fullScreenText != null) {
        AlertDialog(
            onDismissRequest = { fullScreenText = null },
            title = { Text("Großanzeige zum Vorzeigen") },
            text = {
                Column(
                    modifier = Modifier.fillMaxWidth(),
                    verticalArrangement = Arrangement.spacedBy(14.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(
                        text = fullScreenText.orEmpty(),
                        style = MaterialTheme.typography.headlineMedium,
                        fontWeight = FontWeight.Bold,
                        textAlign = TextAlign.Center,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    AccessiblePrimaryButton(
                        text = "Laut vorlesen",
                        onClick = { onSpeak(fullScreenText.orEmpty()) },
                        icon = Icons.AutoMirrored.Filled.VolumeUp,
                        modifier = Modifier.fillMaxWidth()
                    )
                }
            },
            confirmButton = {
                TextButton(onClick = { fullScreenText = null }) {
                    Text("Schließen")
                }
            }
        )
    }

    if (showCreateDialog) {
        CreateAacCardDialog(
            onDismiss = { showCreateDialog = false },
            onSave = { label, spoken, category ->
                onCreateCustomCard(label, spoken, category, "chat")
                showCreateDialog = false
            }
        )
    }
}

@Composable
private fun AacCardTile(
    label: String,
    spokenText: String,
    iconKey: String,
    isCustom: Boolean,
    onTap: () -> Unit,
    onDelete: (() -> Unit)?,
    modifier: Modifier = Modifier
) {
    val a11y = LocalAccessibilityUiConfig.current
    Surface(
        onClick = onTap,
        modifier = modifier
            .defaultMinSize(minHeight = if (a11y.largeButtons) 118.dp else 96.dp)
            .testTag("aac_tile_$label"),
        shape = MaterialTheme.shapes.large,
        color = if (isCustom) {
            MaterialTheme.colorScheme.secondaryContainer.copy(alpha = if (a11y.highContrast) 1f else 0.7f)
        } else {
            MaterialTheme.colorScheme.surface
        },
        border = BorderStroke(
            width = a11y.cardBorderWidth,
            color = if (isCustom) MaterialTheme.colorScheme.secondary else MaterialTheme.colorScheme.outline
        )
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(12.dp),
            verticalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(
                    imageVector = iconForKey(iconKey),
                    contentDescription = null,
                    tint = MaterialTheme.colorScheme.primary,
                    modifier = Modifier.size(26.dp)
                )
                if (onDelete != null) {
                    IconButton(
                        onClick = onDelete,
                        modifier = Modifier.size(36.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Filled.Delete,
                            contentDescription = "Eigene Karte löschen",
                            modifier = Modifier.size(18.dp)
                        )
                    }
                }
            }
            Text(
                text = label,
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onSurface
            )
            if (spokenText != label) {
                Text(
                    text = spokenText,
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    maxLines = 2
                )
            }
        }
    }
}

@Composable
private fun CreateAacCardDialog(
    onDismiss: () -> Unit,
    onSave: (label: String, spokenText: String, category: String) -> Unit
) {
    var label by remember { mutableStateOf("") }
    var spokenText by remember { mutableStateOf("") }
    var category by remember { mutableStateOf("Eigene Karten") }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text("Eigene Sprach-Karte erstellen") },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                OutlinedTextField(
                    value = label,
                    onValueChange = { label = it.take(60) },
                    label = { Text("Kurzer Titel (z. B. Kaffee ohne Milch)") },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth()
                )
                OutlinedTextField(
                    value = spokenText,
                    onValueChange = { spokenText = it.take(240) },
                    label = { Text("Ganzer Satz zum Vorlesen") },
                    minLines = 2,
                    modifier = Modifier.fillMaxWidth()
                )
                LazyRow(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                    items(listOf("Eigene Karten", "Bedürfnisse", "Unterwegs", "Hilfe & Grenzen")) { cat ->
                        FilterChip(
                            selected = category == cat,
                            onClick = { category = cat },
                            label = { Text(cat) }
                        )
                    }
                }
            }
        },
        confirmButton = {
            TextButton(
                onClick = {
                    if (label.isNotBlank()) {
                        onSave(label, spokenText.ifBlank { label }, category)
                    }
                },
                enabled = label.isNotBlank()
            ) {
                Text("Speichern")
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) {
                Text("Abbrechen")
            }
        }
    )
}
