package com.ceeabraham.dreahma.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Typography
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable

private val LightColors = lightColorScheme(
    primary = CyanPrimary,
    onPrimary = White,
    background = CyanBackground,
    onBackground = NavyText,
    surface = White,
    onSurface = NavyText
)

@Composable
fun DrEahmaTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = LightColors,
        typography = Typography(),
        content = content
    )
}
