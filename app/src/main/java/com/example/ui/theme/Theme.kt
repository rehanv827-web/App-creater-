package com.example.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val VibrantPaletteColorScheme = lightColorScheme(
    primary = VibrantIndigoPrimary,
    onPrimary = Color.White,
    secondary = VibrantPurpleSecondary,
    onSecondary = Color.White,
    tertiary = VibrantPinkAccent,
    onTertiary = Color.White,
    background = SlateCanvasBackground,
    onBackground = TextSlateDark,
    surface = PureWhiteCard,
    onSurface = TextSlateDark,
    surfaceVariant = SoftSlateVariant,
    onSurfaceVariant = TextSlateMuted,
    outline = SubtleBorderColor
)

@Composable
fun ThemeStoreTheme(
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = VibrantPaletteColorScheme,
        typography = Typography,
        content = content
    )
}
