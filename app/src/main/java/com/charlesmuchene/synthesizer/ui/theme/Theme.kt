package com.charlesmuchene.synthesizer.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable

private val DarkColorScheme = darkColorScheme(
    primary = Teal,
    secondary = LightBlue,
    background = DeepBlue,
    surface = DeepBlue,
    onPrimary = DeepBlue,
    onSecondary = DeepBlue,
    onBackground = LightGrey,
    onSurface = LightGrey
)

private val LightColorScheme = lightColorScheme(
    primary = OceanBlue,
    secondary = Teal,
    background = LightGrey,
    surface = LightGrey,
    onPrimary = LightGrey,
    onSecondary = DarkGrey,
    onBackground = DarkGrey,
    onSurface = DarkGrey
)

@Composable
fun SynthesizerTheme(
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
