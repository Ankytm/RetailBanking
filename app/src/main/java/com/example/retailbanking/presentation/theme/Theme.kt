package com.example.retailbanking.presentation.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val Navy = Color(0xFF102A43)
private val Teal = Color(0xFF00A6A6)
private val LightColors = lightColorScheme(
    primary = Navy, secondary = Teal, background = Color(0xFFF5F7FA),
    surface = Color.White, onPrimary = Color.White, onSurface = Color(0xFF172B4D)
)
private val DarkColors = darkColorScheme(
    primary = Color(0xFF8DB9E5), secondary = Color(0xFF65D6D2),
    background = Color(0xFF101820), surface = Color(0xFF1B2835)
)

@Composable
fun RetailBankingTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = if (isSystemInDarkTheme()) DarkColors else LightColors,
        content = content
    )
}
