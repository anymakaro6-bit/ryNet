package dev.yzewe.rynet.ui

import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.ui.graphics.Color

// Малиново-красная тема.
internal val Light = lightColorScheme(
    primary = Color(0xFFB0173F),
    onPrimary = Color(0xFFFFFFFF),
    primaryContainer = Color(0xFFFFD9DE),
    onPrimaryContainer = Color(0xFF400010),
    inversePrimary = Color(0xFFFFB2BE),
    secondary = Color(0xFF75565B),
    onSecondary = Color(0xFFFFFFFF),
    secondaryContainer = Color(0xFFFFD9DE),
    onSecondaryContainer = Color(0xFF2C1519),
    tertiary = Color(0xFF7A5831),
    onTertiary = Color(0xFFFFFFFF),
    tertiaryContainer = Color(0xFFFFDDB8),
    onTertiaryContainer = Color(0xFF2B1700),
    background = Color(0xFFFFF8F7),
    onBackground = Color(0xFF22191A),
    surface = Color(0xFFFFF8F7),
    onSurface = Color(0xFF22191A),
    surfaceVariant = Color(0xFFF4DDDF),
    onSurfaceVariant = Color(0xFF524345),
    surfaceTint = Color(0xFFB0173F),
    inverseSurface = Color(0xFF382E2F),
    inverseOnSurface = Color(0xFFFFEDEE),
    error = Color(0xFFBA1A1A),
    onError = Color(0xFFFFFFFF),
    errorContainer = Color(0xFFFFDAD6),
    onErrorContainer = Color(0xFF93000A),
    outline = Color(0xFF857375),
    outlineVariant = Color(0xFFD7C1C3),
    scrim = Color(0xFF000000),
    surfaceBright = Color(0xFFFFF8F7),
    surfaceContainer = Color(0xFFFCEAEA),
    surfaceContainerHigh = Color(0xFFF6E4E4),
    surfaceContainerHighest = Color(0xFFF1DEDF),
    surfaceContainerLow = Color(0xFFFFF0F0),
    surfaceContainerLowest = Color(0xFFFFFFFF),
    surfaceDim = Color(0xFFE8D6D7),
    primaryFixed = Color(0xFFFFD9DE),
    primaryFixedDim = Color(0xFFFFB2BE),
    onPrimaryFixed = Color(0xFF400010),
    onPrimaryFixedVariant = Color(0xFF8E0030),
    secondaryFixed = Color(0xFFFFD9DE),
    secondaryFixedDim = Color(0xFFE5BDC2),
    onSecondaryFixed = Color(0xFF2C1519),
    onSecondaryFixedVariant = Color(0xFF5C3F44),
    tertiaryFixed = Color(0xFFFFDDB8),
    tertiaryFixedDim = Color(0xFFE9BF8F),
    onTertiaryFixed = Color(0xFF2B1700),
    onTertiaryFixedVariant = Color(0xFF5F4120)
)

internal val Dark = darkColorScheme(
    primary = Color(0xFFFFB2BE),
    onPrimary = Color(0xFF670020),
    primaryContainer = Color(0xFF8E0030),
    onPrimaryContainer = Color(0xFFFFD9DE),
    inversePrimary = Color(0xFFB0173F),
    secondary = Color(0xFFE5BDC2),
    onSecondary = Color(0xFF43292D),
    secondaryContainer = Color(0xFF5C3F44),
    onSecondaryContainer = Color(0xFFFFD9DE),
    tertiary = Color(0xFFE9BF8F),
    onTertiary = Color(0xFF442B07),
    tertiaryContainer = Color(0xFF5F4120),
    onTertiaryContainer = Color(0xFFFFDDB8),
    background = Color(0xFF1A1112),
    onBackground = Color(0xFFF0DEDF),
    surface = Color(0xFF1A1112),
    onSurface = Color(0xFFF0DEDF),
    surfaceVariant = Color(0xFF524345),
    onSurfaceVariant = Color(0xFFD7C1C3),
    surfaceTint = Color(0xFFFFB2BE),
    inverseSurface = Color(0xFFF0DEDF),
    inverseOnSurface = Color(0xFF382E2F),
    error = Color(0xFFFFB4AB),
    onError = Color(0xFF690005),
    errorContainer = Color(0xFF93000A),
    onErrorContainer = Color(0xFFFFDAD6),
    outline = Color(0xFF9F8C8E),
    outlineVariant = Color(0xFF524345),
    scrim = Color(0xFF000000),
    surfaceBright = Color(0xFF413737),
    surfaceContainer = Color(0xFF271D1E),
    surfaceContainerHigh = Color(0xFF322828),
    surfaceContainerHighest = Color(0xFF3D3233),
    surfaceContainerLow = Color(0xFF22191A),
    surfaceContainerLowest = Color(0xFF140C0D),
    surfaceDim = Color(0xFF1A1112),
    primaryFixed = Color(0xFFFFD9DE),
    primaryFixedDim = Color(0xFFFFB2BE),
    onPrimaryFixed = Color(0xFF400010),
    onPrimaryFixedVariant = Color(0xFF8E0030),
    secondaryFixed = Color(0xFFFFD9DE),
    secondaryFixedDim = Color(0xFFE5BDC2),
    onSecondaryFixed = Color(0xFF2C1519),
    onSecondaryFixedVariant = Color(0xFF5C3F44),
    tertiaryFixed = Color(0xFFFFDDB8),
    tertiaryFixedDim = Color(0xFFE9BF8F),
    onTertiaryFixed = Color(0xFF2B1700),
    onTertiaryFixedVariant = Color(0xFF5F4120)
)

// Варианты повышенной контрастности пока совпадают с обычными.
internal val LightMediumContrast = Light

internal val DarkMediumContrast = Dark

internal val LightHighContrast = Light

internal val DarkHighContrast = Dark

internal val LightStatus = StatusColors(warning = Color(0xFF725C00), onWarning = Color(0xFFFFFFFF), warningContainer = Color(0xFFFFE082), onWarningContainer = Color(0xFF231B00))

internal val DarkStatus = StatusColors(warning = Color(0xFFECC229), onWarning = Color(0xFF3C2F00), warningContainer = Color(0xFF564500), onWarningContainer = Color(0xFFFFE082))
