package com.example.findit.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val LightColorScheme = lightColorScheme(
    primary = BrownPrimary,
    onPrimary = Color.White,
    primaryContainer = BrownContainer,
    onPrimaryContainer = OnBrownContainer,
    secondary = BrownSecondary,
    onSecondary = Color.White,
    secondaryContainer = BrownSecondaryContainer,
    onSecondaryContainer = OnBrownContainer,
    background = GreyBackground,
    onBackground = TextPrimary,
    surface = GreySurface,
    onSurface = TextPrimary,
    surfaceVariant = GreySurfaceVariant,
    onSurfaceVariant = TextSecondary,
    outline = GreyOutline
)

private val DarkColorScheme = darkColorScheme(
    primary = BrownContainer,
    onPrimary = OnBrownContainer,
    primaryContainer = BrownPrimary,
    onPrimaryContainer = Color.White,
    secondary = BrownSecondaryContainer,
    onSecondary = OnBrownContainer,
    background = Color(0xFF1A1A1A),
    onBackground = Color(0xFFE0E0E0),
    surface = Color(0xFF242424),
    onSurface = Color(0xFFE0E0E0),
    surfaceVariant = Color(0xFF333333),
    onSurfaceVariant = Color(0xFFB0B0B0),
    outline = Color(0xFF555555)
)

@Composable
fun FindItTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val colorScheme = if (darkTheme) DarkColorScheme else LightColorScheme

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = content
    )
}
