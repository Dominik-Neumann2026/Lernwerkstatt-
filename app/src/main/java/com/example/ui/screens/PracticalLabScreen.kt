package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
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
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.automirrored.filled.Backspace
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Refresh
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
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.ui.components.AccessibleCard
import com.example.ui.components.AccessiblePrimaryButton
import com.example.ui.components.AccessibleSecondaryButton
import com.example.ui.components.EncouragingFeedbackBanner
import com.example.ui.components.SpeakButton
import com.example.ui.theme.LocalAccessibilityUiConfig
import java.util.Locale
import kotlin.math.cos
import kotlin.math.min
import kotlin.math.sin

private enum class LabMode(val key: String, val label: String) {
    EURO("euro", "Euro-Kasse"),
    CLOCK("clock", "Uhrzeit"),
    EMOTION("emotion", "Gefühle-Check");

    companion object {
        fun fromKey(key: String): LabMode = entries.firstOrNull { it.key == key } ?: EURO
    }
}

private data class EuroChallenge(
    val place: String,
    val item: String,
    val priceCents: Int
)

private data class EuroDenomination(
    val label: String,
    val cents: Int,
    val isNote: Boolean
)

private val EuroDenominations = listOf(
    EuroDenomination("10 ct", 10, false),
    EuroDenomination("20 ct", 20, false),
    EuroDenomination("50 ct", 50, false),
    EuroDenomination("1 €", 100, false),
    EuroDenomination("2 €", 200, false),
    EuroDenomination("5 €", 500, true),
    EuroDenomination("10 €", 1000, true),
    EuroDenomination("20 €", 2000, true)
)

private val EuroChallenges = listOf(
    EuroChallenge("Bäckerei", "Zwei frische Brötchen und eine Brezel", 180),
    EuroChallenge("Bus & Bahn", "Ein Einzelfahrschein für die Stadt", 320),
    EuroChallenge("Café", "Ein Tee und ein Stück Kuchen", 450),
    EuroChallenge("Supermarkt", "Brot, Äpfel und Milch", 640),
    EuroChallenge("Apotheke", "Pflaster und Taschentücher", 590),
    EuroChallenge("Wochenmarkt", "Frisches Gemüse und Erdbeeren", 870),
    EuroChallenge("Kino", "Eine ermäßigte Eintrittskarte", 1150),
    EuroChallenge("Buchladen", "Ein Notizbuch und ein Stift", 730),
    EuroChallenge("Supermarkt", "Kleiner Wocheneinkauf", 1460),
    EuroChallenge("Drogerie", "Zahnpasta, Seife und Shampoo", 920)
)

private data class ClockChallenge(
    val situation: String,
    val hintText: String,
    val targetHour24: Int,
    val targetMinute: Int
)

private val ClockChallenges = listOf(
    ClockChallenge("Morgens klingelt dein Wecker um 07:30 Uhr (halb acht).", "Stunde 7, Minute 30.", 7, 30),
    ClockChallenge("Dein Bus fährt pünktlich um 08:15 Uhr (Viertel nach acht).", "Stunde 8, Minute 15.", 8, 15),
    ClockChallenge("Um 12:00 Uhr gibt es Mittagessen.", "Stunde 12, Minute 00.", 12, 0),
    ClockChallenge("Dein Arzttermin ist um 14:45 Uhr (Viertel vor drei).", "Stunde 14, Minute 45.", 14, 45),
    ClockChallenge("Du triffst eine Freundin um 16:30 Uhr im Café.", "Stunde 16, Minute 30.", 16, 30),
    ClockChallenge("Um 18:00 Uhr kochst du dein Abendessen.", "Stunde 18, Minute 00.", 18, 0),
    ClockChallenge("Deine Lieblingssendung startet um 20:15 Uhr.", "Stunde 20, Minute 15.", 20, 15),
    ClockChallenge("Ab 22:00 Uhr gilt im Haus die Nachtruhe.", "Stunde 22, Minute 00.", 22, 0)
)

private data class EmotionOption(
    val id: String,
    val label: String,
    val empathyMessage: String,
    val tips: List<String>,
    val actionLabel: String,
    val actionType: String
)

private val EmotionOptions = listOf(
    EmotionOption(
        id = "ruhig",
        label = "Ruhig & gut",
        empathyMessage = "Schön, dass es dir gerade gut geht! Das ist ein prima Moment, um in Ruhe etwas Neues zu entdecken.",
        tips = listOf(
            "Genieße das gute Gefühl einen Augenblick.",
            "Wenn du magst, starte eine kleine Übung in LernWeg.",
            "Trinke ein Glas Wasser, damit deine Energie bleibt."
        ),
        actionLabel = "Zu den Lerneinheiten",
        actionType = "hub"
    ),
    EmotionOption(
        id = "muede",
        label = "Müde",
        empathyMessage = "Müde zu sein ist ein wichtiges Zeichen deines Körpers. Du musst jetzt nichts erzwingen.",
        tips = listOf(
            "Mache 10 Minuten eine echte Pause ohne Bildschirm.",
            "Öffne kurz das Fenster für frische Luft und trinke Wasser.",
            "Schau dir später gern die Einheit zu gesundem Schlaf an."
        ),
        actionLabel = "Atem-Pause starten",
        actionType = "safety"
    ),
    EmotionOption(
        id = "gestresst",
        label = "Gestresst / Zu laut",
        empathyMessage = "Wenn alles zu viel oder zu laut ist, darfst du sofort einen Gang herunterschalten. Du bist sicher.",
        tips = listOf(
            "Gehe wenn möglich kurz an einen ruhigeren Ort.",
            "Nutze die 4-6 Atem-Übung — schon 3 Runden helfen spürbar.",
            "Du kannst über die Kommunikations-Tafel zeigen: „Ich brauche kurz eine Pause.“"
        ),
        actionLabel = "4-6 Atem-Übung öffnen",
        actionType = "safety"
    ),
    EmotionOption(
        id = "unsicher",
        label = "Unsicher",
        empathyMessage = "Unsicherheit ist ganz menschlich. Niemand muss alles allein lösen — du darfst immer nachfragen.",
        tips = listOf(
            "Teile die Situation in einen einzigen ganz kleinen nächsten Schritt.",
            "Sprich eine Vertrauensperson an oder nutze eine Sprach-Karte.",
            "Nutze eine Schritt-für-Schritt-Routine für mehr Halt."
        ),
        actionLabel = "Kommunikations-Tafel öffnen",
        actionType = "aac"
    ),
    EmotionOption(
        id = "wuetend",
        label = "Wütend",
        empathyMessage = "Wut zeigt dir oft, dass eine Grenze überschritten wurde. Das Gefühl ist okay — erst beruhigen, dann reden hilft am meisten.",
        tips = listOf(
            "Stopp-Regel: Kurz weggehen, bis der erste Druck nachlässt.",
            "Tief ausatmen oder Hände fest aneinanderdrücken und wieder lockern.",
            "Danach in einem klaren Ich-Satz sagen, was dich gestört hat."
        ),
        actionLabel = "Zur Beruhigungs-Hilfe",
        actionType = "safety"
    ),
    EmotionOption(
        id = "traurig",
        label = "Traurig",
        empathyMessage = "Es ist in Ordnung, traurig zu sein. Sei heute besonders freundlich und geduldig mit dir selbst.",
        tips = listOf(
            "Melde dich bei einer Person, die dir guttut.",
            "Mache etwas Kleines, das dich tröstet (Musik, warmes Getränk, ruhiger Spaziergang).",
            "Du kannst auf der Sprach-Tafel mitteilen, wie es dir geht."
        ),
        actionLabel = "Sprach-Tafel öffnen",
        actionType = "aac"
    )
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PracticalLabScreen(
    initialMode: String,
    ttsEnabled: Boolean,
    isSpeaking: Boolean,
    onAwardLabStars: (Int, String) -> Unit,
    onOpenSafetyToolkit: () -> Unit,
    onOpenCommBoard: () -> Unit,
    onOpenLearningHub: () -> Unit,
    onSpeak: (String) -> Unit,
    onStopSpeaking: () -> Unit,
    onBack: () -> Unit
) {
    val a11y = LocalAccessibilityUiConfig.current
    var activeMode by remember(initialMode) { mutableStateOf(LabMode.fromKey(initialMode)) }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Alltags-Werkstatt") },
                navigationIcon = {
                    IconButton(
                        onClick = {
                            onStopSpeaking()
                            onBack()
                        },
                        modifier = Modifier.testTag("lab_back_button")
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
                .testTag("practical_lab_list"),
            contentPadding = PaddingValues(horizontal = 16.dp, vertical = 12.dp),
            verticalArrangement = Arrangement.spacedBy(a11y.sectionSpacing),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            item {
                LazyRow(
                    modifier = Modifier
                        .fillMaxWidth()
                        .widthIn(max = 680.dp),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    items(LabMode.entries) { mode ->
                        FilterChip(
                            selected = activeMode == mode,
                            onClick = {
                                onStopSpeaking()
                                activeMode = mode
                            },
                            label = { Text(mode.label) },
                            modifier = Modifier.testTag("lab_mode_${mode.key}")
                        )
                    }
                }
            }

            item {
                when (activeMode) {
                    LabMode.EURO -> EuroCashTrainer(
                        ttsEnabled = ttsEnabled,
                        isSpeaking = isSpeaking,
                        onSpeak = onSpeak,
                        onStopSpeaking = onStopSpeaking,
                        onSuccess = { msg -> onAwardLabStars(1, msg) },
                        modifier = Modifier
                            .fillMaxWidth()
                            .widthIn(max = 680.dp)
                    )

                    LabMode.CLOCK -> ClockTimeTrainer(
                        ttsEnabled = ttsEnabled,
                        isSpeaking = isSpeaking,
                        onSpeak = onSpeak,
                        onStopSpeaking = onStopSpeaking,
                        onSuccess = { msg -> onAwardLabStars(1, msg) },
                        modifier = Modifier
                            .fillMaxWidth()
                            .widthIn(max = 680.dp)
                    )

                    LabMode.EMOTION -> EmotionCheckInTrainer(
                        ttsEnabled = ttsEnabled,
                        isSpeaking = isSpeaking,
                        onSpeak = onSpeak,
                        onStopSpeaking = onStopSpeaking,
                        onAction = { actionType ->
                            when (actionType) {
                                "safety" -> onOpenSafetyToolkit()
                                "aac" -> onOpenCommBoard()
                                else -> onOpenLearningHub()
                            }
                        },
                        modifier = Modifier
                            .fillMaxWidth()
                            .widthIn(max = 680.dp)
                    )
                }
            }

            item { Spacer(Modifier.height(24.dp)) }
        }
    }
}

@Composable
private fun EuroCashTrainer(
    ttsEnabled: Boolean,
    isSpeaking: Boolean,
    onSpeak: (String) -> Unit,
    onStopSpeaking: () -> Unit,
    onSuccess: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    val a11y = LocalAccessibilityUiConfig.current
    var challengeIndex by remember { mutableIntStateOf(0) }
    val trayCents = remember { mutableStateListOf<Int>() }
    var feedbackVisible by remember { mutableStateOf(false) }
    var feedbackSuccess by remember { mutableStateOf(false) }
    var feedbackTitle by remember { mutableStateOf("") }
    var feedbackMsg by remember { mutableStateOf("") }
    var solvedCurrent by remember { mutableStateOf(false) }

    val challenge = EuroChallenges[challengeIndex % EuroChallenges.size]
    val paidCents = trayCents.sum()

    Column(
        modifier = modifier,
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        AccessibleCard(
            containerColor = MaterialTheme.colorScheme.primaryContainer.copy(alpha = if (a11y.highContrast) 1f else 0.55f),
            accentBorderColor = MaterialTheme.colorScheme.primary
        ) {
            Text(
                text = "Situation ${challengeIndex + 1} von ${EuroChallenges.size} • ${challenge.place}",
                style = MaterialTheme.typography.labelLarge,
                color = MaterialTheme.colorScheme.primary
            )
            Spacer(Modifier.height(4.dp))
            Text(
                text = "${challenge.item}: ${formatEuro(challenge.priceCents)}",
                style = MaterialTheme.typography.headlineMedium,
                fontWeight = FontWeight.Bold
            )
            Spacer(Modifier.height(8.dp))
            Text(
                text = "Tippe unten auf Münzen und Scheine, um passend oder mit Rückgeld zu bezahlen.",
                style = MaterialTheme.typography.bodyLarge
            )
            Spacer(Modifier.height(10.dp))
            SpeakButton(
                textToSpeak = "${challenge.place}. ${challenge.item}. Der Preis ist ${formatEuro(challenge.priceCents)}. Lege das passende Geld auf das Tablett.",
                ttsEnabled = ttsEnabled,
                isSpeaking = isSpeaking,
                onSpeak = onSpeak,
                onStop = onStopSpeaking,
                label = "Aufgabe vorlesen",
                compact = true
            )
        }

        // Counter Tray
        AccessibleCard {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column {
                    Text("Auf dem Kassen-Tablett:", style = MaterialTheme.typography.labelLarge)
                    Text(
                        text = formatEuro(paidCents),
                        style = MaterialTheme.typography.headlineMedium,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.primary,
                        modifier = Modifier.testTag("euro_tray_total")
                    )
                }
                Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                    IconButton(
                        onClick = {
                            if (trayCents.isNotEmpty() && !solvedCurrent) {
                                trayCents.removeAt(trayCents.lastIndex)
                                feedbackVisible = false
                            }
                        },
                        modifier = Modifier.testTag("euro_undo_button")
                    ) {
                        Icon(Icons.AutoMirrored.Filled.Backspace, contentDescription = "Letzte Münze entfernen")
                    }
                    IconButton(
                        onClick = {
                            if (!solvedCurrent) {
                                trayCents.clear()
                                feedbackVisible = false
                            }
                        },
                        modifier = Modifier.testTag("euro_clear_button")
                    ) {
                        Icon(Icons.Filled.Refresh, contentDescription = "Tablett leeren")
                    }
                }
            }

            Spacer(Modifier.height(12.dp))
            Text("Münzen & Scheine auswählen:", style = MaterialTheme.typography.labelLarge)
            Spacer(Modifier.height(8.dp))

            EuroDenominations.chunked(4).forEach { row ->
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 4.dp),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    row.forEach { denom ->
                        Surface(
                            onClick = {
                                if (!solvedCurrent && paidCents < 10000) {
                                    trayCents += denom.cents
                                    feedbackVisible = false
                                }
                            },
                            modifier = Modifier
                                .weight(1f)
                                .defaultMinSize(minHeight = 56.dp)
                                .testTag("euro_btn_${denom.cents}"),
                            shape = MaterialTheme.shapes.medium,
                            color = if (denom.isNote) {
                                MaterialTheme.colorScheme.primaryContainer
                            } else {
                                MaterialTheme.colorScheme.secondaryContainer
                            },
                            border = BorderStroke(a11y.cardBorderWidth, MaterialTheme.colorScheme.outline)
                        ) {
                            Box(contentAlignment = Alignment.Center, modifier = Modifier.padding(6.dp)) {
                                Text(
                                    text = denom.label,
                                    style = MaterialTheme.typography.titleMedium,
                                    fontWeight = FontWeight.Bold,
                                    textAlign = TextAlign.Center
                                )
                            }
                        }
                    }
                }
            }

            Spacer(Modifier.height(14.dp))
            if (!solvedCurrent) {
                AccessiblePrimaryButton(
                    text = "Bezahlen prüfen",
                    onClick = {
                        feedbackVisible = true
                        when {
                            paidCents < challenge.priceCents -> {
                                val missing = challenge.priceCents - paidCents
                                feedbackSuccess = false
                                feedbackTitle = "Es fehlt noch ein kleines Stück"
                                feedbackMsg = "Du hast ${formatEuro(paidCents)} gelegt. Es fehlen noch ${formatEuro(missing)}. Lege einfach noch passende Münzen dazu!"
                            }
                            paidCents == challenge.priceCents -> {
                                solvedCurrent = true
                                feedbackSuccess = true
                                feedbackTitle = "Genau passend bezahlt!"
                                feedbackMsg = "Klasse! ${formatEuro(paidCents)} stimmt auf den Cent genau — kein Rückgeld nötig."
                                onSuccess("Kassen-Übung genau passend gelöst! +1 Lern-Stern.")
                            }
                            else -> {
                                val change = paidCents - challenge.priceCents
                                solvedCurrent = true
                                feedbackSuccess = true
                                feedbackTitle = "Super bezahlt — mit Rückgeld!"
                                feedbackMsg = "Du hast ${formatEuro(paidCents)} gegeben für ${formatEuro(challenge.priceCents)}. An der Kasse bekommst du ${formatEuro(change)} Rückgeld."
                                onSuccess("Kassen-Übung mit Rückgeld gemeistert! +1 Lern-Stern.")
                            }
                        }
                    },
                    enabled = paidCents > 0,
                    icon = Icons.Filled.CheckCircle,
                    testTag = "euro_check_button",
                    modifier = Modifier.fillMaxWidth()
                )
            } else {
                AccessiblePrimaryButton(
                    text = "Nächster Einkauf",
                    onClick = {
                        challengeIndex = (challengeIndex + 1) % EuroChallenges.size
                        trayCents.clear()
                        solvedCurrent = false
                        feedbackVisible = false
                    },
                    icon = Icons.AutoMirrored.Filled.ArrowForward,
                    testTag = "euro_next_button",
                    modifier = Modifier.fillMaxWidth()
                )
            }
        }

        EncouragingFeedbackBanner(
            visible = feedbackVisible,
            isSuccess = feedbackSuccess,
            title = feedbackTitle,
            message = feedbackMsg,
            ttsEnabled = ttsEnabled,
            isSpeaking = isSpeaking,
            onSpeak = onSpeak,
            onStop = onStopSpeaking
        )
    }
}

@Composable
private fun ClockTimeTrainer(
    ttsEnabled: Boolean,
    isSpeaking: Boolean,
    onSpeak: (String) -> Unit,
    onStopSpeaking: () -> Unit,
    onSuccess: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    var challengeIndex by remember { mutableIntStateOf(0) }
    var hour24 by remember { mutableIntStateOf(9) }
    var minute by remember { mutableIntStateOf(0) }
    var solvedCurrent by remember { mutableStateOf(false) }
    var feedbackVisible by remember { mutableStateOf(false) }
    var feedbackSuccess by remember { mutableStateOf(false) }
    var feedbackTitle by remember { mutableStateOf("") }
    var feedbackMsg by remember { mutableStateOf("") }

    val challenge = ClockChallenges[challengeIndex % ClockChallenges.size]
    val primary = MaterialTheme.colorScheme.primary
    val secondary = MaterialTheme.colorScheme.secondary
    val onSurface = MaterialTheme.colorScheme.onSurface
    val surface = MaterialTheme.colorScheme.surface

    Column(
        modifier = modifier,
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        AccessibleCard(
            containerColor = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.55f),
            accentBorderColor = MaterialTheme.colorScheme.primary
        ) {
            Text(
                text = "Termin ${challengeIndex + 1} von ${ClockChallenges.size}",
                style = MaterialTheme.typography.labelLarge,
                color = MaterialTheme.colorScheme.primary
            )
            Spacer(Modifier.height(4.dp))
            Text(
                text = challenge.situation,
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.Bold
            )
            Spacer(Modifier.height(10.dp))
            SpeakButton(
                textToSpeak = challenge.situation,
                ttsEnabled = ttsEnabled,
                isSpeaking = isSpeaking,
                onSpeak = onSpeak,
                onStop = onStopSpeaking,
                label = "Aufgabe vorlesen",
                compact = true
            )
        }

        AccessibleCard {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceEvenly,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Box(modifier = Modifier.size(150.dp)) {
                    Canvas(modifier = Modifier.fillMaxSize()) {
                        val radius = min(size.width, size.height) * 0.45f
                        val center = Offset(size.width / 2f, size.height / 2f)
                        drawCircle(color = surface, radius = radius, center = center)
                        drawCircle(color = primary, radius = radius, center = center, style = Stroke(width = 7f))

                        for (tick in 0 until 12) {
                            val angle = Math.toRadians((tick * 30 - 90).toDouble())
                            val outer = Offset(
                                center.x + (radius * 0.87f * cos(angle)).toFloat(),
                                center.y + (radius * 0.87f * sin(angle)).toFloat()
                            )
                            val inner = Offset(
                                center.x + (radius * 0.72f * cos(angle)).toFloat(),
                                center.y + (radius * 0.72f * sin(angle)).toFloat()
                            )
                            drawLine(onSurface, inner, outer, strokeWidth = 5f, cap = StrokeCap.Round)
                        }

                        val hAngle = Math.toRadians((((hour24 % 12) + minute / 60.0) * 30.0 - 90.0))
                        drawLine(
                            color = onSurface,
                            start = center,
                            end = Offset(
                                center.x + (radius * 0.48f * cos(hAngle)).toFloat(),
                                center.y + (radius * 0.48f * sin(hAngle)).toFloat()
                            ),
                            strokeWidth = 8f,
                            cap = StrokeCap.Round
                        )

                        val mAngle = Math.toRadians((minute * 6.0 - 90.0))
                        drawLine(
                            color = secondary,
                            start = center,
                            end = Offset(
                                center.x + (radius * 0.70f * cos(mAngle)).toFloat(),
                                center.y + (radius * 0.70f * sin(mAngle)).toFloat()
                            ),
                            strokeWidth = 6f,
                            cap = StrokeCap.Round
                        )
                        drawCircle(color = primary, radius = 7f, center = center)
                    }
                }

                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text("Eingestellte Zeit", style = MaterialTheme.typography.labelLarge)
                    Spacer(Modifier.height(6.dp))
                    Surface(
                        shape = MaterialTheme.shapes.medium,
                        color = MaterialTheme.colorScheme.surfaceVariant,
                        border = BorderStroke(2.dp, primary)
                    ) {
                        Text(
                            text = String.format(Locale.GERMANY, "%02d:%02d Uhr", hour24, minute),
                            style = MaterialTheme.typography.headlineMedium,
                            fontWeight = FontWeight.Bold,
                            color = primary,
                            modifier = Modifier
                                .padding(horizontal = 16.dp, vertical = 10.dp)
                                .testTag("clock_digital_display")
                        )
                    }
                }
            }

            Spacer(Modifier.height(14.dp))
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                AccessibleSecondaryButton(
                    text = "-1 Std",
                    onClick = {
                        if (!solvedCurrent) {
                            hour24 = (hour24 + 23) % 24
                            feedbackVisible = false
                        }
                    },
                    testTag = "clock_hour_minus",
                    modifier = Modifier.weight(1f)
                )
                AccessibleSecondaryButton(
                    text = "+1 Std",
                    onClick = {
                        if (!solvedCurrent) {
                            hour24 = (hour24 + 1) % 24
                            feedbackVisible = false
                        }
                    },
                    testTag = "clock_hour_plus",
                    modifier = Modifier.weight(1f)
                )
            }
            Spacer(Modifier.height(8.dp))
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                AccessibleSecondaryButton(
                    text = "-15 Min",
                    onClick = {
                        if (!solvedCurrent) {
                            minute = (minute + 45) % 60
                            feedbackVisible = false
                        }
                    },
                    testTag = "clock_min_minus",
                    modifier = Modifier.weight(1f)
                )
                AccessibleSecondaryButton(
                    text = "+15 Min",
                    onClick = {
                        if (!solvedCurrent) {
                            minute = (minute + 15) % 60
                            feedbackVisible = false
                        }
                    },
                    testTag = "clock_min_plus",
                    modifier = Modifier.weight(1f)
                )
            }

            Spacer(Modifier.height(14.dp))
            if (!solvedCurrent) {
                AccessiblePrimaryButton(
                    text = "Uhrzeit prüfen",
                    onClick = {
                        feedbackVisible = true
                        if (hour24 == challenge.targetHour24 && minute == challenge.targetMinute) {
                            solvedCurrent = true
                            feedbackSuccess = true
                            feedbackTitle = "Uhrzeit genau richtig eingestellt!"
                            feedbackMsg = "Super gemacht! ${String.format(Locale.GERMANY, "%02d:%02d Uhr", hour24, minute)} stimmt exakt."
                            onSuccess("Uhrzeit sicher eingestellt! +1 Lern-Stern.")
                        } else {
                            feedbackSuccess = false
                            feedbackTitle = "Fast! Schau noch einmal auf die Zeiger."
                            feedbackMsg = "Tipp: ${challenge.hintText} Nutze einfach die Knöpfe +1 Std oder +15 Min."
                        }
                    },
                    icon = Icons.Filled.CheckCircle,
                    testTag = "clock_check_button",
                    modifier = Modifier.fillMaxWidth()
                )
            } else {
                AccessiblePrimaryButton(
                    text = "Nächster Termin",
                    onClick = {
                        challengeIndex = (challengeIndex + 1) % ClockChallenges.size
                        solvedCurrent = false
                        feedbackVisible = false
                    },
                    icon = Icons.AutoMirrored.Filled.ArrowForward,
                    testTag = "clock_next_button",
                    modifier = Modifier.fillMaxWidth()
                )
            }
        }

        EncouragingFeedbackBanner(
            visible = feedbackVisible,
            isSuccess = feedbackSuccess,
            title = feedbackTitle,
            message = feedbackMsg,
            ttsEnabled = ttsEnabled,
            isSpeaking = isSpeaking,
            onSpeak = onSpeak,
            onStop = onStopSpeaking
        )
    }
}

@Composable
private fun EmotionCheckInTrainer(
    ttsEnabled: Boolean,
    isSpeaking: Boolean,
    onSpeak: (String) -> Unit,
    onStopSpeaking: () -> Unit,
    onAction: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    var selectedEmotion by remember { mutableStateOf<EmotionOption?>(null) }

    Column(
        modifier = modifier,
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        AccessibleCard {
            Text(
                text = "Wie geht es dir gerade?",
                style = MaterialTheme.typography.titleLarge,
                color = MaterialTheme.colorScheme.primary
            )
            Spacer(Modifier.height(6.dp))
            Text(
                text = "Tippe auf das Gefühl, das gerade am besten passt. Alle Gefühle sind in Ordnung.",
                style = MaterialTheme.typography.bodyLarge
            )
            Spacer(Modifier.height(12.dp))
            EmotionOptions.chunked(2).forEach { pair ->
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 4.dp),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    pair.forEach { emotion ->
                        val isSelected = selectedEmotion?.id == emotion.id
                        Surface(
                            onClick = {
                                selectedEmotion = emotion
                                if (ttsEnabled) onSpeak("${emotion.label}. ${emotion.empathyMessage}")
                            },
                            modifier = Modifier
                                .weight(1f)
                                .defaultMinSize(minHeight = 60.dp)
                                .testTag("emotion_opt_${emotion.id}"),
                            shape = MaterialTheme.shapes.medium,
                            color = if (isSelected) MaterialTheme.colorScheme.primaryContainer else MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.55f),
                            border = BorderStroke(if (isSelected) 2.5.dp else 1.dp, if (isSelected) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.outline)
                        ) {
                            Box(contentAlignment = Alignment.Center, modifier = Modifier.padding(10.dp)) {
                                Text(
                                    text = emotion.label,
                                    style = MaterialTheme.typography.titleMedium,
                                    fontWeight = FontWeight.Bold,
                                    textAlign = TextAlign.Center
                                )
                            }
                        }
                    }
                    if (pair.size == 1) Spacer(Modifier.weight(1f))
                }
            }
        }

        val current = selectedEmotion
        if (current != null) {
            AccessibleCard(
                containerColor = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.65f),
                accentBorderColor = MaterialTheme.colorScheme.secondary
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = current.label,
                        style = MaterialTheme.typography.titleLarge,
                        fontWeight = FontWeight.Bold
                    )
                    SpeakButton(
                        textToSpeak = "${current.empathyMessage} Hilfreiche Ideen: ${current.tips.joinToString(" ")}",
                        ttsEnabled = ttsEnabled,
                        isSpeaking = isSpeaking,
                        onSpeak = onSpeak,
                        onStop = onStopSpeaking,
                        label = "Vorlesen",
                        compact = true
                    )
                }
                Spacer(Modifier.height(8.dp))
                Text(current.empathyMessage, style = MaterialTheme.typography.bodyLarge)
                Spacer(Modifier.height(10.dp))
                current.tips.forEachIndexed { idx, tip ->
                    Text(
                        text = "${idx + 1}. $tip",
                        style = MaterialTheme.typography.bodyLarge,
                        modifier = Modifier.padding(vertical = 3.dp)
                    )
                }
                Spacer(Modifier.height(12.dp))
                AccessiblePrimaryButton(
                    text = current.actionLabel,
                    onClick = { onAction(current.actionType) },
                    icon = Icons.AutoMirrored.Filled.ArrowForward,
                    testTag = "emotion_action_button",
                    modifier = Modifier.fillMaxWidth()
                )
            }
        }
    }
}

private fun formatEuro(cents: Int): String {
    val euros = cents / 100
    val rem = cents % 100
    return String.format(Locale.GERMANY, "%d,%02d €", euros, rem)
}
