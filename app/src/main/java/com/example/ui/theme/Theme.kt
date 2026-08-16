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
    primary = RoyalVioletPrimaryDark,
    onPrimary = Color(0xFF1E0A45),
    primaryContainer = RoyalVioletContainerDark,
    onPrimaryContainer = RoyalVioletContainerLight,
    secondary = CelestialLightBlue,
    onSecondary = Color(0xFF003554),
    secondaryContainer = CelestialBlueContainerDark,
    onSecondaryContainer = CelestialLightBlueSoft,
    tertiary = CelestialLightBlueSoft,
    onTertiary = Color(0xFF003554),
    background = NocturnalPurpleBg,
    onBackground = TextWhiteHigh,
    surface = NocturnalPurpleSurface,
    onSurface = TextWhiteHigh,
    surfaceVariant = NocturnalPurpleCard,
    onSurfaceVariant = TextLilacMuted,
    outline = NocturnalPurpleBorder,
    outlineVariant = NocturnalPurpleBorder.copy(alpha = 0.6f)
)

private val LightColorScheme = lightColorScheme(
    primary = RoyalVioletPrimary,
    onPrimary = Color.White,
    primaryContainer = RoyalVioletContainerLight,
    onPrimaryContainer = Color(0xFF3B0764),
    secondary = CelestialLightBlue,
    onSecondary = Color.White,
    secondaryContainer = CelestialBlueContainerLight,
    onSecondaryContainer = Color(0xFF075985),
    tertiary = Color(0xFF6366F1),
    onTertiary = Color.White,
    background = InvitingLightBg,
    onBackground = TextDarkHigh,
    surface = InvitingLightSurface,
    onSurface = TextDarkHigh,
    surfaceVariant = Color(0xFFF1F5F9),
    onSurfaceVariant = TextDarkMuted,
    outline = InvitingLightBorder,
    outlineVariant = Color(0xFFCBD5E1)
)

private val SepiaColorScheme = lightColorScheme(
    primary = RoyalVioletPrimary,
    onPrimary = Color.White,
    primaryContainer = Color(0xFFF3E8FF),
    onPrimaryContainer = Color(0xFF3B0764),
    secondary = CelestialLightBlue,
    onSecondary = Color.White,
    secondaryContainer = Color(0xFFE0F2FE),
    onSecondaryContainer = Color(0xFF0369A1),
    background = SepiaBg,
    onBackground = SepiaOnSurface,
    surface = SepiaSurface,
    onSurface = SepiaOnSurface,
    surfaceVariant = Color(0xFFE9D5FF),
    onSurfaceVariant = Color(0xFF581C87),
    outline = Color(0xFFD8B4FE),
    outlineVariant = Color(0xFFE9D5FF)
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
