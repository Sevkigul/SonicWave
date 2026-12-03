package com.sevki.sonicwave.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Typography
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

val Ink900 = Color(0xFF070B14)
val Ink800 = Color(0xFF0F1626)
val Ink700 = Color(0xFF172036)
val Ink600 = Color(0xFF243049)
val Mist100 = Color(0xFFE2E8F0)
val Mist400 = Color(0xFF94A3B8)

val Sky400 = Color(0xFF38BDF8)
val Pink400 = Color(0xFFF472B6)
val Lime400 = Color(0xFFA3E635)
val Amber400 = Color(0xFFFBBF24)
val Red400 = Color(0xFFF87171)

// The app always uses its own dark "sonar" look.
private val SonicColors = darkColorScheme(
    primary = Sky400,
    onPrimary = Ink900,
    secondary = Pink400,
    onSecondary = Ink900,
    tertiary = Lime400,
    background = Ink900,
    onBackground = Mist100,
    surface = Ink800,
    onSurface = Mist100,
    surfaceVariant = Ink700,
    onSurfaceVariant = Mist400,
    surfaceContainer = Ink800,
    surfaceContainerHigh = Ink700,
    surfaceContainerHighest = Ink600,
    outline = Ink600,
    error = Red400,
)

@Composable
fun SonicWaveTheme(content: @Composable () -> Unit) {
    MaterialTheme(colorScheme = SonicColors, typography = Typography(), content = content)
}
