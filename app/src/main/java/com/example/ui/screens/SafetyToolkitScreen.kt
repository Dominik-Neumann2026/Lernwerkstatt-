package com.example.ui.screens

import android.content.Intent
import android.net.Uri
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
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
import androidx.compose.material.icons.filled.Call
import androidx.compose.material.icons.filled.CheckBox
import androidx.compose.material.icons.filled.CheckBoxOutlineBlank
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.Fullscreen
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Save
import androidx.compose.material.icons.filled.StopCircle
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
import androidx.compose.runtime.mutableStateMapOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.model.SafetyCard
import com.example.ui.components.AccessibleCard
import com.example.ui.components.AccessiblePrimaryButton
import com.example.ui.components.AccessibleSecondaryButton
import com.example.ui.components.SpeakButton
import com.example.ui.theme.DomainDigitalColor
import com.example.ui.theme.DomainGesundheitColor
import com.example.ui.theme.DomainSicherheitColor
import com.example.ui.theme.LocalAccessibilityUiConfig
import com.example.ui.theme.SuccessGreen
import kotlinx.coroutines.delay
import kotlin.math.min

private enum class SafetyTab(val label: String) {
    EMERGENCY("Notfall-Karte & Hilfe"),
    CALM_DOWN("4-6 Atem-Übung & Ruhe")
}

private enum class BreathPhase(val title: String, val spoken: String, val seconds: Int, val targetScale: Float) {
    INHALE("Ruhig einatmen", "Langsam durch die Nase einatmen.", 4, 0.92f),
    HOLD("Kurz halten", "Kurz ruhig halten.", 2, 0.92f),
    EXHALE("Langsam ausatmen", "Ganz langsam und entspannt ausatmen.", 6, 0.48f)
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SafetyToolkitScreen(
    safetyCard: SafetyCard?,
    defaultLearnerName: String,
    ttsEnabled: Boolean,
    isSpeaking: Boolean,
    onSaveSafetyCard: (
        fullName: String,
        addressInfo: String,
        contactOneName: String,
        contactOnePhone: String,
        contactTwoName: String,
        contactTwoPhone: String,
        medicalNote: String,
        supportNote: String
    ) -> Unit,
    onCompleteCalmSession: () -> Unit,
    onSpeak: (String) -> Unit,
    onStopSpeaking: () -> Unit,
    onBack: () -> Unit
) {
    val context = LocalContext.current
    val a11y = LocalAccessibilityUiConfig.current
    var activeTab by remember { mutableStateOf(SafetyTab.EMERGENCY) }
    var editingCard by remember { mutableStateOf(false) }
    var showFullScreenCard by remember { mutableStateOf(false) }

    fun openDialer(phoneNumber: String) {
        val clean = phoneNumber.filter { it.isDigit() || it == '+' }
        if (clean.isNotEmpty()) {
            runCatching {
                val intent = Intent(Intent.ACTION_DIAL, Uri.parse("tel:$clean"))
                context.startActivity(intent)
            }
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Sicherheit & Beruhigung") },
                navigationIcon = {
                    IconButton(
                        onClick = {
                            onStopSpeaking()
                            onBack()
                        },
                        modifier = Modifier.testTag("safety_back_button")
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
                .testTag("safety_toolkit_list"),
            contentPadding = PaddingValues(horizontal = 16.dp, vertical = 12.dp),
            verticalArrangement = Arrangement.spacedBy(a11y.sectionSpacing),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            item {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .widthIn(max = 680.dp),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    SafetyTab.entries.forEach { tab ->
                        FilterChip(
                            selected = activeTab == tab,
                            onClick = { activeTab = tab },
                            label = { Text(tab.label) },
                            modifier = Modifier
                                .weight(1f)
                                .testTag("safety_tab_${tab.name.lowercase()}")
                        )
                    }
                }
            }

            if (activeTab == SafetyTab.EMERGENCY) {
                // 1. Emergency Quick Dial (opens dialer safely, never auto-dials)
                item {
                    AccessibleCard(
                        modifier = Modifier
                            .fillMaxWidth()
                            .widthIn(max = 680.dp),
                        accentBorderColor = DomainSicherheitColor
                    ) {
                        Text(
                            text = "Schnelle Hilfe im Notfall",
                            style = MaterialTheme.typography.titleLarge,
                            color = DomainSicherheitColor
                        )
                        Spacer(Modifier.height(6.dp))
                        Text(
                            text = "Die Knöpfe öffnen das Telefon mit der Nummer — du bestätigst den Anruf immer selbst.",
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                        Spacer(Modifier.height(12.dp))
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            AccessiblePrimaryButton(
                                text = "112 Notruf",
                                onClick = { openDialer("112") },
                                icon = Icons.Filled.Call,
                                testTag = "dial_112_button",
                                modifier = Modifier.weight(1f)
                            )
                            AccessibleSecondaryButton(
                                text = "110 Polizei",
                                onClick = { openDialer("110") },
                                icon = Icons.Filled.Call,
                                testTag = "dial_110_button",
                                modifier = Modifier.weight(1f)
                            )
                        }
                        Spacer(Modifier.height(10.dp))
                        Surface(
                            shape = MaterialTheme.shapes.medium,
                            color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.6f)
                        ) {
                            Column(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(12.dp),
                                verticalArrangement = Arrangement.spacedBy(4.dp)
                            ) {
                                Text(
                                    text = "Merkhilfe am Telefon (5 W-Fragen):",
                                    style = MaterialTheme.typography.titleMedium,
                                    fontWeight = FontWeight.Bold
                                )
                                Text("1. Wo ist etwas passiert?", style = MaterialTheme.typography.bodyMedium)
                                Text("2. Was ist passiert?", style = MaterialTheme.typography.bodyMedium)
                                Text("3. Wie viele Menschen brauchen Hilfe?", style = MaterialTheme.typography.bodyMedium)
                                Text("4. Welche Verletzungen gibt es?", style = MaterialTheme.typography.bodyMedium)
                                Text("5. Warten auf Rückfragen — nicht sofort auflegen!", style = MaterialTheme.typography.bodyMedium)
                            }
                        }
                    }
                }

                // 2. Personal Safety Card (View or Edit)
                item {
                    if (editingCard) {
                        SafetyCardEditor(
                            initial = safetyCard,
                            defaultName = defaultLearnerName,
                            onSave = { name, addr, c1n, c1p, c2n, c2p, med, sup ->
                                onSaveSafetyCard(name, addr, c1n, c1p, c2n, c2p, med, sup)
                                editingCard = false
                            },
                            onCancel = { editingCard = false },
                            modifier = Modifier
                                .fillMaxWidth()
                                .widthIn(max = 680.dp)
                        )
                    } else {
                        SafetyCardViewer(
                            card = safetyCard,
                            ttsEnabled = ttsEnabled,
                            isSpeaking = isSpeaking,
                            onEdit = { editingCard = true },
                            onShowFullScreen = { showFullScreenCard = true },
                            onCallContact = { phone -> openDialer(phone) },
                            onSpeak = onSpeak,
                            onStopSpeaking = onStopSpeaking,
                            modifier = Modifier
                                .fillMaxWidth()
                                .widthIn(max = 680.dp)
                        )
                    }
                }
            } else {
                item {
                    GuidedBreathingCard(
                        ttsEnabled = ttsEnabled,
                        onSpeak = onSpeak,
                        onStopSpeaking = onStopSpeaking,
                        onCompleteThreeRounds = onCompleteCalmSession,
                        modifier = Modifier
                            .fillMaxWidth()
                            .widthIn(max = 680.dp)
                    )
                }

                item {
                    Grounding54321Card(
                        ttsEnabled = ttsEnabled,
                        isSpeaking = isSpeaking,
                        onSpeak = onSpeak,
                        onStopSpeaking = onStopSpeaking,
                        modifier = Modifier
                            .fillMaxWidth()
                            .widthIn(max = 680.dp)
                    )
                }
            }

            item { Spacer(Modifier.height(24.dp)) }
        }
    }

    if (showFullScreenCard && safetyCard != null) {
        AlertDialog(
            onDismissRequest = { showFullScreenCard = false },
            title = { Text("Persönliche Notfall-Karte") },
            text = {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    if (safetyCard.fullName.isNotBlank()) {
                        Text("Name: ${safetyCard.fullName}", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
                    }
                    if (safetyCard.addressInfo.isNotBlank()) {
                        Text("Adresse / Treffpunkt: ${safetyCard.addressInfo}", style = MaterialTheme.typography.bodyLarge)
                    }
                    if (safetyCard.contactOneName.isNotBlank() || safetyCard.contactOnePhone.isNotBlank()) {
                        Text("Kontakt 1: ${safetyCard.contactOneName} (${safetyCard.contactOnePhone})", style = MaterialTheme.typography.bodyLarge, fontWeight = FontWeight.Bold)
                    }
                    if (safetyCard.contactTwoName.isNotBlank() || safetyCard.contactTwoPhone.isNotBlank()) {
                        Text("Kontakt 2: ${safetyCard.contactTwoName} (${safetyCard.contactTwoPhone})", style = MaterialTheme.typography.bodyLarge)
                    }
                    if (safetyCard.medicalNote.isNotBlank()) {
                        Text("Medizinischer Hinweis: ${safetyCard.medicalNote}", style = MaterialTheme.typography.bodyLarge)
                    }
                    if (safetyCard.supportNote.isNotBlank()) {
                        Text("Was mir hilft: ${safetyCard.supportNote}", style = MaterialTheme.typography.bodyLarge, color = MaterialTheme.colorScheme.primary)
                    }
                }
            },
            confirmButton = {
                TextButton(onClick = { showFullScreenCard = false }) {
                    Text("Schließen")
                }
            }
        )
    }
}

@Composable
private fun SafetyCardViewer(
    card: SafetyCard?,
    ttsEnabled: Boolean,
    isSpeaking: Boolean,
    onEdit: () -> Unit,
    onShowFullScreen: () -> Unit,
    onCallContact: (String) -> Unit,
    onSpeak: (String) -> Unit,
    onStopSpeaking: () -> Unit,
    modifier: Modifier = Modifier
) {
    val hasData = card != null && (
        card.fullName.isNotBlank() || card.contactOnePhone.isNotBlank() || card.supportNote.isNotBlank()
        )
    AccessibleCard(modifier = modifier) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "Meine Notfall- & Hilfe-Karte",
                style = MaterialTheme.typography.titleLarge,
                color = MaterialTheme.colorScheme.primary,
                modifier = Modifier.weight(1f)
            )
            IconButton(
                onClick = onEdit,
                modifier = Modifier.testTag("safety_card_edit_button")
            ) {
                Icon(Icons.Filled.Edit, contentDescription = "Notfall-Karte bearbeiten")
            }
        }
        Spacer(Modifier.height(8.dp))

        if (!hasData || card == null) {
            Text(
                text = "Hier kannst du wichtige Kontakte, Adresse, Allergien und Hinweise hinterlegen, was dir in einer Stress- oder Notfallsituation hilft. Deine Daten bleiben privat in deinem Konto.",
                style = MaterialTheme.typography.bodyLarge
            )
            Spacer(Modifier.height(12.dp))
            AccessiblePrimaryButton(
                text = "Notfall-Karte ausfüllen",
                onClick = onEdit,
                icon = Icons.Filled.Edit,
                testTag = "safety_card_setup_button",
                modifier = Modifier.fillMaxWidth()
            )
        } else {
            if (card.fullName.isNotBlank()) {
                Text("Name: ${card.fullName}", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
            }
            if (card.addressInfo.isNotBlank()) {
                Spacer(Modifier.height(4.dp))
                Text("Adresse: ${card.addressInfo}", style = MaterialTheme.typography.bodyLarge)
            }
            if (card.medicalNote.isNotBlank()) {
                Spacer(Modifier.height(6.dp))
                Text("Medizin / Allergien: ${card.medicalNote}", style = MaterialTheme.typography.bodyLarge)
            }
            if (card.supportNote.isNotBlank()) {
                Spacer(Modifier.height(6.dp))
                Text(
                    text = "Was mir hilft: ${card.supportNote}",
                    style = MaterialTheme.typography.bodyLarge,
                    color = MaterialTheme.colorScheme.primary
                )
            }
            if (card.contactOneName.isNotBlank() || card.contactOnePhone.isNotBlank()) {
                Spacer(Modifier.height(12.dp))
                AccessiblePrimaryButton(
                    text = "Anrufen: ${card.contactOneName.ifBlank { card.contactOnePhone }}",
                    onClick = { onCallContact(card.contactOnePhone) },
                    enabled = card.contactOnePhone.isNotBlank(),
                    icon = Icons.Filled.Call,
                    testTag = "safety_call_contact_1",
                    modifier = Modifier.fillMaxWidth()
                )
            }
            if (card.contactTwoName.isNotBlank() || card.contactTwoPhone.isNotBlank()) {
                Spacer(Modifier.height(8.dp))
                AccessibleSecondaryButton(
                    text = "Anrufen: ${card.contactTwoName.ifBlank { card.contactTwoPhone }}",
                    onClick = { onCallContact(card.contactTwoPhone) },
                    enabled = card.contactTwoPhone.isNotBlank(),
                    icon = Icons.Filled.Call,
                    testTag = "safety_call_contact_2",
                    modifier = Modifier.fillMaxWidth()
                )
            }
            Spacer(Modifier.height(12.dp))
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                AccessibleSecondaryButton(
                    text = "Groß zeigen",
                    onClick = onShowFullScreen,
                    icon = Icons.Filled.Fullscreen,
                    testTag = "safety_card_fullscreen",
                    modifier = Modifier.weight(1f)
                )
                SpeakButton(
                    textToSpeak = "Notfall-Karte für ${card.fullName}. Adresse: ${card.addressInfo}. Wichtiger Kontakt: ${card.contactOneName}. Hinweis: ${card.supportNote}. ${card.medicalNote}",
                    ttsEnabled = ttsEnabled,
                    isSpeaking = isSpeaking,
                    onSpeak = onSpeak,
                    onStop = onStopSpeaking,
                    label = "Vorlesen",
                    compact = true,
                    modifier = Modifier.weight(1f)
                )
            }
        }
    }
}

@Composable
private fun SafetyCardEditor(
    initial: SafetyCard?,
    defaultName: String,
    onSave: (String, String, String, String, String, String, String, String) -> Unit,
    onCancel: () -> Unit,
    modifier: Modifier = Modifier
) {
    var fullName by remember(initial) { mutableStateOf(initial?.fullName?.ifBlank { defaultName } ?: defaultName) }
    var addressInfo by remember(initial) { mutableStateOf(initial?.addressInfo.orEmpty()) }
    var contactOneName by remember(initial) { mutableStateOf(initial?.contactOneName.orEmpty()) }
    var contactOnePhone by remember(initial) { mutableStateOf(initial?.contactOnePhone.orEmpty()) }
    var contactTwoName by remember(initial) { mutableStateOf(initial?.contactTwoName.orEmpty()) }
    var contactTwoPhone by remember(initial) { mutableStateOf(initial?.contactTwoPhone.orEmpty()) }
    var medicalNote by remember(initial) { mutableStateOf(initial?.medicalNote.orEmpty()) }
    var supportNote by remember(initial) { mutableStateOf(initial?.supportNote.orEmpty()) }

    AccessibleCard(modifier = modifier) {
        Text("Notfall-Karte bearbeiten", style = MaterialTheme.typography.titleLarge, color = MaterialTheme.colorScheme.primary)
        Spacer(Modifier.height(10.dp))
        OutlinedTextField(value = fullName, onValueChange = { fullName = it.take(80) }, label = { Text("Mein Name") }, singleLine = true, modifier = Modifier.fillMaxWidth())
        Spacer(Modifier.height(8.dp))
        OutlinedTextField(value = addressInfo, onValueChange = { addressInfo = it.take(200) }, label = { Text("Adresse / Wohnort") }, singleLine = true, modifier = Modifier.fillMaxWidth())
        Spacer(Modifier.height(8.dp))
        OutlinedTextField(value = contactOneName, onValueChange = { contactOneName = it.take(80) }, label = { Text("Vertrauensperson 1 (Name)") }, singleLine = true, modifier = Modifier.fillMaxWidth())
        Spacer(Modifier.height(8.dp))
        OutlinedTextField(value = contactOnePhone, onValueChange = { contactOnePhone = it.take(40) }, label = { Text("Telefonnummer 1") }, singleLine = true, modifier = Modifier.fillMaxWidth())
        Spacer(Modifier.height(8.dp))
        OutlinedTextField(value = contactTwoName, onValueChange = { contactTwoName = it.take(80) }, label = { Text("Vertrauensperson 2 (optional)") }, singleLine = true, modifier = Modifier.fillMaxWidth())
        Spacer(Modifier.height(8.dp))
        OutlinedTextField(value = contactTwoPhone, onValueChange = { contactTwoPhone = it.take(40) }, label = { Text("Telefonnummer 2 (optional)") }, singleLine = true, modifier = Modifier.fillMaxWidth())
        Spacer(Modifier.height(8.dp))
        OutlinedTextField(value = medicalNote, onValueChange = { medicalNote = it.take(500) }, label = { Text("Medizinische Hinweise / Allergien") }, minLines = 2, modifier = Modifier.fillMaxWidth())
        Spacer(Modifier.height(8.dp))
        OutlinedTextField(value = supportNote, onValueChange = { supportNote = it.take(500) }, label = { Text("Was mir hilft (z. B. langsam sprechen, ruhiger Ort)") }, minLines = 2, modifier = Modifier.fillMaxWidth())
        Spacer(Modifier.height(12.dp))
        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
            AccessibleSecondaryButton(text = "Abbrechen", onClick = onCancel, modifier = Modifier.weight(1f))
            AccessiblePrimaryButton(
                text = "Speichern",
                onClick = { onSave(fullName, addressInfo, contactOneName, contactOnePhone, contactTwoName, contactTwoPhone, medicalNote, supportNote) },
                icon = Icons.Filled.Save,
                testTag = "safety_card_save_button",
                modifier = Modifier.weight(1f)
            )
        }
    }
}

@Composable
private fun GuidedBreathingCard(
    ttsEnabled: Boolean,
    onSpeak: (String) -> Unit,
    onStopSpeaking: () -> Unit,
    onCompleteThreeRounds: () -> Unit,
    modifier: Modifier = Modifier
) {
    val a11y = LocalAccessibilityUiConfig.current
    var running by remember { mutableStateOf(false) }
    var phase by remember { mutableStateOf(BreathPhase.INHALE) }
    var secondsLeft by remember { mutableIntStateOf(BreathPhase.INHALE.seconds) }
    var completedRounds by remember { mutableIntStateOf(0) }
    var rewardedThisRun by remember { mutableStateOf(false) }

    LaunchedEffect(running) {
        if (!running) return@LaunchedEffect
        var currentPhase = BreathPhase.INHALE
        phase = currentPhase
        secondsLeft = currentPhase.seconds
        if (ttsEnabled) onSpeak(currentPhase.spoken)

        while (running) {
            delay(1000L)
            if (!running) break
            if (secondsLeft > 1) {
                secondsLeft--
            } else {
                val nextPhase = when (currentPhase) {
                    BreathPhase.INHALE -> BreathPhase.HOLD
                    BreathPhase.HOLD -> BreathPhase.EXHALE
                    BreathPhase.EXHALE -> {
                        completedRounds++
                        if (completedRounds == 3 && !rewardedThisRun) {
                            rewardedThisRun = true
                            onCompleteThreeRounds()
                        }
                        BreathPhase.INHALE
                    }
                }
                currentPhase = nextPhase
                phase = nextPhase
                secondsLeft = nextPhase.seconds
                if (ttsEnabled) onSpeak(nextPhase.spoken)
            }
        }
    }

    val animatedScale by animateFloatAsState(
        targetValue = if (running) phase.targetScale else 0.62f,
        animationSpec = tween(durationMillis = if (a11y.reducedMotion) 1 else (phase.seconds * 900)),
        label = "breathScale"
    )
    val circleColor = when {
        a11y.highContrast -> MaterialTheme.colorScheme.primary
        phase == BreathPhase.EXHALE -> DomainGesundheitColor
        phase == BreathPhase.HOLD -> DomainDigitalColor
        else -> MaterialTheme.colorScheme.primary
    }

    AccessibleCard(modifier = modifier) {
        Text(
            text = "4-6 Atem-Übung für sofortige Ruhe",
            style = MaterialTheme.typography.titleLarge,
            color = MaterialTheme.colorScheme.primary
        )
        Spacer(Modifier.height(6.dp))
        Text(
            text = "Wenn es zu laut, stressig oder zu viel ist: Atme 4 Sekunden ruhig ein, halte 2 Sekunden kurz an und atme 6 Sekunden langsam aus.",
            style = MaterialTheme.typography.bodyLarge
        )
        Spacer(Modifier.height(16.dp))

        if (a11y.reducedMotion) {
            val stepFrac = 1f - (secondsLeft.toFloat() / phase.seconds.toFloat())
            Surface(
                shape = MaterialTheme.shapes.large,
                color = MaterialTheme.colorScheme.primaryContainer
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(18.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Text(
                        text = if (running) phase.title else "Bereit für Ruhe",
                        style = MaterialTheme.typography.headlineMedium,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        text = if (running) "$secondsLeft Sekunden" else "Tippe unten auf Start",
                        style = MaterialTheme.typography.titleLarge
                    )
                    LinearProgressIndicator(
                        progress = { if (running) stepFrac.coerceIn(0f, 1f) else 0f },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(12.dp)
                            .clip(MaterialTheme.shapes.small)
                    )
                }
            }
        } else {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(190.dp),
                contentAlignment = Alignment.Center
            ) {
                Canvas(modifier = Modifier.size(180.dp)) {
                    val maxRadius = min(size.width, size.height) * 0.48f
                    drawCircle(
                        color = circleColor.copy(alpha = 0.22f),
                        radius = maxRadius
                    )
                    drawCircle(
                        color = circleColor,
                        radius = maxRadius * animatedScale
                    )
                }
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text(
                        text = if (running) phase.title else "Bereit",
                        style = MaterialTheme.typography.titleLarge,
                        fontWeight = FontWeight.Bold,
                        color = Color.White,
                        textAlign = TextAlign.Center
                    )
                    if (running) {
                        Text(
                            text = "$secondsLeft s",
                            style = MaterialTheme.typography.headlineMedium,
                            fontWeight = FontWeight.Bold,
                            color = Color.White
                        )
                    }
                }
            }
        }

        Spacer(Modifier.height(10.dp))
        Text(
            text = "Abgeschlossene Atemrunden: $completedRounds (ab 3 Runden gibt es +1 Ruhe-Stern)",
            style = MaterialTheme.typography.bodyMedium,
            color = if (completedRounds >= 3) SuccessGreen else MaterialTheme.colorScheme.onSurfaceVariant
        )
        Spacer(Modifier.height(12.dp))
        AccessiblePrimaryButton(
            text = if (running) "Atem-Übung stoppen" else "Atem-Übung starten",
            onClick = {
                if (running) {
                    running = false
                    onStopSpeaking()
                } else {
                    running = true
                }
            },
            icon = if (running) Icons.Filled.StopCircle else Icons.Filled.PlayArrow,
            testTag = "breathing_toggle_button",
            modifier = Modifier.fillMaxWidth()
        )
    }
}

@Composable
private fun Grounding54321Card(
    ttsEnabled: Boolean,
    isSpeaking: Boolean,
    onSpeak: (String) -> Unit,
    onStopSpeaking: () -> Unit,
    modifier: Modifier = Modifier
) {
    val steps = listOf(
        "5 Dinge ansehen, die gerade ruhig um dich herum sind.",
        "4 Dinge bewusst spüren (z. B. deine Füße auf dem Boden, deine Kleidung).",
        "3 Geräusche wahrnehmen, die du gerade hörst.",
        "2 Gerüche bemerken oder einmal tief frische Luft riechen.",
        "1 freundlichen Satz zu dir sagen: „Ich bin sicher und darf mir Zeit lassen.“"
    )
    val checked = remember { mutableStateMapOf<Int, Boolean>() }

    AccessibleCard(modifier = modifier) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "5-4-3-2-1 Erdungs-Übung",
                style = MaterialTheme.typography.titleLarge,
                modifier = Modifier.weight(1f)
            )
            SpeakButton(
                textToSpeak = "5-4-3-2-1 Übung gegen Unruhe. " + steps.joinToString(" "),
                ttsEnabled = ttsEnabled,
                isSpeaking = isSpeaking,
                onSpeak = onSpeak,
                onStop = onStopSpeaking,
                label = "Anhören",
                compact = true
            )
        }
        Spacer(Modifier.height(8.dp))
        steps.forEachIndexed { idx, step ->
            val isDone = checked[idx] == true
            Surface(
                onClick = { checked[idx] = !isDone },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 4.dp),
                shape = MaterialTheme.shapes.medium,
                color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.55f)
            ) {
                Row(
                    modifier = Modifier.padding(12.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Icon(
                        imageVector = if (isDone) Icons.Filled.CheckBox else Icons.Filled.CheckBoxOutlineBlank,
                        contentDescription = if (isDone) "Erledigt" else "Offen",
                        tint = if (isDone) SuccessGreen else MaterialTheme.colorScheme.primary
                    )
                    Text(step, style = MaterialTheme.typography.bodyLarge)
                }
            }
        }
    }
}
