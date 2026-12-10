package com.example.ui.theme

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.Immutable
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp

@Immutable
data class AccessibilityUiConfig(
    val highContrast: Boolean = false,
    val largeButtons: Boolean = false,
    val simpleNavigation: Boolean = false,
    val simplifiedLanguage: Boolean = true,
    val pictureSupport: Boolean = true,
    val reducedMotion: Boolean = false,
    val alternativeInput: Boolean = false,
    val fontScale: Float = 1.0f
) {
    val buttonMinHeight: Dp get() = if (largeButtons) 68.dp else 54.dp
    val cardBorderWidth: Dp get() = if (highContrast) 2.5.dp else 1.dp
    val sectionSpacing: Dp get() = if (largeButtons || simpleNavigation) 20.dp else 14.dp
}

val LocalAccessibilityUiConfig = staticCompositionLocalOf { AccessibilityUiConfig() }

private val StandardLightColorScheme = lightColorScheme(
    primary = SageTealPrimary,
    onPrimary = SageTealOnPrimary,
    primaryContainer = SageTealContainer,
    onPrimaryContainer = SageTealOnContainer,
    secondary = WarmAmberSecondary,
    onSecondary = WarmAmberOnSecondary,
    secondaryContainer = WarmAmberContainer,
    onSecondaryContainer = WarmAmberOnContainer,
    tertiary = SoftIndigoTertiary,
    onTertiary = SoftIndigoOnTertiary,
    tertiaryContainer = SoftIndigoContainer,
    onTertiaryContainer = SoftIndigoOnContainer,
    background = WarmIvoryBackground,
    onBackground = DeepSlateInk,
    surface = SoftCardSurface,
    onSurface = DeepSlateInk,
    surfaceVariant = SoftMutedSurfaceVariant,
    onSurfaceVariant = SlateOnSurfaceVariant,
    outline = GentleOutline,
    error = GentleNoticeCoral,
    onError = SageTealOnPrimary,
    errorContainer = GentleNoticeContainer,
    onErrorContainer = DeepSlateInk
)

private val ColorErrorHighContrast = androidx.compose.ui.graphics.Color(0xFF7A0000)

private val HighContrastLightColorScheme = lightColorScheme(
    primary = HighContrastPrimary,
    onPrimary = HighContrastOnPrimary,
    primaryContainer = HighContrastPrimaryContainer,
    onPrimaryContainer = HighContrastOnPrimaryContainer,
    secondary = HighContrastSecondary,
    onSecondary = HighContrastOnSecondary,
    secondaryContainer = HighContrastSecondaryContainer,
    onSecondaryContainer = HighContrastOnSecondaryContainer,
    tertiary = HighContrastSecondary,
    onTertiary = HighContrastOnSecondary,
    tertiaryContainer = HighContrastPrimaryContainer,
    onTertiaryContainer = HighContrastOnPrimaryContainer,
    background = HighContrastBackground,
    onBackground = HighContrastOnBackground,
    surface = HighContrastSurface,
    onSurface = HighContrastOnBackground,
    surfaceVariant = HighContrastSurfaceVariant,
    onSurfaceVariant = HighContrastOnBackground,
    outline = HighContrastOutline,
    error = ColorErrorHighContrast,
    onError = HighContrastOnPrimary,
    errorContainer = HighContrastPrimaryContainer,
    onErrorContainer = HighContrastOnBackground
)

private val LernWegShapes = Shapes(
    small = RoundedCornerShape(12.dp),
    medium = RoundedCornerShape(18.dp),
    large = RoundedCornerShape(24.dp),
    extraLarge = RoundedCornerShape(28.dp)
)

@Composable
fun LernWegTheme(
    config: AccessibilityUiConfig = AccessibilityUiConfig(),
    content: @Composable () -> Unit
) {
    val colorScheme = if (config.highContrast) {
        HighContrastLightColorScheme
    } else {
        StandardLightColorScheme
    }
    val typography = buildLernWegTypography(config.fontScale)

    CompositionLocalProvider(LocalAccessibilityUiConfig provides config) {
        MaterialTheme(
            colorScheme = colorScheme,
            typography = typography,
            shapes = LernWegShapes,
            content = content
        )
    }
}
