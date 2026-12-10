package com.example.ui.components

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.defaultMinSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.Chat
import androidx.compose.material.icons.automirrored.filled.MenuBook
import androidx.compose.material.icons.automirrored.filled.VolumeUp
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.DirectionsBus
import androidx.compose.material.icons.filled.EmojiEvents
import androidx.compose.material.icons.filled.Euro
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Gavel
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Lightbulb
import androidx.compose.material.icons.filled.Park
import androidx.compose.material.icons.filled.Shield
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.filled.StopCircle
import androidx.compose.material.icons.filled.WorkspacePremium
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.PrimaryTabRow
import androidx.compose.material3.Surface
import androidx.compose.material3.Tab
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.Immutable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.ui.theme.LocalAccessibilityUiConfig
import com.example.ui.theme.SuccessGreen
import com.example.ui.theme.SuccessGreenContainer

fun iconForKey(iconKey: String): ImageVector = when (iconKey) {
    "home" -> Icons.Filled.Home
    "shield" -> Icons.Filled.Shield
    "chat" -> Icons.AutoMirrored.Filled.Chat
    "book" -> Icons.AutoMirrored.Filled.MenuBook
    "money" -> Icons.Filled.Euro
    "bus" -> Icons.Filled.DirectionsBus
    "heart" -> Icons.Filled.Favorite
    "spark" -> Icons.Filled.AutoAwesome
    "star" -> Icons.Filled.Star
    "trophy" -> Icons.Filled.EmojiEvents
    "medal" -> Icons.Filled.WorkspacePremium
    "park" -> Icons.Filled.Park
    "balance" -> Icons.Filled.Gavel
    else -> Icons.Filled.AutoAwesome
}

@Composable
fun AccessibleCard(
    modifier: Modifier = Modifier,
    containerColor: Color = MaterialTheme.colorScheme.surface,
    accentBorderColor: Color? = null,
    onClick: (() -> Unit)? = null,
    content: @Composable ColumnScope.() -> Unit
) {
    val a11y = LocalAccessibilityUiConfig.current
    val borderColor = accentBorderColor
        ?: if (a11y.highContrast) MaterialTheme.colorScheme.outline else MaterialTheme.colorScheme.outline.copy(alpha = 0.65f)
    val border = BorderStroke(a11y.cardBorderWidth, borderColor)
    val elevation = CardDefaults.cardElevation(
        defaultElevation = if (a11y.highContrast) 0.dp else 1.5.dp
    )

    if (onClick != null) {
        Card(
            onClick = onClick,
            modifier = modifier,
            shape = MaterialTheme.shapes.large,
            colors = CardDefaults.cardColors(containerColor = containerColor),
            border = border,
            elevation = elevation
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(if (a11y.largeButtons) 20.dp else 16.dp),
                content = content
            )
        }
    } else {
        Card(
            modifier = modifier,
            shape = MaterialTheme.shapes.large,
            colors = CardDefaults.cardColors(containerColor = containerColor),
            border = border,
            elevation = elevation
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(if (a11y.largeButtons) 20.dp else 16.dp),
                content = content
            )
        }
    }
}

@Composable
fun AccessiblePrimaryButton(
    text: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    testTag: String = "primary_button",
    icon: ImageVector? = null,
    enabled: Boolean = true
) {
    val a11y = LocalAccessibilityUiConfig.current
    Button(
        onClick = onClick,
        enabled = enabled,
        modifier = modifier
            .defaultMinSize(minWidth = 48.dp, minHeight = a11y.buttonMinHeight)
            .testTag(testTag),
        shape = MaterialTheme.shapes.medium,
        contentPadding = PaddingValues(horizontal = 20.dp, vertical = 14.dp)
    ) {
        if (icon != null) {
            Icon(
                imageVector = icon,
                contentDescription = null,
                modifier = Modifier.size(22.dp)
            )
            Spacer(Modifier.width(10.dp))
        }
        Text(
            text = text,
            style = MaterialTheme.typography.labelLarge
        )
    }
}

@Composable
fun AccessibleSecondaryButton(
    text: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    testTag: String = "secondary_button",
    icon: ImageVector? = null,
    enabled: Boolean = true
) {
    val a11y = LocalAccessibilityUiConfig.current
    OutlinedButton(
        onClick = onClick,
        enabled = enabled,
        modifier = modifier
            .defaultMinSize(minWidth = 48.dp, minHeight = a11y.buttonMinHeight)
            .testTag(testTag),
        shape = MaterialTheme.shapes.medium,
        border = BorderStroke(
            width = if (a11y.highContrast) 2.5.dp else 1.5.dp,
            color = MaterialTheme.colorScheme.primary
        ),
        contentPadding = PaddingValues(horizontal = 18.dp, vertical = 12.dp)
    ) {
        if (icon != null) {
            Icon(
                imageVector = icon,
                contentDescription = null,
                modifier = Modifier.size(20.dp)
            )
            Spacer(Modifier.width(8.dp))
        }
        Text(
            text = text,
            style = MaterialTheme.typography.labelLarge
        )
    }
}

@Composable
fun SpeakButton(
    textToSpeak: String,
    ttsEnabled: Boolean,
    isSpeaking: Boolean,
    onSpeak: (String) -> Unit,
    onStop: () -> Unit,
    modifier: Modifier = Modifier,
    label: String = "Vorlesen",
    compact: Boolean = false,
    testTag: String = "speak_button"
) {
    if (!ttsEnabled) return
    val a11y = LocalAccessibilityUiConfig.current
    val activeLabel = if (isSpeaking) "Stopp" else label
    FilledTonalButton(
        onClick = {
            if (isSpeaking) onStop() else onSpeak(textToSpeak)
        },
        modifier = modifier
            .defaultMinSize(
                minWidth = 48.dp,
                minHeight = if (compact) 48.dp else a11y.buttonMinHeight
            )
            .testTag(testTag),
        shape = MaterialTheme.shapes.medium,
        colors = ButtonDefaults.filledTonalButtonColors(
            containerColor = if (isSpeaking) {
                MaterialTheme.colorScheme.secondaryContainer
            } else {
                MaterialTheme.colorScheme.primaryContainer
            },
            contentColor = if (isSpeaking) {
                MaterialTheme.colorScheme.onSecondaryContainer
            } else {
                MaterialTheme.colorScheme.onPrimaryContainer
            }
        ),
        contentPadding = PaddingValues(
            horizontal = if (compact) 14.dp else 18.dp,
            vertical = 10.dp
        )
    ) {
        Icon(
            imageVector = if (isSpeaking) Icons.Filled.StopCircle else Icons.AutoMirrored.Filled.VolumeUp,
            contentDescription = activeLabel,
            modifier = Modifier.size(22.dp)
        )
        if (!compact || label.isNotEmpty()) {
            Spacer(Modifier.width(8.dp))
            Text(
                text = activeLabel,
                style = MaterialTheme.typography.labelLarge
            )
        }
    }
}

@Composable
fun MasteryProgressBar(
    progress: Float,
    label: String,
    detail: String,
    accentColor: Color = MaterialTheme.colorScheme.primary,
    modifier: Modifier = Modifier
) {
    Column(modifier = modifier.fillMaxWidth()) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = label,
                style = MaterialTheme.typography.labelMedium,
                color = MaterialTheme.colorScheme.onSurface
            )
            Text(
                text = detail,
                style = MaterialTheme.typography.labelMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
        Spacer(Modifier.height(6.dp))
        LinearProgressIndicator(
            progress = { progress.coerceIn(0f, 1f) },
            modifier = Modifier
                .fillMaxWidth()
                .height(10.dp)
                .clip(RoundedCornerShape(999.dp)),
            color = accentColor,
            trackColor = MaterialTheme.colorScheme.surfaceVariant
        )
    }
}

@Composable
fun EncouragingFeedbackBanner(
    visible: Boolean,
    isSuccess: Boolean,
    title: String,
    message: String,
    ttsEnabled: Boolean,
    isSpeaking: Boolean,
    onSpeak: (String) -> Unit,
    onStop: () -> Unit,
    modifier: Modifier = Modifier
) {
    val a11y = LocalAccessibilityUiConfig.current
    val container = if (a11y.highContrast) {
        if (isSuccess) MaterialTheme.colorScheme.secondaryContainer else MaterialTheme.colorScheme.primaryContainer
    } else {
        if (isSuccess) SuccessGreenContainer else MaterialTheme.colorScheme.secondaryContainer
    }
    val iconTint = if (a11y.highContrast) {
        MaterialTheme.colorScheme.onBackground
    } else {
        if (isSuccess) SuccessGreen else MaterialTheme.colorScheme.secondary
    }

    val bannerBody: @Composable () -> Unit = {
        Surface(
            modifier = modifier.fillMaxWidth(),
            shape = MaterialTheme.shapes.large,
            color = container,
            border = BorderStroke(
                width = if (a11y.highContrast) 2.5.dp else 1.5.dp,
                color = iconTint.copy(alpha = 0.7f)
            )
        ) {
            Column(
                modifier = Modifier.padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Icon(
                        imageVector = if (isSuccess) Icons.Filled.CheckCircle else Icons.Filled.Lightbulb,
                        contentDescription = null,
                        tint = iconTint,
                        modifier = Modifier.size(26.dp)
                    )
                    Text(
                        text = title,
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                }
                Text(
                    text = message,
                    style = MaterialTheme.typography.bodyLarge,
                    color = MaterialTheme.colorScheme.onSurface
                )
                if (ttsEnabled) {
                    SpeakButton(
                        textToSpeak = "$title. $message",
                        ttsEnabled = ttsEnabled,
                        isSpeaking = isSpeaking,
                        onSpeak = onSpeak,
                        onStop = onStop,
                        label = "Erklärung vorlesen",
                        compact = true,
                        testTag = "feedback_speak_button"
                    )
                }
            }
        }
    }

    if (a11y.reducedMotion) {
        if (visible) bannerBody()
    } else {
        AnimatedVisibility(
            visible = visible,
            enter = fadeIn(),
            exit = fadeOut()
        ) {
            bannerBody()
        }
    }
}

@Composable
fun AlternativeInputBar(
    optionCount: Int,
    highlightedIndex: Int,
    onStepNext: () -> Unit,
    onConfirmHighlighted: () -> Unit,
    onQuickSelect: (Int) -> Unit,
    enabled: Boolean,
    modifier: Modifier = Modifier
) {
    val a11y = LocalAccessibilityUiConfig.current
    Surface(
        modifier = modifier.fillMaxWidth(),
        shape = MaterialTheme.shapes.large,
        color = MaterialTheme.colorScheme.surfaceVariant,
        border = BorderStroke(a11y.cardBorderWidth, MaterialTheme.colorScheme.outline)
    ) {
        Column(
            modifier = Modifier.padding(14.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Text(
                text = "Alternative Bedienung (Tasten oder Schritt-Auswahl)",
                style = MaterialTheme.typography.labelLarge,
                color = MaterialTheme.colorScheme.onSurface
            )
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                for (index in 0 until optionCount) {
                    val isFocused = index == highlightedIndex
                    Button(
                        onClick = { onQuickSelect(index) },
                        enabled = enabled,
                        modifier = Modifier
                            .weight(1f)
                            .defaultMinSize(minHeight = 52.dp)
                            .testTag("alt_quick_select_${index + 1}"),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = if (isFocused) {
                                MaterialTheme.colorScheme.secondary
                            } else {
                                MaterialTheme.colorScheme.primary
                            }
                        ),
                        shape = MaterialTheme.shapes.medium,
                        contentPadding = PaddingValues(vertical = 10.dp)
                    ) {
                        Text(
                            text = "${index + 1}",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }
            }
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                OutlinedButton(
                    onClick = onStepNext,
                    enabled = enabled,
                    modifier = Modifier
                        .weight(1f)
                        .defaultMinSize(minHeight = 52.dp)
                        .testTag("alt_scan_next"),
                    shape = MaterialTheme.shapes.medium
                ) {
                    Text("Weiter (${highlightedIndex + 1}/$optionCount)")
                }
                Button(
                    onClick = onConfirmHighlighted,
                    enabled = enabled,
                    modifier = Modifier
                        .weight(1f)
                        .defaultMinSize(minHeight = 52.dp)
                        .testTag("alt_scan_confirm"),
                    shape = MaterialTheme.shapes.medium
                ) {
                    Text("Auswählen")
                }
            }
        }
    }
}

@Composable
fun DomainBadgeCircle(
    iconKey: String,
    accentColor: Color,
    sizeDp: Int = 44,
    modifier: Modifier = Modifier
) {
    val a11y = LocalAccessibilityUiConfig.current
    val bg = if (a11y.highContrast) MaterialTheme.colorScheme.primary else accentColor.copy(alpha = 0.16f)
    val fg = if (a11y.highContrast) MaterialTheme.colorScheme.onPrimary else accentColor
    Box(
        modifier = modifier
            .size(sizeDp.dp)
            .clip(CircleShape)
            .background(bg),
        contentAlignment = Alignment.Center
    ) {
        Icon(
            imageVector = iconForKey(iconKey),
            contentDescription = null,
            tint = fg,
            modifier = Modifier.size((sizeDp * 0.54f).dp)
        )
    }
}

@Immutable
data class AccessibleTabItem(
    val label: String,
    val icon: ImageVector? = null,
    val testTag: String = ""
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AccessibleTabBar(
    tabs: List<AccessibleTabItem>,
    selectedIndex: Int,
    onSelect: (Int) -> Unit,
    modifier: Modifier = Modifier
) {
    val a11y = LocalAccessibilityUiConfig.current
    val safeIndex = selectedIndex.coerceIn(0, (tabs.size - 1).coerceAtLeast(0))

    Surface(
        modifier = modifier.fillMaxWidth(),
        shape = MaterialTheme.shapes.large,
        color = MaterialTheme.colorScheme.surfaceVariant.copy(
            alpha = if (a11y.highContrast) 1f else 0.65f
        ),
        border = BorderStroke(
            width = if (a11y.highContrast) 2.dp else 1.dp,
            color = MaterialTheme.colorScheme.outline.copy(alpha = if (a11y.highContrast) 1f else 0.45f)
        )
    ) {
        PrimaryTabRow(
            selectedTabIndex = safeIndex,
            containerColor = Color.Transparent,
            contentColor = MaterialTheme.colorScheme.primary,
            divider = {}
        ) {
            tabs.forEachIndexed { index, tab ->
                val selected = index == safeIndex
                Tab(
                    selected = selected,
                    onClick = { onSelect(index) },
                    modifier = Modifier
                        .defaultMinSize(minHeight = 52.dp)
                        .then(if (tab.testTag.isNotEmpty()) Modifier.testTag(tab.testTag) else Modifier),
                    selectedContentColor = MaterialTheme.colorScheme.primary,
                    unselectedContentColor = MaterialTheme.colorScheme.onSurfaceVariant,
                    text = {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            if (tab.icon != null) {
                                Icon(
                                    imageVector = tab.icon,
                                    contentDescription = null,
                                    modifier = Modifier.size(18.dp)
                                )
                            }
                            Text(
                                text = tab.label,
                                style = MaterialTheme.typography.labelLarge,
                                fontWeight = if (selected) FontWeight.Bold else FontWeight.Medium,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis
                            )
                        }
                    }
                )
            }
        }
    }
}
