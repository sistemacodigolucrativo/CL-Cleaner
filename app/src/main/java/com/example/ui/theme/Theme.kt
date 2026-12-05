package com.example.ui.theme

import android.app.Activity
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.Immutable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalView
import androidx.compose.ui.unit.dp
import androidx.core.view.WindowCompat

@Immutable
data class KernelXExtendedColors(
    val cyanAccent: Color,
    val electricBlue: Color,
    val cyberGreen: Color,
    val amberAlert: Color,
    val crimsonCrit: Color,
    val cardBorder: Color,
    val cardBackground: Color,
    val cardElevated: Color,
    val glowHighlight: Color,
    val gridLine: Color,
    val isDark: Boolean
)

private val DarkExtendedColors = KernelXExtendedColors(
    cyanAccent = NeonCyan,
    electricBlue = ElectricBlue,
    cyberGreen = CyberGreen,
    amberAlert = AmberAlert,
    crimsonCrit = CrimsonCrit,
    cardBorder = OutlineDark,
    cardBackground = CardSurfaceDark,
    cardElevated = CardSurfaceElevatedDark,
    glowHighlight = NeonCyan.copy(alpha = 0.16f),
    gridLine = OutlineDark.copy(alpha = 0.55f),
    isDark = true
)

private val LightExtendedColors = KernelXExtendedColors(
    cyanAccent = CyanPrimaryLight,
    electricBlue = ElectricBlueDark,
    cyberGreen = Color(0xFF008748),
    amberAlert = Color(0xFFD97706),
    crimsonCrit = Color(0xFFD32F2F),
    cardBorder = CyberLightOutline,
    cardBackground = CyberLightSurface,
    cardElevated = CyberLightSurfaceVariant,
    glowHighlight = CyanPrimaryLight.copy(alpha = 0.12f),
    gridLine = CyberLightOutline.copy(alpha = 0.55f),
    isDark = false
)

val LocalKernelXColors = staticCompositionLocalOf { DarkExtendedColors }

private val KernelDarkColorScheme = darkColorScheme(
    primary = NeonCyan,
    onPrimary = ObsidianBlack,
    primaryContainer = DeepCyanContainer,
    onPrimaryContainer = NeonCyan,
    secondary = ElectricBlue,
    onSecondary = Color.White,
    secondaryContainer = DeepBlueContainer,
    onSecondaryContainer = ElectricBlueLight,
    tertiary = CyberGreen,
    onTertiary = ObsidianBlack,
    background = ObsidianBlack,
    onBackground = TextPrimaryDark,
    surface = DeepSpaceSurface,
    onSurface = TextPrimaryDark,
    surfaceVariant = CardSurfaceDark,
    onSurfaceVariant = TextSecondaryDark,
    outline = OutlineDark,
    outlineVariant = OutlineDark.copy(alpha = 0.6f),
    error = CrimsonCrit,
    onError = Color.White
)

private val KernelLightColorScheme = lightColorScheme(
    primary = CyanPrimaryLight,
    onPrimary = Color.White,
    primaryContainer = Color(0xFFD0F4FF),
    onPrimaryContainer = Color(0xFF003544),
    secondary = ElectricBlueDark,
    onSecondary = Color.White,
    secondaryContainer = Color(0xFFD8E6FF),
    onSecondaryContainer = Color(0xFF082559),
    tertiary = Color(0xFF008748),
    onTertiary = Color.White,
    background = CyberLightBackground,
    onBackground = TextPrimaryLight,
    surface = CyberLightSurface,
    onSurface = TextPrimaryLight,
    surfaceVariant = CyberLightSurfaceVariant,
    onSurfaceVariant = TextSecondaryLight,
    outline = CyberLightOutline,
    outlineVariant = CyberLightOutline.copy(alpha = 0.7f),
    error = Color(0xFFD32F2F),
    onError = Color.White
)

private val KernelXShapes = Shapes(
    small = RoundedCornerShape(10.dp),
    medium = RoundedCornerShape(16.dp),
    large = RoundedCornerShape(22.dp),
    extraLarge = RoundedCornerShape(28.dp)
)

@Composable
fun KernelXTheme(
    darkTheme: Boolean = true,
    content: @Composable () -> Unit
) {
    val colorScheme = if (darkTheme) KernelDarkColorScheme else KernelLightColorScheme
    val extendedColors = if (darkTheme) DarkExtendedColors else LightExtendedColors

    val view = LocalView.current
    if (!view.isInEditMode) {
        LaunchedEffect(view, darkTheme) {
            val window = (view.context as? Activity)?.window
            if (window != null) {
                WindowCompat.getInsetsController(window, view).apply {
                    isAppearanceLightStatusBars = !darkTheme
                    isAppearanceLightNavigationBars = !darkTheme
                }
            }
        }
    }

    CompositionLocalProvider(LocalKernelXColors provides extendedColors) {
        MaterialTheme(
            colorScheme = colorScheme,
            typography = KernelXTypography,
            shapes = KernelXShapes,
            content = content
        )
    }
}
