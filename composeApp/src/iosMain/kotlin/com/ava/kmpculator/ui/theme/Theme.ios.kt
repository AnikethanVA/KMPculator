package com.ava.kmpculator.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.ColorScheme
import androidx.compose.runtime.Composable

@Composable
actual fun getAppColorScheme(): ColorScheme {
    val darkTheme = isSystemInDarkTheme()
    return when {
        darkTheme -> DarkColorScheme
        else -> LightColorScheme
    }
}