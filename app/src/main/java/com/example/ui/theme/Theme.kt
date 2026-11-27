package com.example.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.unit.dp
import com.example.domain.model.ThemeMode

private val DarkColorScheme = darkColorScheme(
    primary = CelestialGold,
    onPrimary = DeepGoldText,
    primaryContainer = BurnishedBronzeContainer,
    onPrimaryContainer = PaleGoldOnContainer,
    secondary = StarlightPeriwinkle,
    onSecondary = DeepNavyText,
    secondaryContainer = DeepIndigoContainer,
    onSecondaryContainer = StarlightOnContainer,
    tertiary = RoseWax,
    onTertiary = DeepBurgundyText,
    tertiaryContainer = DeepCrimsonContainer,
    onTertiaryContainer = PaleRoseOnContainer,
    background = MidnightNight,
    onBackground = ParchmentInkLight,
    surface = ObservatoryNavy,
    onSurface = ParchmentInkLight,
    surfaceVariant = AstrolabeSlate,
    onSurfaceVariant = MutedStarDust,
    outline = CelestialOutlineDark,
    outlineVariant = CelestialOutlineVariantDark
)

private val LightColorScheme = lightColorScheme(
    primary = BurnishedOchre,
    onPrimary = PureWhite,
    primaryContainer = SoftAmberContainer,
    onPrimaryContainer = EspressoGoldText,
    secondary = CelestialIndigo,
    onSecondary = PureWhite,
    secondaryContainer = PaleSkyContainer,
    onSecondaryContainer = DeepNavyText,
    tertiary = CrimsonWaxSeal,
    onTertiary = PureWhite,
    tertiaryContainer = SoftBlushContainer,
    onTertiaryContainer = DeepBurgundyText,
    background = WarmVellum,
    onBackground = SepiaInk,
    surface = CreamManuscript,
    onSurface = SepiaInk,
    surfaceVariant = AgedParchmentVariant,
    onSurfaceVariant = MutedSepia,
    outline = VellumOutline,
    outlineVariant = VellumOutlineVariant
)

val CheiroShapes = Shapes(
    extraSmall = RoundedCornerShape(8.dp),
    small = RoundedCornerShape(12.dp),
    medium = RoundedCornerShape(18.dp),
    large = RoundedCornerShape(24.dp),
    extraLarge = RoundedCornerShape(32.dp)
)

@Composable
fun CheiroTheme(
    themeMode: ThemeMode = ThemeMode.DARK,
    content: @Composable () -> Unit
) {
    val isDark = when (themeMode) {
        ThemeMode.SYSTEM -> isSystemInDarkTheme()
        ThemeMode.DARK -> true
        ThemeMode.LIGHT -> false
    }

    val colorScheme = if (isDark) DarkColorScheme else LightColorScheme

    MaterialTheme(
        colorScheme = colorScheme,
        typography = CheiroTypography,
        shapes = CheiroShapes,
        content = content
    )
}
