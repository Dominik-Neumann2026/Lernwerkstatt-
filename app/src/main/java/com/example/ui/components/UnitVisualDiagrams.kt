package com.example.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.model.VisualDiagramType
import com.example.ui.theme.DomainAlltagColor
import com.example.ui.theme.DomainDigitalColor
import com.example.ui.theme.DomainFreizeitColor
import com.example.ui.theme.DomainGesundheitColor
import com.example.ui.theme.DomainKommunikationColor
import com.example.ui.theme.DomainLesenColor
import com.example.ui.theme.DomainMobilitaetColor
import com.example.ui.theme.DomainRechnenColor
import com.example.ui.theme.DomainSelbstbestimmungColor
import com.example.ui.theme.DomainSicherheitColor
import com.example.ui.theme.LocalAccessibilityUiConfig
import com.example.ui.theme.SuccessGreen
import kotlin.math.cos
import kotlin.math.min
import kotlin.math.sin

@Composable
fun UnitVisualDiagramCard(
    diagramType: VisualDiagramType,
    modifier: Modifier = Modifier
) {
    val a11y = LocalAccessibilityUiConfig.current
    Surface(
        modifier = modifier.fillMaxWidth(),
        shape = MaterialTheme.shapes.large,
        color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = if (a11y.highContrast) 1f else 0.55f),
        border = BorderStroke(a11y.cardBorderWidth, MaterialTheme.colorScheme.outline.copy(alpha = 0.7f))
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Text(
                text = diagramHeading(diagramType),
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onSurface
            )

            when (diagramType) {
                VisualDiagramType.DAILY_TIMELINE -> StepStripDiagram(
                    accent = DomainAlltagColor,
                    items = listOf(
                        "Morgens" to "Aufstehen & Plan prüfen",
                        "Mittags" to "Essen & kurze Pause",
                        "Abends" to "Ruhe & Vorbereitung"
                    )
                )

                VisualDiagramType.KITCHEN_SAFETY -> StepStripDiagram(
                    accent = DomainAlltagColor,
                    items = listOf(
                        "1. Hände" to "Gründlich waschen",
                        "2. Herd" to "Pfannengriff nach innen",
                        "3. Prüfen" to "Alle Schalter auf 0"
                    )
                )

                VisualDiagramType.EMERGENCY_NUMBERS -> EmergencyNumbersDiagram()

                VisualDiagramType.FIRE_AND_HOME_SAFETY -> StepStripDiagram(
                    accent = DomainSicherheitColor,
                    items = listOf(
                        "Ruhe" to "Rauchmelder ernst nehmen",
                        "Raus" to "Treppe nutzen, nie Lift",
                        "Hilfe" to "Draußen 112 anrufen"
                    )
                )

                VisualDiagramType.EMOTION_COMPASS -> EmotionCompassDiagram()

                VisualDiagramType.COMMUNICATION_STEPS -> StepStripDiagram(
                    accent = DomainKommunikationColor,
                    items = listOf(
                        "1. Stopp" to "Kurz durchatmen",
                        "2. Ich-Satz" to "Klar sagen, was ich brauche",
                        "3. Zuhören" to "Antwort in Ruhe aufnehmen"
                    )
                )

                VisualDiagramType.SIGNS_AND_SYMBOLS -> SignsSymbolsDiagram()

                VisualDiagramType.FORM_AND_LIST -> StepStripDiagram(
                    accent = DomainLesenColor,
                    items = listOf(
                        "Wer?" to "Name & Adresse",
                        "Was?" to "Anliegen kurz prüfen",
                        "Wann?" to "Datum & Unterschrift"
                    )
                )

                VisualDiagramType.EURO_MONEY -> EuroMoneyDiagram()

                VisualDiagramType.CLOCK_TIME -> ClockDiagram()

                VisualDiagramType.CALENDAR_WEEK -> CalendarWeekDiagram()

                VisualDiagramType.TRAFFIC_CROSSING -> TrafficLightDiagram()

                VisualDiagramType.BUS_AND_SHOPPING -> StepStripDiagram(
                    accent = DomainMobilitaetColor,
                    items = listOf(
                        "1. Prüfen" to "Linie, Richtung & Ticket",
                        "2. Merken" to "Ziel-Haltestelle beachten",
                        "3. Drücken" to "Stopp-Taste rechtzeitig"
                    )
                )

                VisualDiagramType.HEALTHY_PLATE -> HealthyPlateDiagram()

                VisualDiagramType.CALM_BREATHING -> CalmBreathingDiagram()

                VisualDiagramType.DIGITAL_SHIELD -> StepStripDiagram(
                    accent = DomainDigitalColor,
                    items = listOf(
                        "Geheim" to "Passwort & PIN nie teilen",
                        "Prüfen" to "Fremde Links nicht öffnen",
                        "Fragen" to "Bei Zweifel Hilfe holen"
                    )
                )

                VisualDiagramType.NATURE_WEATHER -> StepStripDiagram(
                    accent = DomainFreizeitColor,
                    items = listOf(
                        "Wetter" to "Vorher prüfen & passend anziehen",
                        "Wasser" to "Genug trinken & Sonnenschutz",
                        "Weg" to "Auf sicheren Wegen bleiben"
                    )
                )

                VisualDiagramType.CONTRACT_CHECK -> StepStripDiagram(
                    accent = DomainSelbstbestimmungColor,
                    items = listOf(
                        "1. Lesen" to "Kosten & Laufzeit prüfen",
                        "2. Zeit" to "Nie unter Druck unterschreiben",
                        "3. Fragen" to "Vertrauensperson hinzuziehen"
                    )
                )
            }
        }
    }
}

private fun diagramHeading(type: VisualDiagramType): String = when (type) {
    VisualDiagramType.DAILY_TIMELINE -> "Schaubild: Klarer Tagesablauf"
    VisualDiagramType.KITCHEN_SAFETY -> "Schaubild: Sicher in der Küche"
    VisualDiagramType.EMERGENCY_NUMBERS -> "Schaubild: Wichtige Notruf-Nummern"
    VisualDiagramType.FIRE_AND_HOME_SAFETY -> "Schaubild: Sicher handeln bei Alarm"
    VisualDiagramType.EMOTION_COMPASS -> "Schaubild: Gefühle erkennen"
    VisualDiagramType.COMMUNICATION_STEPS -> "Schaubild: Klar und freundlich sprechen"
    VisualDiagramType.SIGNS_AND_SYMBOLS -> "Schaubild: Wichtige Farben bei Schildern"
    VisualDiagramType.FORM_AND_LIST -> "Schaubild: Formulare Schritt für Schritt"
    VisualDiagramType.EURO_MONEY -> "Schaubild: Euro-Münzen und Scheine"
    VisualDiagramType.CLOCK_TIME -> "Schaubild: Analoge und digitale Uhr"
    VisualDiagramType.CALENDAR_WEEK -> "Schaubild: Die 7 Tage der Woche"
    VisualDiagramType.TRAFFIC_CROSSING -> "Schaubild: Sicher an der Ampel"
    VisualDiagramType.BUS_AND_SHOPPING -> "Schaubild: Entspannt unterwegs"
    VisualDiagramType.HEALTHY_PLATE -> "Schaubild: Ausgewogene Mahlzeit"
    VisualDiagramType.CALM_BREATHING -> "Schaubild: 4-6 Atem-Übung für Ruhe"
    VisualDiagramType.DIGITAL_SHIELD -> "Schaubild: Digitaler Schutzschild"
    VisualDiagramType.NATURE_WEATHER -> "Schaubild: Sicher draußen unterwegs"
    VisualDiagramType.CONTRACT_CHECK -> "Schaubild: Briefe & Verträge prüfen"
}

@Composable
private fun StepStripDiagram(
    accent: Color,
    items: List<Pair<String, String>>
) {
    val a11y = LocalAccessibilityUiConfig.current
    val chipBg = if (a11y.highContrast) MaterialTheme.colorScheme.surface else MaterialTheme.colorScheme.surface
    val badgeBg = if (a11y.highContrast) MaterialTheme.colorScheme.primary else accent
    val badgeFg = if (a11y.highContrast) MaterialTheme.colorScheme.onPrimary else Color.White

    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        items.forEach { (title, desc) ->
            Surface(
                modifier = Modifier.weight(1f),
                shape = MaterialTheme.shapes.medium,
                color = chipBg,
                border = BorderStroke(if (a11y.highContrast) 2.dp else 1.dp, badgeBg.copy(alpha = 0.65f))
            ) {
                Column(
                    modifier = Modifier.padding(10.dp),
                    verticalArrangement = Arrangement.spacedBy(6.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Box(
                        modifier = Modifier
                            .clip(RoundedCornerShape(999.dp))
                            .background(badgeBg)
                            .padding(horizontal = 10.dp, vertical = 4.dp)
                    ) {
                        Text(
                            text = title,
                            style = MaterialTheme.typography.labelMedium,
                            fontWeight = FontWeight.Bold,
                            color = badgeFg
                        )
                    }
                    Text(
                        text = desc,
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurface,
                        textAlign = TextAlign.Center
                    )
                }
            }
        }
    }
}

@Composable
private fun EmergencyNumbersDiagram() {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        EmergencyNumberTile(
            number = "112",
            title = "Feuerwehr & Notarzt",
            detail = "Bei Feuer, Unfall oder Atemnot",
            accent = DomainSicherheitColor,
            modifier = Modifier.weight(1f)
        )
        EmergencyNumberTile(
            number = "110",
            title = "Polizei",
            detail = "Bei Gefahr, Diebstahl oder Bedrohung",
            accent = DomainDigitalColor,
            modifier = Modifier.weight(1f)
        )
    }
}

@Composable
private fun EmergencyNumberTile(
    number: String,
    title: String,
    detail: String,
    accent: Color,
    modifier: Modifier = Modifier
) {
    val a11y = LocalAccessibilityUiConfig.current
    val badgeColor = if (a11y.highContrast) MaterialTheme.colorScheme.primary else accent
    Surface(
        modifier = modifier,
        shape = MaterialTheme.shapes.medium,
        color = MaterialTheme.colorScheme.surface,
        border = BorderStroke(2.dp, badgeColor)
    ) {
        Column(
            modifier = Modifier.padding(12.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(4.dp)
        ) {
            Text(
                text = number,
                style = MaterialTheme.typography.headlineMedium,
                fontWeight = FontWeight.Bold,
                color = badgeColor
            )
            Text(
                text = title,
                style = MaterialTheme.typography.labelLarge,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onSurface,
                textAlign = TextAlign.Center
            )
            Text(
                text = detail,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                textAlign = TextAlign.Center
            )
        }
    }
}

@Composable
private fun EuroMoneyDiagram() {
    val coins = listOf(
        "1 €" to Color(0xFFD4A017),
        "2 €" to Color(0xFFB8860B),
        "5 €" to Color(0xFF7B8FA1),
        "10 €" to Color(0xFFC96A5B),
        "20 €" to Color(0xFF3E7CB1)
    )
    val a11y = LocalAccessibilityUiConfig.current
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(6.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        coins.forEachIndexed { idx, (label, color) ->
            val bg = if (a11y.highContrast) MaterialTheme.colorScheme.primary else color
            val isCoin = idx < 2
            Box(
                modifier = Modifier
                    .weight(1f)
                    .height(if (isCoin) 56.dp else 46.dp)
                    .clip(if (isCoin) CircleShape else RoundedCornerShape(10.dp))
                    .background(bg),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = label,
                    style = MaterialTheme.typography.labelLarge,
                    fontWeight = FontWeight.Bold,
                    color = Color.White
                )
            }
        }
    }
}

@Composable
private fun ClockDiagram() {
    val primary = MaterialTheme.colorScheme.primary
    val secondary = MaterialTheme.colorScheme.secondary
    val onSurface = MaterialTheme.colorScheme.onSurface
    val surface = MaterialTheme.colorScheme.surface

    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(16.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box(modifier = Modifier.size(104.dp)) {
            Canvas(modifier = Modifier.fillMaxSize()) {
                val radius = min(size.width, size.height) * 0.45f
                val center = Offset(size.width / 2f, size.height / 2f)
                drawCircle(color = surface, radius = radius, center = center)
                drawCircle(
                    color = primary,
                    radius = radius,
                    center = center,
                    style = Stroke(width = 6f)
                )
                for (hour in 0 until 12) {
                    val angle = Math.toRadians((hour * 30 - 90).toDouble())
                    val outer = Offset(
                        center.x + (radius * 0.86f * cos(angle)).toFloat(),
                        center.y + (radius * 0.86f * sin(angle)).toFloat()
                    )
                    val inner = Offset(
                        center.x + (radius * 0.72f * cos(angle)).toFloat(),
                        center.y + (radius * 0.72f * sin(angle)).toFloat()
                    )
                    drawLine(onSurface, inner, outer, strokeWidth = 4f, cap = StrokeCap.Round)
                }
                // Hour hand at 9:30 (pointing between 9 and 10)
                val hourAngle = Math.toRadians((285 - 90).toDouble())
                drawLine(
                    color = onSurface,
                    start = center,
                    end = Offset(
                        center.x + (radius * 0.48f * cos(hourAngle)).toFloat(),
                        center.y + (radius * 0.48f * sin(hourAngle)).toFloat()
                    ),
                    strokeWidth = 7f,
                    cap = StrokeCap.Round
                )
                // Minute hand at 30 (pointing down to 6)
                drawLine(
                    color = secondary,
                    start = center,
                    end = Offset(center.x, center.y + radius * 0.68f),
                    strokeWidth = 5f,
                    cap = StrokeCap.Round
                )
                drawCircle(color = primary, radius = 6f, center = center)
            }
        }
        Column(
            modifier = Modifier.weight(1f),
            verticalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            Surface(
                shape = MaterialTheme.shapes.small,
                color = MaterialTheme.colorScheme.surface,
                border = BorderStroke(1.5.dp, primary)
            ) {
                Text(
                    text = "09:30 Uhr",
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.Bold,
                    color = primary,
                    modifier = Modifier.padding(horizontal = 14.dp, vertical = 6.dp)
                )
            }
            Text(
                text = "Kurzer Zeiger = Stunde\nLanger Zeiger = Minute (halb zehn)",
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurface
            )
        }
    }
}

@Composable
private fun CalendarWeekDiagram() {
    val days = listOf("Mo", "Di", "Mi", "Do", "Fr", "Sa", "So")
    val a11y = LocalAccessibilityUiConfig.current
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(4.dp)
    ) {
        days.forEachIndexed { idx, day ->
            val isWeekend = idx >= 5
            val bg = when {
                a11y.highContrast && isWeekend -> MaterialTheme.colorScheme.secondary
                a11y.highContrast -> MaterialTheme.colorScheme.surface
                isWeekend -> MaterialTheme.colorScheme.secondaryContainer
                else -> MaterialTheme.colorScheme.surface
            }
            val fg = if (a11y.highContrast && isWeekend) {
                MaterialTheme.colorScheme.onSecondary
            } else {
                MaterialTheme.colorScheme.onSurface
            }
            Surface(
                modifier = Modifier.weight(1f),
                shape = RoundedCornerShape(10.dp),
                color = bg,
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline)
            ) {
                Text(
                    text = day,
                    style = MaterialTheme.typography.labelLarge,
                    fontWeight = FontWeight.Bold,
                    color = fg,
                    textAlign = TextAlign.Center,
                    modifier = Modifier.padding(vertical = 10.dp)
                )
            }
        }
    }
}

@Composable
private fun TrafficLightDiagram() {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(14.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box(modifier = Modifier.size(width = 56.dp, height = 110.dp)) {
            Canvas(modifier = Modifier.fillMaxSize()) {
                drawRoundRect(
                    color = Color(0xFF263238),
                    cornerRadius = CornerRadius(14f, 14f),
                    size = size
                )
                val cx = size.width / 2f
                val r = size.width * 0.28f
                drawCircle(color = Color(0xFFD32F2F), radius = r, center = Offset(cx, size.height * 0.25f))
                drawCircle(color = Color(0xFF2E7D32), radius = r, center = Offset(cx, size.height * 0.72f))
            }
        }
        Column(
            modifier = Modifier.weight(1f),
            verticalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            Text(
                text = "Rot = Stehen bleiben",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold,
                color = DomainSicherheitColor
            )
            Text(
                text = "Grün = Links, rechts, links schauen, dann gehen",
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurface
            )
        }
    }
}

@Composable
private fun SignsSymbolsDiagram() {
    StepStripDiagram(
        accent = DomainLesenColor,
        items = listOf(
            "Grün" to "Notausgang & Rettung",
            "Rot" to "Stopp & Verbot",
            "Gelb" to "Achtung & Warnung"
        )
    )
}

@Composable
private fun EmotionCompassDiagram() {
    StepStripDiagram(
        accent = DomainKommunikationColor,
        items = listOf(
            "Ruhig" to "Ich fühle mich sicher",
            "Wütend" to "Erst atmen, dann reden",
            "Überfordert" to "Kurze Pause nehmen"
        )
    )
}

@Composable
private fun HealthyPlateDiagram() {
    val vegColor = SuccessGreen
    val carbColor = DomainRechnenColor
    val proteinColor = DomainAlltagColor
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(14.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box(modifier = Modifier.size(92.dp)) {
            Canvas(modifier = Modifier.fillMaxSize()) {
                val diameter = min(size.width, size.height) * 0.92f
                val topLeft = Offset((size.width - diameter) / 2f, (size.height - diameter) / 2f)
                val arcSize = Size(diameter, diameter)
                drawArc(vegColor, startAngle = 90f, sweepAngle = 180f, useCenter = true, topLeft = topLeft, size = arcSize)
                drawArc(carbColor, startAngle = 270f, sweepAngle = 90f, useCenter = true, topLeft = topLeft, size = arcSize)
                drawArc(proteinColor, startAngle = 0f, sweepAngle = 90f, useCenter = true, topLeft = topLeft, size = arcSize)
            }
        }
        Column(
            modifier = Modifier.weight(1f),
            verticalArrangement = Arrangement.spacedBy(4.dp)
        ) {
            Text("½ Teller: Gemüse & Obst", style = MaterialTheme.typography.bodyMedium, fontWeight = FontWeight.Bold)
            Text("¼ Teller: Brot, Reis, Kartoffeln", style = MaterialTheme.typography.bodyMedium)
            Text("¼ Teller: Bohnen, Käse, Ei oder Fisch", style = MaterialTheme.typography.bodyMedium)
            Text("Dazu: 1 Glas Wasser", style = MaterialTheme.typography.labelMedium, color = MaterialTheme.colorScheme.primary)
        }
    }
}

@Composable
private fun CalmBreathingDiagram() {
    StepStripDiagram(
        accent = DomainGesundheitColor,
        items = listOf(
            "4 Sek." to "Ruhig durch die Nase einatmen",
            "Kurz" to "Schultern locker lassen",
            "6 Sek." to "Langsam ausatmen"
        )
    )
}
