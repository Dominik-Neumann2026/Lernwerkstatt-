package com.example.ui.screens

import android.content.Intent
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
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.Login
import androidx.compose.material.icons.automirrored.filled.Logout
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.HealthAndSafety
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.LockOpen
import androidx.compose.material.icons.filled.PrivacyTip
import androidx.compose.material.icons.filled.RecordVoiceOver
import androidx.compose.material.icons.filled.Share
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import com.example.data.curriculum.CurriculumRegistry
import com.example.model.SupportLevel
import com.example.ui.components.AccessibleCard
import com.example.ui.components.AccessiblePrimaryButton
import com.example.ui.components.AccessibleSecondaryButton
import com.example.ui.components.DomainBadgeCircle
import com.example.ui.components.MasteryProgressBar
import com.example.ui.theme.LocalAccessibilityUiConfig
import com.example.ui.theme.SuccessGreen
import com.example.viewmodel.LernWegUiState

private enum class CaregiverSection(val label: String) {
    OVERVIEW("Übersicht"),
    GOALS("Lernziele"),
    DOMAINS("Bereiche"),
    NOTES("Dokumentation"),
    PRIVACY("Schutz & Profil")
}

@Composable
fun CaregiverScreen(
    uiState: LernWegUiState,
    userEmail: String?,
    isGuestMode: Boolean,
    isCloudAvailable: Boolean,
    onCreateGoal: (title: String, desc: String, domainId: String, targetUnitId: String, targetSessions: Int) -> Unit,
    onToggleGoalAchieved: (com.example.model.LearningGoal, Boolean) -> Unit,
    onDeleteGoal: (String) -> Unit,
    onToggleDomainUnlocked: (String) -> Unit,
    onUnlockAllDomains: () -> Unit,
    onOpenSafetyToolkit: () -> Unit,
    onOpenReadAloudGuide: () -> Unit,
    onCreateNote: (title: String, observation: String, domainId: String, supportLevel: SupportLevel, strength: String) -> Unit,
    onDeleteNote: (String) -> Unit,
    onUpdateLearnerName: (String) -> Unit,
    onUpdateCaregiverPin: (String) -> Unit,
    onApplyPreset: (String) -> Unit,
    onSignInWithGoogle: () -> Unit,
    onSignOut: () -> Unit
) {
    val context = LocalContext.current
    val a11y = LocalAccessibilityUiConfig.current
    var unlocked by remember { mutableStateOf(false) }
    var pinInput by remember { mutableStateOf("") }
    var pinError by remember { mutableStateOf<String?>(null) }
    var activeSection by remember { mutableStateOf(CaregiverSection.OVERVIEW) }

    fun shareProgressReport() {
        val report = buildString {
            appendLine("LernWeg Entwicklungs- und Lernbericht")
            appendLine("Profil: ${uiState.profile.learnerName}")
            appendLine("======================================")
            appendLine("Lern-Sterne: ${uiState.profile.totalStars}")
            appendLine("Abgeschlossene Übungsrunden: ${uiState.profile.completedSessions}")
            appendLine("Gemeisterte Aufgaben: ${uiState.totalMasteredTasks} / ${uiState.totalAvailableTasks}")
            appendLine("Alltags-Aufgaben erledigt: ${uiState.completedMissionsCount} / ${CurriculumRegistry.allUnits.size}")
            appendLine("Eigene Routinen: ${uiState.customRoutines.size} | Eigene Sprach-Karten: ${uiState.customCommCards.size}")
            appendLine()
            appendLine("Fortschritt nach Lernbereichen:")
            CurriculumRegistry.domains.forEach { domain ->
                val stats = uiState.domainStats[domain.id]
                if (stats != null) {
                    val pct = (stats.masteryFraction * 100).toInt()
                    appendLine("- ${domain.title}: $pct% (${stats.masteredTasks}/${stats.totalTasks} Aufgaben, ${stats.completedMissions}/${stats.totalUnits} Alltags-Checks)")
                }
            }
            if (uiState.learningGoals.isNotEmpty()) {
                appendLine()
                appendLine("Persönliche Lernziele:")
                uiState.learningGoals.forEach { goal ->
                    val status = if (goal.achieved) "Erreicht" else "${goal.completedSessions}/${goal.targetSessions} Übungen"
                    appendLine("- ${goal.title} ($status)")
                }
            }
            if (uiState.developmentNotes.isNotEmpty()) {
                appendLine()
                appendLine("Entwicklungs-Dokumentation:")
                uiState.developmentNotes.take(10).forEach { note ->
                    val lvl = SupportLevel.fromRaw(note.supportLevel).label
                    appendLine("- ${note.title} [$lvl]: ${note.observation}")
                    if (note.strengthHighlight.isNotBlank()) {
                        appendLine("  Stärke: ${note.strengthHighlight}")
                    }
                }
            }
        }
        runCatching {
            val sendIntent = Intent(Intent.ACTION_SEND).apply {
                type = "text/plain"
                putExtra(Intent.EXTRA_SUBJECT, "LernWeg Lernbericht – ${uiState.profile.learnerName}")
                putExtra(Intent.EXTRA_TEXT, report)
            }
            context.startActivity(Intent.createChooser(sendIntent, "Lernbericht teilen"))
        }
    }

    if (!unlocked) {
        CaregiverPinGate(
            expectedPin = uiState.profile.caregiverPin,
            pinInput = pinInput,
            pinError = pinError,
            onPinChange = {
                pinInput = it.filter { ch -> ch.isDigit() }.take(8)
                pinError = null
            },
            onUnlockAttempt = {
                if (pinInput == uiState.profile.caregiverPin) {
                    unlocked = true
                    pinInput = ""
                    pinError = null
                } else {
                    pinError = "Die PIN stimmt nicht. Bitte erneut eingeben."
                }
            }
        )
        return
    }

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .testTag("caregiver_dashboard_list"),
        contentPadding = PaddingValues(horizontal = 16.dp, vertical = 16.dp),
        verticalArrangement = Arrangement.spacedBy(a11y.sectionSpacing),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        // Header + Lock button
        item {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .widthIn(max = 700.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = "Eltern- & Betreuerbereich",
                            style = MaterialTheme.typography.headlineMedium
                        )
                        Text(
                            text = if (isGuestMode) {
                                "Begleitetes Profil: ${uiState.profile.learnerName} (Gast-Modus – lokal)"
                            } else {
                                "Begleitetes Profil: ${uiState.profile.learnerName}"
                            },
                            style = MaterialTheme.typography.bodyLarge,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                    AccessibleSecondaryButton(
                        text = "Sperren",
                        onClick = { unlocked = false },
                        icon = Icons.Filled.Lock,
                        testTag = "caregiver_lock_button"
                    )
                }

                LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    items(CaregiverSection.entries) { section ->
                        FilterChip(
                            selected = activeSection == section,
                            onClick = { activeSection = section },
                            label = { Text(section.label) },
                            modifier = Modifier.testTag("caregiver_tab_${section.name.lowercase()}")
                        )
                    }
                }
            }
        }

        when (activeSection) {
            CaregiverSection.OVERVIEW -> {
                item {
                    AccessibleCard(
                        modifier = Modifier
                            .fillMaxWidth()
                            .widthIn(max = 700.dp)
                    ) {
                        Text(
                            text = "Lernfortschritt im Überblick",
                            style = MaterialTheme.typography.titleLarge,
                            color = MaterialTheme.colorScheme.primary
                        )
                        Spacer(Modifier.height(10.dp))
                        val overallFraction = if (uiState.totalAvailableTasks > 0) {
                            uiState.totalMasteredTasks.toFloat() / uiState.totalAvailableTasks.toFloat()
                        } else 0f
                        MasteryProgressBar(
                            progress = overallFraction,
                            label = "Gesamt-Aufgabenpool (${CurriculumRegistry.allUnits.size} Lerneinheiten)",
                            detail = "${uiState.totalMasteredTasks} / ${uiState.totalAvailableTasks}"
                        )
                        Spacer(Modifier.height(12.dp))
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            MiniMetric("Sterne", "${uiState.profile.totalStars}", Modifier.weight(1f))
                            MiniMetric("Übungen", "${uiState.profile.completedSessions}", Modifier.weight(1f))
                            MiniMetric("Wiederholen", "${uiState.totalReviewTasks}", Modifier.weight(1f))
                            MiniMetric("Alltag", "${uiState.completedMissionsCount}/${CurriculumRegistry.allUnits.size}", Modifier.weight(1f))
                        }
                        Spacer(Modifier.height(14.dp))
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            AccessiblePrimaryButton(
                                text = "Lernbericht teilen",
                                onClick = { shareProgressReport() },
                                icon = Icons.Filled.Share,
                                testTag = "caregiver_share_report",
                                modifier = Modifier.weight(1f)
                            )
                            AccessibleSecondaryButton(
                                text = "Notfall-Karte",
                                onClick = onOpenSafetyToolkit,
                                icon = Icons.Filled.HealthAndSafety,
                                testTag = "caregiver_open_safety_card",
                                modifier = Modifier.weight(1f)
                            )
                        }
                        Spacer(Modifier.height(8.dp))
                        AccessibleSecondaryButton(
                            text = "Vorlese-Leitfaden für Begleitpersonen",
                            onClick = onOpenReadAloudGuide,
                            icon = Icons.Filled.RecordVoiceOver,
                            testTag = "caregiver_open_read_aloud_guide",
                            modifier = Modifier.fillMaxWidth()
                        )
                    }
                }

                items(CurriculumRegistry.domains, key = { it.id }) { domain ->
                    val stats = uiState.domainStats[domain.id]
                    val isUnlocked = domain.id in uiState.unlockedDomains
                    AccessibleCard(
                        modifier = Modifier
                            .fillMaxWidth()
                            .widthIn(max = 700.dp)
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            DomainBadgeCircle(domain.iconKey, domain.accentColor, sizeDp = 42)
                            Column(modifier = Modifier.weight(1f)) {
                                Text(domain.title, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                                Text(
                                    text = if (isUnlocked) "Freigeschaltet" else "Derzeit pausiert",
                                    style = MaterialTheme.typography.labelMedium,
                                    color = if (isUnlocked) SuccessGreen else MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                            if (stats != null && stats.reviewTasks > 0) {
                                Text(
                                    text = "${stats.reviewTasks} offen",
                                    style = MaterialTheme.typography.labelLarge,
                                    color = MaterialTheme.colorScheme.secondary
                                )
                            }
                        }
                        if (stats != null) {
                            Spacer(Modifier.height(10.dp))
                            MasteryProgressBar(
                                progress = stats.masteryFraction,
                                label = "${stats.startedUnits} von ${stats.totalUnits} Einheiten begonnen • ${stats.completedMissions} Alltags-Checks",
                                detail = "${stats.masteredTasks}/${stats.totalTasks}",
                                accentColor = domain.accentColor
                            )
                        }
                    }
                }
            }

            CaregiverSection.GOALS -> {
                item {
                    CreateGoalCard(
                        onCreateGoal = onCreateGoal,
                        modifier = Modifier
                            .fillMaxWidth()
                            .widthIn(max = 700.dp)
                    )
                }

                if (uiState.learningGoals.isEmpty()) {
                    item {
                        AccessibleCard(
                            modifier = Modifier
                                .fillMaxWidth()
                                .widthIn(max = 700.dp)
                        ) {
                            Text(
                                text = "Noch keine persönlichen Lernziele angelegt. Ein Lernziel hilft ohne Druck, ein Alltagsthema Schritt für Schritt zu begleiten.",
                                style = MaterialTheme.typography.bodyLarge
                            )
                        }
                    }
                }

                items(uiState.learningGoals, key = { it.id }) { goal ->
                    val domain = CurriculumRegistry.getDomain(goal.domainId)
                    val progress = if (goal.targetSessions > 0) {
                        (goal.completedSessions.toFloat() / goal.targetSessions.toFloat()).coerceIn(0f, 1f)
                    } else 0f
                    AccessibleCard(
                        modifier = Modifier
                            .fillMaxWidth()
                            .widthIn(max = 700.dp)
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = domain?.title ?: goal.domainId,
                                    style = MaterialTheme.typography.labelMedium,
                                    color = MaterialTheme.colorScheme.primary
                                )
                                Text(
                                    text = goal.title,
                                    style = MaterialTheme.typography.titleMedium,
                                    fontWeight = FontWeight.Bold
                                )
                            }
                            IconButton(
                                onClick = { onDeleteGoal(goal.id) },
                                modifier = Modifier.testTag("delete_goal_${goal.id}")
                            ) {
                                Icon(Icons.Filled.Delete, contentDescription = "Lernziel löschen")
                            }
                        }
                        if (goal.description.isNotBlank()) {
                            Spacer(Modifier.height(4.dp))
                            Text(goal.description, style = MaterialTheme.typography.bodyMedium)
                        }
                        Spacer(Modifier.height(10.dp))
                        MasteryProgressBar(
                            progress = progress,
                            label = if (goal.achieved) "Ziel erreicht" else "Aktiv",
                            detail = "${goal.completedSessions} / ${goal.targetSessions} Übungen",
                            accentColor = if (goal.achieved) SuccessGreen else MaterialTheme.colorScheme.primary
                        )
                        Spacer(Modifier.height(10.dp))
                        AccessibleSecondaryButton(
                            text = if (goal.achieved) "Wieder als aktiv markieren" else "Als erreicht markieren",
                            onClick = { onToggleGoalAchieved(goal, !goal.achieved) },
                            icon = Icons.Filled.CheckCircle,
                            testTag = "toggle_goal_${goal.id}",
                            modifier = Modifier.fillMaxWidth()
                        )
                    }
                }
            }

            CaregiverSection.DOMAINS -> {
                item {
                    AccessibleCard(
                        modifier = Modifier
                            .fillMaxWidth()
                            .widthIn(max = 700.dp)
                    ) {
                        Text(
                            text = "Lernbereiche gezielt freischalten",
                            style = MaterialTheme.typography.titleLarge,
                            color = MaterialTheme.colorScheme.primary
                        )
                        Spacer(Modifier.height(6.dp))
                        Text(
                            text = "Schalten Sie die Bereiche frei, die aktuell am besten passen. Ausgeblendete Bereiche bleiben gespeichert und können jederzeit wieder aktiviert werden.",
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                        if (uiState.unlockedDomains.size < CurriculumRegistry.domains.size) {
                            Spacer(Modifier.height(10.dp))
                            AccessiblePrimaryButton(
                                text = "Alle ${CurriculumRegistry.domains.size} Lernbereiche freischalten",
                                onClick = onUnlockAllDomains,
                                icon = Icons.Filled.LockOpen,
                                testTag = "caregiver_unlock_all_domains",
                                modifier = Modifier.fillMaxWidth()
                            )
                        }
                    }
                }

                items(CurriculumRegistry.domains, key = { it.id }) { domain ->
                    val isUnlocked = domain.id in uiState.unlockedDomains
                    AccessibleCard(
                        modifier = Modifier
                            .fillMaxWidth()
                            .widthIn(max = 700.dp)
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            DomainBadgeCircle(domain.iconKey, domain.accentColor, sizeDp = 44)
                            Column(modifier = Modifier.weight(1f)) {
                                Text(domain.title, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                                Text(
                                    text = domain.description,
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                            Switch(
                                checked = isUnlocked,
                                onCheckedChange = { onToggleDomainUnlocked(domain.id) },
                                modifier = Modifier.testTag("caregiver_domain_switch_${domain.id}")
                            )
                        }
                    }
                }
            }

            CaregiverSection.NOTES -> {
                item {
                    CreateDevelopmentNoteCard(
                        onCreateNote = onCreateNote,
                        modifier = Modifier
                            .fillMaxWidth()
                            .widthIn(max = 700.dp)
                    )
                }

                if (uiState.developmentNotes.isEmpty()) {
                    item {
                        AccessibleCard(
                            modifier = Modifier
                                .fillMaxWidth()
                                .widthIn(max = 700.dp)
                        ) {
                            Text(
                                text = "Noch keine Entwicklungs-Beobachtungen eingetragen. Hier können Eltern, Lehrkräfte oder Betreuende Fortschritte und Stärken dokumentieren.",
                                style = MaterialTheme.typography.bodyLarge
                            )
                        }
                    }
                }

                items(uiState.developmentNotes, key = { it.id }) { note ->
                    val domain = CurriculumRegistry.getDomain(note.domainId)
                    val level = SupportLevel.fromRaw(note.supportLevel)
                    AccessibleCard(
                        modifier = Modifier
                            .fillMaxWidth()
                            .widthIn(max = 700.dp)
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = "${domain?.shortTitle ?: note.domainId} • ${level.label}",
                                    style = MaterialTheme.typography.labelMedium,
                                    color = MaterialTheme.colorScheme.primary
                                )
                                Text(
                                    text = note.title,
                                    style = MaterialTheme.typography.titleMedium,
                                    fontWeight = FontWeight.Bold
                                )
                            }
                            IconButton(
                                onClick = { onDeleteNote(note.id) },
                                modifier = Modifier.testTag("delete_note_${note.id}")
                            ) {
                                Icon(Icons.Filled.Delete, contentDescription = "Eintrag löschen")
                            }
                        }
                        Spacer(Modifier.height(6.dp))
                        Text(note.observation, style = MaterialTheme.typography.bodyLarge)
                        if (note.strengthHighlight.isNotBlank()) {
                            Spacer(Modifier.height(8.dp))
                            Surface(
                                shape = MaterialTheme.shapes.small,
                                color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.6f)
                            ) {
                                Text(
                                    text = "Stärke: ${note.strengthHighlight}",
                                    style = MaterialTheme.typography.bodyMedium,
                                    fontWeight = FontWeight.Bold,
                                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp)
                                )
                            }
                        }
                    }
                }
            }

            CaregiverSection.PRIVACY -> {
                item {
                    ProfileAndPrivacySection(
                        currentName = uiState.profile.learnerName,
                        userEmail = userEmail,
                        isGuestMode = isGuestMode,
                        isCloudAvailable = isCloudAvailable,
                        onUpdateLearnerName = onUpdateLearnerName,
                        onUpdateCaregiverPin = onUpdateCaregiverPin,
                        onApplyPreset = onApplyPreset,
                        onSignInWithGoogle = onSignInWithGoogle,
                        onSignOut = onSignOut,
                        modifier = Modifier
                            .fillMaxWidth()
                            .widthIn(max = 700.dp)
                    )
                }
            }
        }

        item { Spacer(Modifier.height(24.dp)) }
    }
}

@Composable
private fun CaregiverPinGate(
    expectedPin: String,
    pinInput: String,
    pinError: String?,
    onPinChange: (String) -> Unit,
    onUnlockAttempt: () -> Unit
) {
    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .testTag("caregiver_pin_gate"),
        contentPadding = PaddingValues(horizontal = 16.dp, vertical = 24.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        item {
            AccessibleCard(
                modifier = Modifier
                    .fillMaxWidth()
                    .widthIn(max = 520.dp)
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Icon(
                        imageVector = Icons.Filled.Lock,
                        contentDescription = "Geschützter Bereich",
                        tint = MaterialTheme.colorScheme.primary,
                        modifier = Modifier.size(30.dp)
                    )
                    Column {
                        Text(
                            text = "Eltern- & Betreuerbereich",
                            style = MaterialTheme.typography.headlineMedium
                        )
                        Text(
                            text = "Geschützt durch eine persönliche PIN",
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }

                Spacer(Modifier.height(14.dp))
                Text(
                    text = "Hier können Lernfortschritte eingesehen, Lernziele festgelegt, Lernbereiche freigeschaltet und Entwicklungen geschützt dokumentiert werden.",
                    style = MaterialTheme.typography.bodyLarge
                )

                if (expectedPin == "2468") {
                    Spacer(Modifier.height(10.dp))
                    Surface(
                        shape = MaterialTheme.shapes.small,
                        color = MaterialTheme.colorScheme.secondaryContainer
                    ) {
                        Text(
                            text = "Start-PIN bei Ersteinrichtung: 2468 (kann im Bereich unter „Schutz & Profil“ sofort geändert werden).",
                            style = MaterialTheme.typography.bodyMedium,
                            modifier = Modifier.padding(10.dp)
                        )
                    }
                }

                Spacer(Modifier.height(14.dp))
                OutlinedTextField(
                    value = pinInput,
                    onValueChange = onPinChange,
                    label = { Text("Betreuer-PIN eingeben") },
                    visualTransformation = PasswordVisualTransformation(),
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.NumberPassword),
                    singleLine = true,
                    isError = pinError != null,
                    supportingText = pinError?.let { msg -> { Text(msg) } },
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("caregiver_pin_input")
                )

                Spacer(Modifier.height(14.dp))
                AccessiblePrimaryButton(
                    text = "Bereich öffnen",
                    onClick = onUnlockAttempt,
                    icon = Icons.Filled.LockOpen,
                    testTag = "caregiver_unlock_button",
                    modifier = Modifier.fillMaxWidth()
                )
            }
        }
    }
}

@Composable
private fun CreateGoalCard(
    onCreateGoal: (String, String, String, String, Int) -> Unit,
    modifier: Modifier = Modifier
) {
    var title by remember { mutableStateOf("") }
    var description by remember { mutableStateOf("") }
    var selectedDomain by remember { mutableStateOf("alltag") }
    var targetSessions by remember { mutableIntStateOf(3) }

    AccessibleCard(modifier = modifier) {
        Text(
            text = "Neues persönliches Lernziel",
            style = MaterialTheme.typography.titleLarge,
            color = MaterialTheme.colorScheme.primary
        )
        Spacer(Modifier.height(10.dp))
        OutlinedTextField(
            value = title,
            onValueChange = { title = it },
            label = { Text("Ziel (z. B. Sicher mit dem Bus fahren)") },
            singleLine = true,
            modifier = Modifier
                .fillMaxWidth()
                .testTag("goal_title_input")
        )
        Spacer(Modifier.height(8.dp))
        OutlinedTextField(
            value = description,
            onValueChange = { description = it },
            label = { Text("Kurze Beschreibung (optional)") },
            modifier = Modifier
                .fillMaxWidth()
                .testTag("goal_desc_input")
        )
        Spacer(Modifier.height(10.dp))
        Text("Lernbereich wählen:", style = MaterialTheme.typography.labelLarge)
        Spacer(Modifier.height(6.dp))
        LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            items(CurriculumRegistry.domains, key = { it.id }) { domain ->
                FilterChip(
                    selected = selectedDomain == domain.id,
                    onClick = { selectedDomain = domain.id },
                    label = { Text(domain.shortTitle) }
                )
            }
        }
        Spacer(Modifier.height(10.dp))
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Text("Übungsrunden:", style = MaterialTheme.typography.labelLarge)
            listOf(2, 3, 5, 8).forEach { count ->
                FilterChip(
                    selected = targetSessions == count,
                    onClick = { targetSessions = count },
                    label = { Text("$count") }
                )
            }
        }
        Spacer(Modifier.height(12.dp))
        AccessiblePrimaryButton(
            text = "Lernziel speichern",
            onClick = {
                if (title.isNotBlank()) {
                    onCreateGoal(title, description, selectedDomain, "", targetSessions)
                    title = ""
                    description = ""
                }
            },
            icon = Icons.Filled.Add,
            enabled = title.isNotBlank(),
            testTag = "save_goal_button",
            modifier = Modifier.fillMaxWidth()
        )
    }
}

@Composable
private fun CreateDevelopmentNoteCard(
    onCreateNote: (String, String, String, SupportLevel, String) -> Unit,
    modifier: Modifier = Modifier
) {
    var title by remember { mutableStateOf("") }
    var observation by remember { mutableStateOf("") }
    var strength by remember { mutableStateOf("") }
    var selectedDomain by remember { mutableStateOf("alltag") }
    var supportLevel by remember { mutableStateOf(SupportLevel.MIT_IMPULS) }

    AccessibleCard(modifier = modifier) {
        Text(
            text = "Entwicklungsfortschritt dokumentieren",
            style = MaterialTheme.typography.titleLarge,
            color = MaterialTheme.colorScheme.primary
        )
        Spacer(Modifier.height(10.dp))
        OutlinedTextField(
            value = title,
            onValueChange = { title = it },
            label = { Text("Überschrift (z. B. Einkauf an der Kasse)") },
            singleLine = true,
            modifier = Modifier
                .fillMaxWidth()
                .testTag("note_title_input")
        )
        Spacer(Modifier.height(8.dp))
        OutlinedTextField(
            value = observation,
            onValueChange = { observation = it },
            label = { Text("Beobachtung & Verlauf") },
            minLines = 3,
            modifier = Modifier
                .fillMaxWidth()
                .testTag("note_observation_input")
        )
        Spacer(Modifier.height(8.dp))
        OutlinedTextField(
            value = strength,
            onValueChange = { strength = it },
            label = { Text("Besondere Stärke / Erfolg (optional)") },
            singleLine = true,
            modifier = Modifier
                .fillMaxWidth()
                .testTag("note_strength_input")
        )
        Spacer(Modifier.height(10.dp))
        Text("Lernbereich:", style = MaterialTheme.typography.labelLarge)
        Spacer(Modifier.height(6.dp))
        LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            items(CurriculumRegistry.domains, key = { it.id }) { domain ->
                FilterChip(
                    selected = selectedDomain == domain.id,
                    onClick = { selectedDomain = domain.id },
                    label = { Text(domain.shortTitle) }
                )
            }
        }
        Spacer(Modifier.height(10.dp))
        Text("Unterstützungsbedarf:", style = MaterialTheme.typography.labelLarge)
        Spacer(Modifier.height(6.dp))
        LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            items(SupportLevel.entries) { level ->
                FilterChip(
                    selected = supportLevel == level,
                    onClick = { supportLevel = level },
                    label = { Text(level.label) }
                )
            }
        }
        Spacer(Modifier.height(12.dp))
        AccessiblePrimaryButton(
            text = "Dokumentation speichern",
            onClick = {
                if (title.isNotBlank() && observation.isNotBlank()) {
                    onCreateNote(title, observation, selectedDomain, supportLevel, strength)
                    title = ""
                    observation = ""
                    strength = ""
                }
            },
            icon = Icons.Filled.Add,
            enabled = title.isNotBlank() && observation.isNotBlank(),
            testTag = "save_note_button",
            modifier = Modifier.fillMaxWidth()
        )
    }
}

@Composable
private fun ProfileAndPrivacySection(
    currentName: String,
    userEmail: String?,
    isGuestMode: Boolean,
    isCloudAvailable: Boolean,
    onUpdateLearnerName: (String) -> Unit,
    onUpdateCaregiverPin: (String) -> Unit,
    onApplyPreset: (String) -> Unit,
    onSignInWithGoogle: () -> Unit,
    onSignOut: () -> Unit,
    modifier: Modifier = Modifier
) {
    var nameField by remember(currentName) { mutableStateOf(currentName) }
    var newPin by remember { mutableStateOf("") }

    Column(
        modifier = modifier,
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        AccessibleCard {
            Text(
                text = "Lernprofil anpassen",
                style = MaterialTheme.typography.titleLarge,
                color = MaterialTheme.colorScheme.primary
            )
            Spacer(Modifier.height(10.dp))
            OutlinedTextField(
                value = nameField,
                onValueChange = { nameField = it.take(60) },
                label = { Text("Anzeigename der lernenden Person") },
                singleLine = true,
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("caregiver_learner_name_input")
            )
            Spacer(Modifier.height(10.dp))
            AccessiblePrimaryButton(
                text = "Namen speichern",
                onClick = { onUpdateLearnerName(nameField) },
                testTag = "caregiver_save_name_button",
                modifier = Modifier.fillMaxWidth()
            )
        }

        AccessibleCard {
            Text(
                text = "Betreuer-PIN ändern",
                style = MaterialTheme.typography.titleLarge,
                color = MaterialTheme.colorScheme.primary
            )
            Spacer(Modifier.height(8.dp))
            OutlinedTextField(
                value = newPin,
                onValueChange = { newPin = it.filter { ch -> ch.isDigit() }.take(8) },
                label = { Text("Neue PIN (4 bis 8 Ziffern)") },
                visualTransformation = PasswordVisualTransformation(),
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.NumberPassword),
                singleLine = true,
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("caregiver_new_pin_input")
            )
            Spacer(Modifier.height(10.dp))
            AccessibleSecondaryButton(
                text = "Neue PIN speichern",
                onClick = {
                    onUpdateCaregiverPin(newPin)
                    newPin = ""
                },
                enabled = newPin.length in 4..8,
                testTag = "caregiver_save_pin_button",
                modifier = Modifier.fillMaxWidth()
            )
        }

        AccessibleCard {
            Text(
                text = "Unterstützungs-Voreinstellung anwenden",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold
            )
            Spacer(Modifier.height(8.dp))
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                AccessibleSecondaryButton(
                    text = "Extra Klar",
                    onClick = { onApplyPreset("EXTRA_KLAR") },
                    modifier = Modifier.weight(1f)
                )
                AccessibleSecondaryButton(
                    text = "Vorlesen",
                    onClick = { onApplyPreset("VORLESEN") },
                    modifier = Modifier.weight(1f)
                )
            }
        }

        AccessibleCard(
            containerColor = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.45f)
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Icon(
                    imageVector = Icons.Filled.PrivacyTip,
                    contentDescription = "Datenschutz",
                    tint = MaterialTheme.colorScheme.primary
                )
                Text(
                    text = "Datenschutz & Datensicherheit",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold
                )
            }
            Spacer(Modifier.height(8.dp))
            Text(
                text = if (isGuestMode) {
                    "Sie nutzen LernWeg im Gast-Modus. Alle Lernfortschritte, Einstellungen, Ziele und Notizen werden ausschließlich lokal auf diesem Gerät gespeichert – ganz ohne Konto und ohne Cloud."
                } else {
                    "Alle Lernfortschritte, Ziele und Entwicklungs-Notizen sind strikt an Ihr persönliches Google-Konto (${userEmail ?: "angemeldet"}) gebunden. Andere Personen haben keinen Zugriff auf diese Daten."
                },
                style = MaterialTheme.typography.bodyMedium
            )
            Spacer(Modifier.height(14.dp))
            if (isGuestMode && isCloudAvailable) {
                AccessiblePrimaryButton(
                    text = "Optional mit Google anmelden (Cloud)",
                    onClick = onSignInWithGoogle,
                    icon = Icons.AutoMirrored.Filled.Login,
                    testTag = "caregiver_switch_to_google_button",
                    modifier = Modifier.fillMaxWidth()
                )
                Spacer(Modifier.height(10.dp))
            }
            AccessibleSecondaryButton(
                text = if (isGuestMode) "Gast-Modus beenden" else "Sicher abmelden",
                onClick = onSignOut,
                icon = Icons.AutoMirrored.Filled.Logout,
                testTag = "caregiver_sign_out_button",
                modifier = Modifier.fillMaxWidth()
            )
        }
    }
}

@Composable
private fun MiniMetric(
    label: String,
    value: String,
    modifier: Modifier = Modifier
) {
    Surface(
        modifier = modifier,
        shape = MaterialTheme.shapes.medium,
        color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.6f)
    ) {
        Column(
            modifier = Modifier.padding(10.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = value,
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.primary
            )
            Text(
                text = label,
                style = MaterialTheme.typography.labelMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}
