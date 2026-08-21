package com.example.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val NexoraDarkColorScheme = darkColorScheme(
    primary = NexoraCyan,
    onPrimary = Color(0xFF001B24),
    primaryContainer = Color(0xFF003644),
    onPrimaryContainer = Color(0xFF9EEFFF),
    secondary = NexoraViolet,
    onSecondary = Color(0xFF2E004E),
    secondaryContainer = Color(0xFF4C1D95),
    onSecondaryContainer = Color(0xFFE9D5FF),
    tertiary = NexoraEmerald,
    onTertiary = Color(0xFF002213),
    tertiaryContainer = Color(0xFF064E3B),
    onTertiaryContainer = Color(0xFFA7F3D0),
    background = NexoraDarkBg,
    onBackground = NexoraTextPrimary,
    surface = NexoraDarkSurface,
    onSurface = NexoraTextPrimary,
    surfaceVariant = NexoraDarkSurfaceVariant,
    onSurfaceVariant = NexoraTextSecondary,
    outline = NexoraDarkCardBorder,
    outlineVariant = Color(0x1F64748B)
)

private val NexoraLightColorScheme = lightColorScheme(
    primary = Color(0xFF007A8C),
    onPrimary = Color.White,
    primaryContainer = Color(0xFFBCEEF8),
    onPrimaryContainer = Color(0xFF002026),
    secondary = Color(0xFF7C3AED),
    onSecondary = Color.White,
    secondaryContainer = Color(0xFFEDE9FE),
    onSecondaryContainer = Color(0xFF2E1065),
    tertiary = Color(0xFF059669),
    onTertiary = Color.White,
    background = NexoraLightBg,
    onBackground = NexoraLightTextPrimary,
    surface = NexoraLightSurface,
    onSurface = NexoraLightTextPrimary,
    surfaceVariant = NexoraLightSurfaceVariant,
    onSurfaceVariant = NexoraLightTextSecondary,
    outline = Color(0xFFCBD5E1),
    outlineVariant = Color(0xFFE2E8F0)
)

@Composable
fun MyApplicationTheme(
    darkTheme: Boolean = true, // Default to dark per prompt
    content: @Composable () -> Unit
) {
    val colorScheme = if (darkTheme) NexoraDarkColorScheme else NexoraLightColorScheme
    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = content
    )
}

