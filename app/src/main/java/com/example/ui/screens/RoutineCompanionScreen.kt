package com.example.ui.screens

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
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.EmojiEvents
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.model.EverydayRoutine
import com.example.ui.components.AccessibleCard
import com.example.ui.components.AccessiblePrimaryButton
import com.example.ui.components.AccessibleSecondaryButton
import com.example.ui.components.SpeakButton
import com.example.ui.theme.LocalAccessibilityUiConfig
import com.example.ui.theme.SuccessGreen

private data class ActiveRoutineRunner(
    val title: String,
    val timeOfDay: String,
    val steps: List<String>,
    val customRoutine: EverydayRoutine?
)

private val BuiltInRoutines = listOf(
    EverydayRoutine(
        id = "tpl_morgen",
        title = "Entspannte Morgen-Routine",
        timeOfDay = "Morgens",
        steps = listOf(
            "In Ruhe aufstehen und ein großes Glas Wasser trinken.",
            "Gesicht waschen und Zähne gründlich putzen.",
            "Kurz aus dem Fenster schauen und passende Kleidung anziehen.",
            "In Ruhe frühstücken und ggf. Morgen-Medikamente prüfen.",
            "Tagesplan prüfen: Schlüssel, Handy und Tasche bereitlegen."
        )
    ),
    EverydayRoutine(
        id = "tpl_einkauf",
        title = "Sicher einkaufen gehen",
        timeOfDay = "Unterwegs",
        steps = listOf(
            "Einkaufsliste, Stoffbeutel und Geld oder Karte einpacken.",
            "Im Laden der Reihe nach die Sachen von der Liste in den Korb legen.",
            "An der Kasse Waren ruhig aufs Band legen und bezahlen.",
            "Wechselgeld oder Karte und Kassenbon sicher verstauen.",
            "Zuhause gekühlte Lebensmittel direkt in den Kühlschrank räumen."
        )
    ),
    EverydayRoutine(
        id = "tpl_bus_bahn",
        title = "Mit Bus & Bahn unterwegs",
        timeOfDay = "Unterwegs",
        steps = listOf(
            "Liniennummer, Richtung und Abfahrtszeit prüfen.",
            "Gültige Fahrkarte oder Schwerbehindertenausweis griffbereit halten.",
            "An der Haltestelle mit sicherem Abstand zur Kante warten.",
            "Im Bus einen sicheren Platz wählen und auf die Haltestellen-Anzeige achten.",
            "Rechtzeitig vor der Ziel-Haltestelle die Stopp-Taste drücken."
        )
    ),
    EverydayRoutine(
        id = "tpl_kueche",
        title = "Kochen & Küche sicher abschließen",
        timeOfDay = "Zuhause",
        steps = listOf(
            "Zuerst Hände gründlich mit Seife waschen.",
            "Alle Zutaten und Werkzeuge ruhig bereitlegen.",
            "Pfannengriffe immer nach innen drehen, weg von der Kante.",
            "Nach dem Kochen prüfen: Sind alle Herdplatten und der Ofen auf 0?",
            "Arbeitsfläche abwischen und Geschirr wegräumen."
        )
    ),
    EverydayRoutine(
        id = "tpl_abend",
        title = "Ruhige Abend-Routine",
        timeOfDay = "Abends",
        steps = listOf(
            "Wichtige Sachen für morgen (Schlüssel, Tasche, Kleidung) bereitlegen.",
            "Kurz 5 Minuten lüften und danach Fenster schließen.",
            "Zähne putzen und gemütliche Schlafkleidung anziehen.",
            "Handy leise stellen und zum Laden legen.",
            "Drei ruhige Atemzüge nehmen und entspannt schlafen gehen."
        )
    )
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun RoutineCompanionScreen(
    customRoutines: List<EverydayRoutine>,
    ttsEnabled: Boolean,
    autoRead: Boolean,
    isSpeaking: Boolean,
    onCreateRoutine: (title: String, timeOfDay: String, steps: List<String>) -> Unit,
    onCompleteCustomRoutine: (EverydayRoutine) -> Unit,
    onCompleteTemplateRoutine: (String) -> Unit,
    onDeleteRoutine: (String) -> Unit,
    onSpeak: (String) -> Unit,
    onStopSpeaking: () -> Unit,
    onBack: () -> Unit
) {
    val a11y = LocalAccessibilityUiConfig.current
    var activeRunner by remember { mutableStateOf<ActiveRoutineRunner?>(null) }
    var currentStepIndex by remember { mutableIntStateOf(0) }
    var runnerFinished by remember { mutableStateOf(false) }
    var showCreateDialog by remember { mutableStateOf(false) }

    val runner = activeRunner
    LaunchedEffect(runner?.title, currentStepIndex, runnerFinished, autoRead, ttsEnabled) {
        if (runner != null && !runnerFinished && autoRead && ttsEnabled) {
            val stepText = runner.steps.getOrNull(currentStepIndex).orEmpty()
            if (stepText.isNotBlank()) {
                onSpeak("Schritt ${currentStepIndex + 1} von ${runner.steps.size}: $stepText")
            }
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = runner?.title ?: "Schritt-für-Schritt-Routinen",
                        style = MaterialTheme.typography.titleLarge
                    )
                },
                navigationIcon = {
                    IconButton(
                        onClick = {
                            onStopSpeaking()
                            if (runner != null) {
                                activeRunner = null
                                runnerFinished = false
                                currentStepIndex = 0
                            } else {
                                onBack()
                            }
                        },
                        modifier = Modifier.testTag("routine_back_button")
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
        if (runner != null) {
            GuidedRoutineRunnerView(
                runner = runner,
                currentStepIndex = currentStepIndex,
                finished = runnerFinished,
                ttsEnabled = ttsEnabled,
                isSpeaking = isSpeaking,
                onPrevious = {
                    onStopSpeaking()
                    if (currentStepIndex > 0) currentStepIndex--
                },
                onNextOrFinish = {
                    onStopSpeaking()
                    if (currentStepIndex + 1 < runner.steps.size) {
                        currentStepIndex++
                    } else {
                        runnerFinished = true
                        if (runner.customRoutine != null) {
                            onCompleteCustomRoutine(runner.customRoutine)
                        } else {
                            onCompleteTemplateRoutine(runner.title)
                        }
                    }
                },
                onRestart = {
                    currentStepIndex = 0
                    runnerFinished = false
                },
                onCloseRunner = {
                    onStopSpeaking()
                    activeRunner = null
                    runnerFinished = false
                    currentStepIndex = 0
                },
                onSpeak = onSpeak,
                onStopSpeaking = onStopSpeaking,
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding)
            )
            return@Scaffold
        }

        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .testTag("routines_list"),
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
                        text = "Tippe auf eine Routine, um jeden Schritt einzeln und ganz ruhig abzuhaken.",
                        style = MaterialTheme.typography.bodyLarge,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    AccessiblePrimaryButton(
                        text = "Eigene Alltags-Routine erstellen",
                        onClick = { showCreateDialog = true },
                        icon = Icons.Filled.Add,
                        testTag = "routine_create_button",
                        modifier = Modifier.fillMaxWidth()
                    )
                }
            }

            if (customRoutines.isNotEmpty()) {
                item {
                    Text(
                        text = "Deine eigenen Routinen (${customRoutines.size})",
                        style = MaterialTheme.typography.titleLarge,
                        modifier = Modifier
                            .fillMaxWidth()
                            .widthIn(max = 680.dp)
                    )
                }
                items(customRoutines, key = { it.id }) { routine ->
                    RoutineOverviewCard(
                        routine = routine,
                        isCustom = true,
                        onStart = {
                            currentStepIndex = 0
                            runnerFinished = false
                            activeRunner = ActiveRoutineRunner(
                                title = routine.title,
                                timeOfDay = routine.timeOfDay,
                                steps = routine.steps,
                                customRoutine = routine
                            )
                        },
                        onDelete = { onDeleteRoutine(routine.id) }
                    )
                }
            }

            item {
                Text(
                    text = "Bewährte Alltags-Vorlagen",
                    style = MaterialTheme.typography.titleLarge,
                    modifier = Modifier
                        .fillMaxWidth()
                        .widthIn(max = 680.dp)
                )
            }

            items(BuiltInRoutines, key = { it.id }) { routine ->
                RoutineOverviewCard(
                    routine = routine,
                    isCustom = false,
                    onStart = {
                        currentStepIndex = 0
                        runnerFinished = false
                        activeRunner = ActiveRoutineRunner(
                            title = routine.title,
                            timeOfDay = routine.timeOfDay,
                            steps = routine.steps,
                            customRoutine = null
                        )
                    },
                    onDelete = null
                )
            }

            item { Spacer(Modifier.height(24.dp)) }
        }
    }

    if (showCreateDialog) {
        CreateRoutineDialog(
            onDismiss = { showCreateDialog = false },
            onSave = { title, timeOfDay, steps ->
                onCreateRoutine(title, timeOfDay, steps)
                showCreateDialog = false
            }
        )
    }
}

@Composable
private fun RoutineOverviewCard(
    routine: EverydayRoutine,
    isCustom: Boolean,
    onStart: () -> Unit,
    onDelete: (() -> Unit)?
) {
    AccessibleCard(
        modifier = Modifier
            .fillMaxWidth()
            .widthIn(max = 680.dp)
            .testTag("routine_card_${routine.id}")
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = "${routine.timeOfDay} • ${routine.steps.size} Schritte",
                    style = MaterialTheme.typography.labelMedium,
                    color = MaterialTheme.colorScheme.primary
                )
                Text(
                    text = routine.title,
                    style = MaterialTheme.typography.titleLarge
                )
                if (isCustom && routine.completedCount > 0) {
                    Text(
                        text = "Schon ${routine.completedCount}x erfolgreich durchgeführt",
                        style = MaterialTheme.typography.bodyMedium,
                        color = SuccessGreen
                    )
                }
            }
            if (onDelete != null) {
                IconButton(onClick = onDelete) {
                    Icon(Icons.Filled.Delete, contentDescription = "Routine löschen")
                }
            }
        }
        Spacer(Modifier.height(10.dp))
        routine.steps.take(3).forEachIndexed { idx, step ->
            Text(
                text = "${idx + 1}. $step",
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
        if (routine.steps.size > 3) {
            Text(
                text = "+ ${routine.steps.size - 3} weitere Schritte",
                style = MaterialTheme.typography.labelMedium,
                color = MaterialTheme.colorScheme.primary
            )
        }
        Spacer(Modifier.height(12.dp))
        AccessiblePrimaryButton(
            text = "Schritt für Schritt starten",
            onClick = onStart,
            icon = Icons.Filled.PlayArrow,
            testTag = "start_routine_${routine.id}",
            modifier = Modifier.fillMaxWidth()
        )
    }
}

@Composable
private fun GuidedRoutineRunnerView(
    runner: ActiveRoutineRunner,
    currentStepIndex: Int,
    finished: Boolean,
    ttsEnabled: Boolean,
    isSpeaking: Boolean,
    onPrevious: () -> Unit,
    onNextOrFinish: () -> Unit,
    onRestart: () -> Unit,
    onCloseRunner: () -> Unit,
    onSpeak: (String) -> Unit,
    onStopSpeaking: () -> Unit,
    modifier: Modifier = Modifier
) {
    LazyColumn(
        modifier = modifier.testTag("guided_routine_runner"),
        contentPadding = PaddingValues(horizontal = 16.dp, vertical = 16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        if (finished) {
            item {
                AccessibleCard(
                    modifier = Modifier
                        .fillMaxWidth()
                        .widthIn(max = 620.dp),
                    containerColor = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.65f),
                    accentBorderColor = SuccessGreen
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Filled.EmojiEvents,
                            contentDescription = "Routine abgeschlossen",
                            tint = MaterialTheme.colorScheme.secondary,
                            modifier = Modifier.size(40.dp)
                        )
                        Column {
                            Text(
                                text = "Routine geschafft!",
                                style = MaterialTheme.typography.headlineMedium
                            )
                            Text(
                                text = "${runner.title} • +2 Lern-Sterne",
                                style = MaterialTheme.typography.titleMedium,
                                color = MaterialTheme.colorScheme.primary
                            )
                        }
                    }
                    Spacer(Modifier.height(12.dp))
                    Text(
                        text = "Klasse! Du hast alle ${runner.steps.size} Schritte selbstständig und in Ruhe gemeistert.",
                        style = MaterialTheme.typography.bodyLarge
                    )
                    Spacer(Modifier.height(16.dp))
                    AccessiblePrimaryButton(
                        text = "Zurück zu allen Routinen",
                        onClick = onCloseRunner,
                        modifier = Modifier.fillMaxWidth()
                    )
                    Spacer(Modifier.height(8.dp))
                    AccessibleSecondaryButton(
                        text = "Noch einmal durchgehen",
                        onClick = onRestart,
                        modifier = Modifier.fillMaxWidth()
                    )
                }
            }
            return@LazyColumn
        }

        val currentStep = runner.steps.getOrElse(currentStepIndex) { "" }
        val progress = (currentStepIndex + 1).toFloat() / runner.steps.size.coerceAtLeast(1).toFloat()

        item {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .widthIn(max = 640.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Text(
                    text = "Schritt ${currentStepIndex + 1} von ${runner.steps.size}",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.primary
                )
                LinearProgressIndicator(
                    progress = { progress },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(12.dp)
                        .clip(MaterialTheme.shapes.small)
                )
            }
        }

        item {
            AccessibleCard(
                modifier = Modifier
                    .fillMaxWidth()
                    .widthIn(max = 640.dp),
                accentBorderColor = MaterialTheme.colorScheme.primary
            ) {
                Surface(
                    shape = MaterialTheme.shapes.small,
                    color = MaterialTheme.colorScheme.primaryContainer
                ) {
                    Text(
                        text = "Jetzt dran",
                        style = MaterialTheme.typography.labelLarge,
                        color = MaterialTheme.colorScheme.onPrimaryContainer,
                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 4.dp)
                    )
                }
                Spacer(Modifier.height(14.dp))
                Text(
                    text = currentStep,
                    style = MaterialTheme.typography.headlineMedium,
                    color = MaterialTheme.colorScheme.onSurface
                )
                Spacer(Modifier.height(16.dp))
                SpeakButton(
                    textToSpeak = "Schritt ${currentStepIndex + 1}: $currentStep",
                    ttsEnabled = ttsEnabled,
                    isSpeaking = isSpeaking,
                    onSpeak = onSpeak,
                    onStop = onStopSpeaking,
                    label = "Schritt vorlesen",
                    testTag = "routine_speak_step",
                    modifier = Modifier.fillMaxWidth()
                )
            }
        }

        item {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .widthIn(max = 640.dp),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                if (currentStepIndex > 0) {
                    AccessibleSecondaryButton(
                        text = "Zurück",
                        onClick = onPrevious,
                        testTag = "routine_prev_step",
                        modifier = Modifier.weight(1f)
                    )
                }
                AccessiblePrimaryButton(
                    text = if (currentStepIndex + 1 < runner.steps.size) "Erledigt — Weiter" else "Routine abschließen",
                    onClick = onNextOrFinish,
                    icon = if (currentStepIndex + 1 < runner.steps.size) Icons.AutoMirrored.Filled.ArrowForward else Icons.Filled.CheckCircle,
                    testTag = "routine_next_step",
                    modifier = Modifier.weight(1.4f)
                )
            }
        }
    }
}

@Composable
private fun CreateRoutineDialog(
    onDismiss: () -> Unit,
    onSave: (title: String, timeOfDay: String, steps: List<String>) -> Unit
) {
    var title by remember { mutableStateOf("") }
    var timeOfDay by remember { mutableStateOf("Alltag") }
    var stepsMultiline by remember { mutableStateOf("") }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text("Eigene Routine anlegen") },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                OutlinedTextField(
                    value = title,
                    onValueChange = { title = it.take(100) },
                    label = { Text("Name (z. B. Sporttasche packen)") },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth()
                )
                LazyRow(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                    items(listOf("Morgens", "Unterwegs", "Zuhause", "Abends", "Alltag")) { slot ->
                        FilterChip(
                            selected = timeOfDay == slot,
                            onClick = { timeOfDay = slot },
                            label = { Text(slot) }
                        )
                    }
                }
                OutlinedTextField(
                    value = stepsMultiline,
                    onValueChange = { stepsMultiline = it },
                    label = { Text("Schritte (ein Schritt pro Zeile)") },
                    placeholder = { Text("Trinkflasche einpacken\nSportschuhe einpacken\nHandtuch einpacken") },
                    minLines = 4,
                    modifier = Modifier.fillMaxWidth()
                )
            }
        },
        confirmButton = {
            val parsedSteps = stepsMultiline.lines().map { it.trim() }.filter { it.isNotEmpty() }
            TextButton(
                onClick = { onSave(title, timeOfDay, parsedSteps) },
                enabled = title.isNotBlank() && parsedSteps.isNotEmpty()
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
