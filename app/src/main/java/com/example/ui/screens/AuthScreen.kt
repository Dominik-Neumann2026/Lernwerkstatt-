package com.example.ui.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.Login
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.ui.components.AccessibleCard
import com.example.ui.components.AccessiblePrimaryButton
import com.example.ui.components.AccessibleSecondaryButton
import com.example.ui.components.SpeakButton

@Composable
fun AuthScreen(
    isSigningIn: Boolean,
    errorMessage: String?,
    isSpeaking: Boolean,
    isCloudAvailable: Boolean = true,
    onContinueAsGuestClick: () -> Unit,
    onSignInClick: () -> Unit,
    onSpeak: (String) -> Unit,
    onStopSpeaking: () -> Unit
) {
    val welcomeSpeech = "Willkommen bei LernWeg. Hier lernst du in deinem eigenen Tempo für Alltag, Sicherheit, Geld, Kommunikation und Selbstständigkeit. Du kannst sofort als Gast ohne Konto starten. Alle Daten bleiben dann auf diesem Gerät. Optional kannst du dich mit Google anmelden, um deinen Lernstand in der Cloud zu sichern."

    Surface(
        modifier = Modifier.fillMaxSize(),
        color = MaterialTheme.colorScheme.background
    ) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .safeDrawingPadding(),
            contentAlignment = Alignment.TopCenter
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .widthIn(max = 580.dp)
                    .verticalScroll(rememberScrollState())
                    .padding(horizontal = 20.dp, vertical = 20.dp),
                verticalArrangement = Arrangement.spacedBy(18.dp)
            ) {
                Image(
                    painter = painterResource(id = R.drawable.img_hero_welcome_1796892595418),
                    contentDescription = "LernWeg Willkommensbild für gemeinsames und selbstständiges Lernen",
                    contentScale = ContentScale.Crop,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(210.dp)
                        .clip(MaterialTheme.shapes.extraLarge)
                )

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = "LernWeg",
                            style = MaterialTheme.typography.headlineLarge,
                            color = MaterialTheme.colorScheme.primary
                        )
                        Text(
                            text = "Sicher lernen. Selbstständig leben.",
                            style = MaterialTheme.typography.titleMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                    SpeakButton(
                        textToSpeak = welcomeSpeech,
                        ttsEnabled = true,
                        isSpeaking = isSpeaking,
                        onSpeak = onSpeak,
                        onStop = onStopSpeaking,
                        label = "Vorlesen",
                        compact = true,
                        testTag = "auth_speak_button"
                    )
                }

                AccessibleCard {
                    Text(
                        text = "In Leichter Sprache erklärt",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.primary
                    )
                    Spacer(Modifier.height(10.dp))
                    AuthBulletRow("50 ausführliche Lerneinheiten mit 1.200 Aufgaben für Alltag, Sicherheit, Geld, Freizeit und Teilhabe.")
                    Spacer(Modifier.height(8.dp))
                    AuthBulletRow("Alltags-Begleiter: Kommunikations-Tafel (UK), Schritt-für-Schritt-Routinen, Notfall-Karte und Euro-/Uhrzeit-Trainer.")
                    Spacer(Modifier.height(8.dp))
                    AuthBulletRow("Keine Strafen bei Fehlern, Vorlesefunktion, hoher Kontrast und PIN-geschützter Begleitungs-Bereich.")
                }

                AccessibleCard(
                    containerColor = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.55f)
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Filled.Lock,
                            contentDescription = "Datenschutz",
                            tint = MaterialTheme.colorScheme.primary,
                            modifier = Modifier.size(22.dp)
                        )
                        Text(
                            text = "Du entscheidest: Lokal oder mit Konto",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                    }
                    Spacer(Modifier.height(6.dp))
                    Text(
                        text = "Im Gast-Modus bleiben alle deine Daten nur auf diesem Gerät – ganz ohne Anmeldung und ohne Cloud. Optional kannst du dich mit Google anmelden, um deinen Lernstand online zu sichern.",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                }

                if (!errorMessage.isNullOrBlank()) {
                    AccessibleCard(
                        containerColor = MaterialTheme.colorScheme.errorContainer
                    ) {
                        Text(
                            text = errorMessage,
                            style = MaterialTheme.typography.bodyLarge,
                            color = MaterialTheme.colorScheme.onErrorContainer
                        )
                    }
                }

                if (isSigningIn) {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 12.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            CircularProgressIndicator(modifier = Modifier.size(28.dp))
                            Text(
                                text = "Anmeldung läuft…",
                                style = MaterialTheme.typography.titleMedium
                            )
                        }
                    }
                } else {
                    Column(
                        modifier = Modifier.fillMaxWidth(),
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        AccessiblePrimaryButton(
                            text = "Als Gast starten (ohne Konto)",
                            onClick = onContinueAsGuestClick,
                            icon = Icons.Filled.Person,
                            testTag = "guest_sign_in_button",
                            modifier = Modifier.fillMaxWidth()
                        )
                        if (isCloudAvailable) {
                            AccessibleSecondaryButton(
                                text = "Optional mit Google anmelden",
                                onClick = onSignInClick,
                                icon = Icons.AutoMirrored.Filled.Login,
                                testTag = "google_sign_in_button",
                                modifier = Modifier.fillMaxWidth()
                            )
                        }
                    }
                }

                Spacer(Modifier.height(12.dp))
            }
        }
    }
}

@Composable
private fun AuthBulletRow(text: String) {
    Row(
        verticalAlignment = Alignment.Top,
        horizontalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        Icon(
            imageVector = Icons.Filled.CheckCircle,
            contentDescription = null,
            tint = MaterialTheme.colorScheme.primary,
            modifier = Modifier
                .padding(top = 2.dp)
                .size(20.dp)
        )
        Text(
            text = text,
            style = MaterialTheme.typography.bodyLarge,
            color = MaterialTheme.colorScheme.onSurface
        )
    }
}
