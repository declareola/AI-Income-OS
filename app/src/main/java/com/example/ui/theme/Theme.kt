package com.example.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val PrecisionColorScheme = lightColorScheme(
    primary = DeepNavy,
    onPrimary = SlateBackground,
    primaryContainer = DeepNavy,
    onPrimaryContainer = SupportContainer,
    secondary = PrecisionBlue,
    onSecondary = SlateBackground,
    secondaryContainer = SupportContainer,
    onSecondaryContainer = PrecisionBlue,
    tertiary = SuccessGreen,
    onTertiary = SlateBackground,
    background = SlateBackground,
    onBackground = DeepNavy,
    surface = SlateBackground,
    onSurface = DeepNavy,
    surfaceVariant = HighlightBlueVariant,
    onSurfaceVariant = NeutralGray,
    outline = NeutralGray,
    outlineVariant = SoftGrayBorder,
    error = ErrorRed,
    errorContainer = ErrorContainerRed,
    onErrorContainer = ErrorTextOnContainer
)

private val CosmicDarkColorScheme = darkColorScheme(
    primary = SlateBackground,
    onPrimary = DeepNavy,
    primaryContainer = Color(0xFF1E3554),
    onPrimaryContainer = SlateBackground,
    secondary = PrecisionBlue,
    onSecondary = SlateBackground,
    secondaryContainer = Color(0xFF112F55),
    onSecondaryContainer = PrecisionBlue,
    tertiary = SuccessGreen,
    onTertiary = DeepNavy,
    background = DeepNavy,
    onBackground = SlateBackground,
    surface = Color(0xFF14243B),
    onSurface = SlateBackground,
    surfaceVariant = Color(0xFF1B2E49),
    onSurfaceVariant = SoftGrayBorder,
    outline = NeutralGray,
    outlineVariant = SoftGrayBorder,
    error = ErrorRed,
    errorContainer = ErrorContainerRed,
    onErrorContainer = ErrorTextOnContainer
)

@Composable
fun MyApplicationTheme(
    darkTheme: Boolean = false,
    content: @Composable () -> Unit
) {
    val colors = if (darkTheme) CosmicDarkColorScheme else PrecisionColorScheme
    MaterialTheme(
        colorScheme = colors,
        typography = Typography,
        content = content
    )
}
