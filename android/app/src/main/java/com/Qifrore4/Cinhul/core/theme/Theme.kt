package com.Qifrore4.Cinhul.core.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable

private val HarvestScheme = darkColorScheme(
    primary = Primary,
    onPrimary = OnAccentDark,
    primaryContainer = Primary,
    onPrimaryContainer = TextPrimary,
    secondary = Accent,
    onSecondary = OnAccentDark,
    tertiary = PrimaryLight,
    onTertiary = OnAccentDark,
    background = BgDeep,
    onBackground = TextPrimary,
    surface = SurfaceRaised,
    onSurface = TextPrimary,
    surfaceVariant = SurfaceAlt,
    onSurfaceVariant = TextSecondary,
    outline = TextMuted,
    outlineVariant = SurfaceAlt,
    error = Danger,
    onError = TextPrimary
)

@Composable
fun AppTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = HarvestScheme,
        typography = AppTypography,
        content = content
    )
}
