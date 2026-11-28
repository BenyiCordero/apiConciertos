package com.utl.conciertos.ui.theme

import android.app.Activity
import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.LocalContext

private val DarkColorScheme = darkColorScheme(
    primary = ConcertLavender,
    onPrimary = ConcertNight,
    secondary = ConcertBlue,
    tertiary = ConcertPink,
    background = ConcertNight,
    surface = ConcertSurface,
    onBackground = ConcertLavender,
    onSurface = ConcertLavender
)

private val LightColorScheme = lightColorScheme(
    primary = ConcertPurple,
    onPrimary = androidx.compose.ui.graphics.Color.White,
    secondary = ConcertIndigo,
    tertiary = ConcertPink,
    background = androidx.compose.ui.graphics.Color(0xFFF8F7FF),
    surface = androidx.compose.ui.graphics.Color.White
)

@Composable
fun ConciertosTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    dynamicColor: Boolean = false,
    content: @Composable () -> Unit
) {
    val colorScheme = when {
        darkTheme -> DarkColorScheme
        else -> LightColorScheme
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = content
    )
}
