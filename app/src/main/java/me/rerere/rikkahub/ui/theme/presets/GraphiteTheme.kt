package me.rerere.rikkahub.ui.theme.presets

import androidx.compose.material3.Text
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import me.rerere.rikkahub.R
import me.rerere.rikkahub.ui.theme.PresetTheme

/**
 * 石墨森林主题: 以石墨灰打底、森林绿作强调色的偏深色配色，取代默认的樱花粉。
 */
val GraphiteThemePreset by lazy {
    PresetTheme(
        id = "graphite",
        name = {
            Text(stringResource(id = R.string.theme_name_graphite))
        },
        standardLight = lightScheme,
        standardDark = darkScheme,
    )
}

//region Graphite Forest Theme Colors
private val primaryLight = Color(0xFF2F6B4F)
private val onPrimaryLight = Color(0xFFFFFFFF)
private val primaryContainerLight = Color(0xFFB5E5C9)
private val onPrimaryContainerLight = Color(0xFF082015)
private val secondaryLight = Color(0xFF54655B)
private val onSecondaryLight = Color(0xFFFFFFFF)
private val secondaryContainerLight = Color(0xFFD4E8DB)
private val onSecondaryContainerLight = Color(0xFF111F17)
private val tertiaryLight = Color(0xFF5E6B55)
private val onTertiaryLight = Color(0xFFFFFFFF)
private val tertiaryContainerLight = Color(0xFFDCE5D3)
private val onTertiaryContainerLight = Color(0xFF171F11)
private val errorLight = Color(0xFFBA1A1A)
private val onErrorLight = Color(0xFFFFFFFF)
private val errorContainerLight = Color(0xFFFFDAD6)
private val onErrorContainerLight = Color(0xFF93000A)
private val backgroundLight = Color(0xFFF6F8F5)
private val onBackgroundLight = Color(0xFF191C1A)
private val surfaceLight = Color(0xFFF6F8F5)
private val onSurfaceLight = Color(0xFF191C1A)
private val surfaceVariantLight = Color(0xFFDCE5DD)
private val onSurfaceVariantLight = Color(0xFF414942)
private val outlineLight = Color(0xFF717971)
private val outlineVariantLight = Color(0xFFC1C9C1)
private val scrimLight = Color(0xFF000000)
private val inverseSurfaceLight = Color(0xFF2E312F)
private val inverseOnSurfaceLight = Color(0xFFEFF1EE)
private val inversePrimaryLight = Color(0xFF94D5B4)
private val surfaceDimLight = Color(0xFFD6DBD6)
private val surfaceBrightLight = Color(0xFFF6F8F5)
private val surfaceContainerLowestLight = Color(0xFFFFFFFF)
private val surfaceContainerLowLight = Color(0xFFF0F3EF)
private val surfaceContainerLight = Color(0xFFEAEEE9)
private val surfaceContainerHighLight = Color(0xFFE5E9E4)
private val surfaceContainerHighestLight = Color(0xFFDFE3DE)

private val primaryDark = Color(0xFF94D5B4)
private val onPrimaryDark = Color(0xFF003821)
private val primaryContainerDark = Color(0xFF1B5E3A)
private val onPrimaryContainerDark = Color(0xFFB5E5C9)
private val secondaryDark = Color(0xFFB8CCBF)
private val onSecondaryDark = Color(0xFF23342A)
private val secondaryContainerDark = Color(0xFF3A4B40)
private val onSecondaryContainerDark = Color(0xFFD4E8DB)
private val tertiaryDark = Color(0xFFC1CBAE)
private val onTertiaryDark = Color(0xFF2C3423)
private val tertiaryContainerDark = Color(0xFF434C38)
private val onTertiaryContainerDark = Color(0xFFDCE5D3)
private val errorDark = Color(0xFFFFB4AB)
private val onErrorDark = Color(0xFF690005)
private val errorContainerDark = Color(0xFF93000A)
private val onErrorContainerDark = Color(0xFFFFDAD6)
private val backgroundDark = Color(0xFF0F1412)
private val onBackgroundDark = Color(0xFFDFE3DE)
private val surfaceDark = Color(0xFF0F1412)
private val onSurfaceDark = Color(0xFFDFE3DE)
private val surfaceVariantDark = Color(0xFF414942)
private val onSurfaceVariantDark = Color(0xFFC1C9C1)
private val outlineDark = Color(0xFF8B938B)
private val outlineVariantDark = Color(0xFF414942)
private val scrimDark = Color(0xFF000000)
private val inverseSurfaceDark = Color(0xFFDFE3DE)
private val inverseOnSurfaceDark = Color(0xFF2E312F)
private val inversePrimaryDark = Color(0xFF2F6B4F)
private val surfaceDimDark = Color(0xFF0F1412)
private val surfaceBrightDark = Color(0xFF353A36)
private val surfaceContainerLowestDark = Color(0xFF0A0F0C)
private val surfaceContainerLowDark = Color(0xFF171C19)
private val surfaceContainerDark = Color(0xFF1B201D)
private val surfaceContainerHighDark = Color(0xFF252B27)
private val surfaceContainerHighestDark = Color(0xFF303632)

private val lightScheme = lightColorScheme(
    primary = primaryLight,
    onPrimary = onPrimaryLight,
    primaryContainer = primaryContainerLight,
    onPrimaryContainer = onPrimaryContainerLight,
    secondary = secondaryLight,
    onSecondary = onSecondaryLight,
    secondaryContainer = secondaryContainerLight,
    onSecondaryContainer = onSecondaryContainerLight,
    tertiary = tertiaryLight,
    onTertiary = onTertiaryLight,
    tertiaryContainer = tertiaryContainerLight,
    onTertiaryContainer = onTertiaryContainerLight,
    error = errorLight,
    onError = onErrorLight,
    errorContainer = errorContainerLight,
    onErrorContainer = onErrorContainerLight,
    background = backgroundLight,
    onBackground = onBackgroundLight,
    surface = surfaceLight,
    onSurface = onSurfaceLight,
    surfaceVariant = surfaceVariantLight,
    onSurfaceVariant = onSurfaceVariantLight,
    outline = outlineLight,
    outlineVariant = outlineVariantLight,
    scrim = scrimLight,
    inverseSurface = inverseSurfaceLight,
    inverseOnSurface = inverseOnSurfaceLight,
    inversePrimary = inversePrimaryLight,
    surfaceDim = surfaceDimLight,
    surfaceBright = surfaceBrightLight,
    surfaceContainerLowest = surfaceContainerLowestLight,
    surfaceContainerLow = surfaceContainerLowLight,
    surfaceContainer = surfaceContainerLight,
    surfaceContainerHigh = surfaceContainerHighLight,
    surfaceContainerHighest = surfaceContainerHighestLight,
)

private val darkScheme = darkColorScheme(
    primary = primaryDark,
    onPrimary = onPrimaryDark,
    primaryContainer = primaryContainerDark,
    onPrimaryContainer = onPrimaryContainerDark,
    secondary = secondaryDark,
    onSecondary = onSecondaryDark,
    secondaryContainer = secondaryContainerDark,
    onSecondaryContainer = onSecondaryContainerDark,
    tertiary = tertiaryDark,
    onTertiary = onTertiaryDark,
    tertiaryContainer = tertiaryContainerDark,
    onTertiaryContainer = onTertiaryContainerDark,
    error = errorDark,
    onError = onErrorDark,
    errorContainer = errorContainerDark,
    onErrorContainer = onErrorContainerDark,
    background = backgroundDark,
    onBackground = onBackgroundDark,
    surface = surfaceDark,
    onSurface = onSurfaceDark,
    surfaceVariant = surfaceVariantDark,
    onSurfaceVariant = onSurfaceVariantDark,
    outline = outlineDark,
    outlineVariant = outlineVariantDark,
    scrim = scrimDark,
    inverseSurface = inverseSurfaceDark,
    inverseOnSurface = inverseOnSurfaceDark,
    inversePrimary = inversePrimaryDark,
    surfaceDim = surfaceDimDark,
    surfaceBright = surfaceBrightDark,
    surfaceContainerLowest = surfaceContainerLowestDark,
    surfaceContainerLow = surfaceContainerLowDark,
    surfaceContainer = surfaceContainerDark,
    surfaceContainerHigh = surfaceContainerHighDark,
    surfaceContainerHighest = surfaceContainerHighestDark,
)
//endregion
