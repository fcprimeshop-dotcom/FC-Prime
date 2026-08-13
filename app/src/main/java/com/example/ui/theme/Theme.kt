package com.example.ui.theme

import android.app.Activity
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.SideEffect
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.platform.LocalView
import androidx.core.view.WindowCompat
import com.example.data.model.ThemeMode

private val NocturnalColorScheme = darkColorScheme(
    primary = SacredGold,
    onPrimary = OnSacredGoldContainer,
    primaryContainer = SacredGoldContainer,
    onPrimaryContainer = SoftIvoryOnSurface,
    secondary = MysticPurple,
    onSecondary = DeepCharcoalBg,
    secondaryContainer = MysticPurpleContainer,
    onSecondaryContainer = OnMysticPurpleContainer,
    background = DeepCharcoalBg,
    onBackground = SoftIvoryOnSurface,
    surface = SurfaceDark,
    onSurface = SoftIvoryOnSurface,
    surfaceVariant = SurfaceContainerHigh,
    onSurfaceVariant = MutedIvoryVariant,
    outline = OutlineMuted,
    outlineVariant = OutlineVariantMuted
)

private val LightColorScheme = lightColorScheme(
    primary = SacredGoldContainer,
    onPrimary = Color.White,
    primaryContainer = Color(0xFFFFF3CD),
    onPrimaryContainer = Color(0xFF4A3B00),
    secondary = MysticPurpleContainer,
    onSecondary = Color.White,
    secondaryContainer = Color(0xFFEEDCFF),
    onSecondaryContainer = Color(0xFF28044F),
    background = LightSurface,
    onBackground = LightOnSurface,
    surface = LightCard,
    onSurface = LightOnSurface,
    surfaceVariant = Color(0xFFEDE7DE),
    onSurfaceVariant = Color(0xFF5E564B),
    outline = Color(0xFF9E9588),
    outlineVariant = Color(0xFFD8D0C5)
)

private val SepiaColorScheme = lightColorScheme(
    primary = Color(0xFFB8860B),
    onPrimary = Color.White,
    primaryContainer = Color(0xFFF3E5AB),
    onPrimaryContainer = Color(0xFF3E2D00),
    secondary = Color(0xFF8B5A2B),
    onSecondary = Color.White,
    secondaryContainer = Color(0xFFE8D3B8),
    onSecondaryContainer = Color(0xFF331E05),
    background = SepiaBg,
    onBackground = SepiaOnSurface,
    surface = SepiaSurface,
    onSurface = SepiaOnSurface,
    surfaceVariant = Color(0xFFEAD8B1),
    onSurfaceVariant = Color(0xFF5C4A38),
    outline = Color(0xFFA3907C),
    outlineVariant = Color(0xFFC8B6A2)
)

@Composable
fun BibliaCatolicaTheme(
    themeMode: ThemeMode = ThemeMode.DARK_NOCTURNAL,
    content: @Composable () -> Unit
) {
    val colorScheme = when (themeMode) {
        ThemeMode.DARK_NOCTURNAL -> NocturnalColorScheme
        ThemeMode.LIGHT -> LightColorScheme
        ThemeMode.SEPIA -> SepiaColorScheme
    }

    val view = LocalView.current
    if (!view.isInEditMode) {
        SideEffect {
            val window = (view.context as Activity).window
            window.statusBarColor = colorScheme.background.toArgb()
            WindowCompat.getInsetsController(window, view).isAppearanceLightStatusBars =
                (themeMode == ThemeMode.LIGHT)
        }
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = content
    )
}
