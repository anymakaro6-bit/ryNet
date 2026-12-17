package dev.yzewe.rynet.ui

import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.ui.graphics.Color

// Фиолетово-бирюзовая тема.
internal val Light = lightColorScheme(
    primary = Color(0xFF5B3FD9),
    onPrimary = Color(0xFFFFFFFF),
    primaryContainer = Color(0xFFE6DEFF),
    onPrimaryContainer = Color(0xFF1B0062),
    inversePrimary = Color(0xFFC9BEFF),
    secondary = Color(0xFF5F5B71),
    onSecondary = Color(0xFFFFFFFF),
    secondaryContainer = Color(0xFFE4DFF9),
    onSecondaryContainer = Color(0xFF1B192C),
    tertiary = Color(0xFF00696B),
    onTertiary = Color(0xFFFFFFFF),
    tertiaryContainer = Color(0xFF9CF1F2),
    onTertiaryContainer = Color(0xFF002020),
    background = Color(0xFFFDF8FF),
    onBackground = Color(0xFF1C1B20),
    surface = Color(0xFFFDF8FF),
    onSurface = Color(0xFF1C1B20),
    surfaceVariant = Color(0xFFE5E0EC),
    onSurfaceVariant = Color(0xFF47454F),
    surfaceTint = Color(0xFF5B3FD9),
    inverseSurface = Color(0xFF313036),
    inverseOnSurface = Color(0xFFF4EFF7),
    error = Color(0xFFBA1A1A),
    onError = Color(0xFFFFFFFF),
    errorContainer = Color(0xFFFFDAD6),
    onErrorContainer = Color(0xFF93000A),
    outline = Color(0xFF78757F),
    outlineVariant = Color(0xFFC8C4D0),
    scrim = Color(0xFF000000),
    surfaceBright = Color(0xFFFDF8FF),
    surfaceContainer = Color(0xFFF1ECF4),
    surfaceContainerHigh = Color(0xFFECE6EF),
    surfaceContainerHighest = Color(0xFFE6E1E9),
    surfaceContainerLow = Color(0xFFF7F2FA),
    surfaceContainerLowest = Color(0xFFFFFFFF),
    surfaceDim = Color(0xFFDDD8E0),
    primaryFixed = Color(0xFFE6DEFF),
    primaryFixedDim = Color(0xFFC9BEFF),
    onPrimaryFixed = Color(0xFF1B0062),
    onPrimaryFixedVariant = Color(0xFF4423BF),
    secondaryFixed = Color(0xFFE4DFF9),
    secondaryFixedDim = Color(0xFFC8C3DC),
    onSecondaryFixed = Color(0xFF1B192C),
    onSecondaryFixedVariant = Color(0xFF47445A),
    tertiaryFixed = Color(0xFF9CF1F2),
    tertiaryFixedDim = Color(0xFF80D5D6),
    onTertiaryFixed = Color(0xFF002020),
    onTertiaryFixedVariant = Color(0xFF004F51)
)

internal val Dark = darkColorScheme(
    primary = Color(0xFFC9BEFF),
    onPrimary = Color(0xFF2E1394),
    primaryContainer = Color(0xFF4423BF),
    onPrimaryContainer = Color(0xFFE6DEFF),
    inversePrimary = Color(0xFF5B3FD9),
    secondary = Color(0xFFC8C3DC),
    onSecondary = Color(0xFF302E41),
    secondaryContainer = Color(0xFF47445A),
    onSecondaryContainer = Color(0xFFE4DFF9),
    tertiary = Color(0xFF80D5D6),
    onTertiary = Color(0xFF003737),
    tertiaryContainer = Color(0xFF004F51),
    onTertiaryContainer = Color(0xFF9CF1F2),
    background = Color(0xFF141318),
    onBackground = Color(0xFFE5E1E9),
    surface = Color(0xFF141318),
    onSurface = Color(0xFFE5E1E9),
    surfaceVariant = Color(0xFF47454F),
    onSurfaceVariant = Color(0xFFC8C4D0),
    surfaceTint = Color(0xFFC9BEFF),
    inverseSurface = Color(0xFFE5E1E9),
    inverseOnSurface = Color(0xFF313036),
    error = Color(0xFFFFB4AB),
    onError = Color(0xFF690005),
    errorContainer = Color(0xFF93000A),
    onErrorContainer = Color(0xFFFFDAD6),
    outline = Color(0xFF928F99),
    outlineVariant = Color(0xFF47454F),
    scrim = Color(0xFF000000),
    surfaceBright = Color(0xFF3A383E),
    surfaceContainer = Color(0xFF201F25),
    surfaceContainerHigh = Color(0xFF2B292F),
    surfaceContainerHighest = Color(0xFF36343A),
    surfaceContainerLow = Color(0xFF1C1B20),
    surfaceContainerLowest = Color(0xFF0F0D13),
    surfaceDim = Color(0xFF141318),
    primaryFixed = Color(0xFFE6DEFF),
    primaryFixedDim = Color(0xFFC9BEFF),
    onPrimaryFixed = Color(0xFF1B0062),
    onPrimaryFixedVariant = Color(0xFF4423BF),
    secondaryFixed = Color(0xFFE4DFF9),
    secondaryFixedDim = Color(0xFFC8C3DC),
    onSecondaryFixed = Color(0xFF1B192C),
    onSecondaryFixedVariant = Color(0xFF47445A),
    tertiaryFixed = Color(0xFF9CF1F2),
    tertiaryFixedDim = Color(0xFF80D5D6),
    onTertiaryFixed = Color(0xFF002020),
    onTertiaryFixedVariant = Color(0xFF004F51)
)

// Варианты повышенной контрастности пока совпадают с обычными.
internal val LightMediumContrast = Light

internal val DarkMediumContrast = Dark

internal val LightHighContrast = Light

internal val DarkHighContrast = Dark

internal val LightStatus = StatusColors(warning = Color(0xFF725C00), onWarning = Color(0xFFFFFFFF), warningContainer = Color(0xFFFFE082), onWarningContainer = Color(0xFF231B00))

internal val DarkStatus = StatusColors(warning = Color(0xFFECC229), onWarning = Color(0xFF3C2F00), warningContainer = Color(0xFF564500), onWarningContainer = Color(0xFFFFE082))
