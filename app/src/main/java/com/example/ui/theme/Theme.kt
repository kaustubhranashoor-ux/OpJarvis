package com.example.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable

private val JarvisDarkColorScheme = darkColorScheme(
    primary = JarvisPrimary,
    onPrimary = JarvisBackground,
    secondary = JarvisSecondary,
    onSecondary = JarvisBackground,
    background = JarvisBackground,
    onBackground = JarvisText,
    surface = JarvisSurface,
    onSurface = JarvisText,
    surfaceVariant = JarvisSurfaceVariant,
    onSurfaceVariant = JarvisMuted,
    error = JarvisError,
    onError = JarvisBackground
)

@Composable
fun MyApplicationTheme(
    darkTheme: Boolean = true, // J.A.R.V.I.S. is always dark futuristic theme
    dynamicColor: Boolean = false,
    content: @Composable () -> Unit,
) {
    MaterialTheme(
        colorScheme = JarvisDarkColorScheme,
        typography = Typography,
        content = content
    )
}
