package com.rhymerya.heritage.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

private val LightColorScheme = lightColorScheme(
    primary = RoyalPurple,
    onPrimary = Color.White,
    primaryContainer = LavenderLight,
    onPrimaryContainer = DeepPurpleText,
    secondary = SoftPurple,
    onSecondary = Color.White,
    secondaryContainer = PastelPinkLight,
    onSecondaryContainer = DeepPurpleText,
    tertiary = PastelPinkDark,
    onTertiary = Color.White,
    tertiaryContainer = Lavender,
    onTertiaryContainer = DeepPurpleText,
    background = CreamBackground,
    onBackground = DeepPurpleText,
    surface = CreamSurface,
    onSurface = DeepPurpleText,
    surfaceVariant = CreamSurfaceVariant,
    onSurfaceVariant = MutedPurpleText,
    outline = LavenderDark
)

private val DarkColorScheme = darkColorScheme(
    primary = DarkPrimary,
    onPrimary = Color(0xFF33004D),
    primaryContainer = Color(0xFF4A148C),
    onPrimaryContainer = LavenderLight,
    secondary = DarkSecondary,
    onSecondary = Color(0xFF4A001F),
    secondaryContainer = Color(0xFF631E3A),
    onSecondaryContainer = PastelPinkLight,
    tertiary = DarkTertiary,
    onTertiary = Color(0xFF38004B),
    background = DarkBackground,
    onBackground = DarkTextPrimary,
    surface = DarkSurface,
    onSurface = DarkTextPrimary,
    surfaceVariant = DarkSurfaceVariant,
    onSurfaceVariant = DarkTextSecondary,
    outline = Color(0xFF6E5A7A)
)

val RhymeryaShapes = Shapes(
    small = RoundedCornerShape(12.dp),
    medium = RoundedCornerShape(20.dp),
    large = RoundedCornerShape(28.dp)
)

@Composable
fun RhymeryaTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val colorScheme = if (darkTheme) DarkColorScheme else LightColorScheme

    MaterialTheme(
        colorScheme = colorScheme,
        typography = RhymeryaTypography,
        shapes = RhymeryaShapes,
        content = content
    )
}
