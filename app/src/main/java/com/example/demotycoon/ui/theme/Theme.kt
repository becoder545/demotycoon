package com.example.demotycoon.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable

private val LightColors = lightColorScheme(
    primary = PrimaryGreen,
    secondary = SecondaryAmber,
    background = BackgroundLight,
    surface = SurfaceLight,
    onPrimary = SurfaceLight,
    onSecondary = OnSurfaceDark,
    onBackground = OnSurfaceDark,
    onSurface = OnSurfaceDark,
)

private val DarkColors = darkColorScheme(
    primary = PrimaryGreen,
    secondary = SecondaryAmber,
    background = OnSurfaceDark,
    surface = OnSurfaceDark,
    onPrimary = SurfaceLight,
    onSecondary = OnSurfaceDark,
    onBackground = SurfaceLight,
    onSurface = SurfaceLight,
)

@Composable
fun DemoTycoonTheme(
    darkTheme: Boolean,
    content: @Composable () -> Unit,
) {
    val colors = if (darkTheme) DarkColors else LightColors

    MaterialTheme(
        colorScheme = colors,
        typography = Typography,
        content = content,
    )
}
