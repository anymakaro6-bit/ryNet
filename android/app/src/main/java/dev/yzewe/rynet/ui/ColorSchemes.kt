package dev.yzewe.rynet.ui

import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.ui.graphics.Color

// NekoClash: глубокая navy-палитра с cyan-акцентами.
internal val Light = lightColorScheme(
    primary = Color(0xFF16C7D9),
    onPrimary = Color(0xFFFFFFFF),
    primaryContainer = Color(0xFF123A4A),
    onPrimaryContainer = Color(0xFF001A24),
    inversePrimary = Color(0xFF79E8F0),
    secondary = Color(0xFF597783),
    onSecondary = Color(0xFFFFFFFF),
    secondaryContainer = Color(0xFF183B4B),
    onSecondaryContainer = Color(0xFFE6F7FA),
    tertiary = Color(0xFF39D6C8),
    onTertiary = Color(0xFFFFFFFF),
    tertiaryContainer = Color(0xFF9AF4F4),
    onTertiaryContainer = Color(0xFF00242B),
    background = Color(0xFFF3FAFB),
    onBackground = Color(0xFF0B1E27),
    surface = Color(0xFFF3FAFB),
    onSurface = Color(0xFF0B1E27),
    surfaceVariant = Color(0xFFDCE9EC),
    onSurfaceVariant = Color(0xFF29444F),
    surfaceTint = Color(0xFF16C7D9),
    inverseSurface = Color(0xFF203943),
    inverseOnSurface = Color(0xFFEAF7F8),
    error = Color(0xFFBA1A1A),
    onError = Color(0xFFFFFFFF),
    errorContainer = Color(0xFFFFDAD6),
    onErrorContainer = Color(0xFF93000A),
    outline = Color(0xFF78757F),
    outlineVariant = Color(0xFF9AB7BE),
    scrim = Color(0xFF000000),
    surfaceBright = Color(0xFFF3FAFB),
    surfaceContainer = Color(0xFFF1ECF4),
    surfaceContainerHigh = Color(0xFFECE6EF),
    surfaceContainerHighest = Color(0xFFE6E1E9),
    surfaceContainerLow = Color(0xFFF7F2FA),
    surfaceContainerLowest = Color(0xFFFFFFFF),
    surfaceDim = Color(0xFFDDD8E0),
    primaryFixed = Color(0xFF123A4A),
    primaryFixedDim = Color(0xFF79E8F0),
    onPrimaryFixed = Color(0xFF001A24),
    onPrimaryFixedVariant = Color(0xFF087F91),
    secondaryFixed = Color(0xFF183B4B),
    secondaryFixedDim = Color(0xFFB5D2D8),
    onSecondaryFixed = Color(0xFFE6F7FA),
    onSecondaryFixedVariant = Color(0xFF31515C),
    tertiaryFixed = Color(0xFF9AF4F4),
    tertiaryFixedDim = Color(0xFF52D8D5),
    onTertiaryFixed = Color(0xFF00242B),
    onTertiaryFixedVariant = Color(0xFF075C68)
)

internal val Dark = darkColorScheme(
    primary = Color(0xFF79E8F0),
    onPrimary = Color(0xFF2E1394),
    primaryContainer = Color(0xFF087F91),
    onPrimaryContainer = Color(0xFF123A4A),
    inversePrimary = Color(0xFF16C7D9),
    secondary = Color(0xFFB5D2D8),
    onSecondary = Color(0xFF17313A),
    secondaryContainer = Color(0xFF31515C),
    onSecondaryContainer = Color(0xFF183B4B),
    tertiary = Color(0xFF52D8D5),
    onTertiary = Color(0xFF003B42),
    tertiaryContainer = Color(0xFF075C68),
    onTertiaryContainer = Color(0xFF9AF4F4),
    background = Color(0xFF081820),
    onBackground = Color(0xFFE2F2F4),
    surface = Color(0xFF081820),
    onSurface = Color(0xFFE2F2F4),
    surfaceVariant = Color(0xFF29444F),
    onSurfaceVariant = Color(0xFF9AB7BE),
    surfaceTint = Color(0xFF79E8F0),
    inverseSurface = Color(0xFFE2F2F4),
    inverseOnSurface = Color(0xFF203943),
    error = Color(0xFFFFB4AB),
    onError = Color(0xFF690005),
    errorContainer = Color(0xFF93000A),
    onErrorContainer = Color(0xFFFFDAD6),
    outline = Color(0xFF72949E),
    outlineVariant = Color(0xFF29444F),
    scrim = Color(0xFF000000),
    surfaceBright = Color(0xFF1A3540),
    surfaceContainer = Color(0xFF0D222B),
    surfaceContainerHigh = Color(0xFF12303B),
    surfaceContainerHighest = Color(0xFF193B47),
    surfaceContainerLow = Color(0xFF0B1E27),
    surfaceContainerLowest = Color(0xFF06131A),
    surfaceDim = Color(0xFF081820),
    primaryFixed = Color(0xFF123A4A),
    primaryFixedDim = Color(0xFF79E8F0),
    onPrimaryFixed = Color(0xFF001A24),
    onPrimaryFixedVariant = Color(0xFF087F91),
    secondaryFixed = Color(0xFF183B4B),
    secondaryFixedDim = Color(0xFFB5D2D8),
    onSecondaryFixed = Color(0xFFE6F7FA),
    onSecondaryFixedVariant = Color(0xFF31515C),
    tertiaryFixed = Color(0xFF9AF4F4),
    tertiaryFixedDim = Color(0xFF52D8D5),
    onTertiaryFixed = Color(0xFF00242B),
    onTertiaryFixedVariant = Color(0xFF075C68)
)

// Варианты повышенной контрастности пока совпадают с обычными.
internal val LightMediumContrast = Light

internal val DarkMediumContrast = Dark

internal val LightHighContrast = Light

internal val DarkHighContrast = Dark

internal val LightStatus = StatusColors(warning = Color(0xFF725C00), onWarning = Color(0xFFFFFFFF), warningContainer = Color(0xFFFFE082), onWarningContainer = Color(0xFF231B00))

internal val DarkStatus = StatusColors(warning = Color(0xFFECC229), onWarning = Color(0xFF3C2F00), warningContainer = Color(0xFF564500), onWarningContainer = Color(0xFFFFE082))
