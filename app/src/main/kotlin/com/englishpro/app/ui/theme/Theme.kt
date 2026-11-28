package com.englishpro.app.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

val PurpleMain = Color(0xFF7C3AED) // Violeta principal
val DarkBlue = Color(0xFF1E3A5F) // Azul oscuro
val LightBlue = Color(0xFF0EA5E9) // Celeste

private val LightColorScheme = lightColorScheme(
    primary = PurpleMain,
    secondary = DarkBlue,
    tertiary = LightBlue,
    background = Color.White,
    surface = Color.White,
    onPrimary = Color.White,
    onSecondary = Color.White,
    onTertiary = Color.White,
    onBackground = DarkBlue,
    onSurface = DarkBlue
)

@Composable
fun EnglishProTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = LightColorScheme,
        content = content
    )
}
