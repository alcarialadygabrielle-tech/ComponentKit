package com.example.componentkit.ui.theme

import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.ui.graphics.Color

// LIGHT THEME COLORS
val primaryLight = Color(0xFFC2185B)
val onPrimaryLight = Color(0xFFFFFFFF)
val primaryContainerLight = Color(0xFFFFD9E4)
val onPrimaryContainerLight = Color(0xFF3E0018)

val secondaryLight = Color(0xFF765763)
val onSecondaryLight = Color(0xFFFFFFFF)
val secondaryContainerLight = Color(0xFFFFD9E4)
val onSecondaryContainerLight = Color(0xFF2C151F)

val tertiaryLight = Color(0xFF805343)
val onTertiaryLight = Color(0xFFFFFFFF)
val tertiaryContainerLight = Color(0xFFFFDBCC)
val onTertiaryContainerLight = Color(0xFF321306)

val errorLight = Color(0xFFBA1A1A)
val onErrorLight = Color(0xFFFFFFFF)
val errorContainerLight = Color(0xFFFFDAD6)
val onErrorContainerLight = Color(0xFF410002)

val backgroundLight = Color(0xFFFFF8F8)
val onBackgroundLight = Color(0xFF211A1C)

val surfaceLight = Color(0xFFFFF8F8)
val onSurfaceLight = Color(0xFF211A1C)

val surfaceVariantLight = Color(0xFFF2DDE2)
val onSurfaceVariantLight = Color(0xFF514348)

val outlineLight = Color(0xFF847379)
val outlineVariantLight = Color(0xFFD5C2C7)

val inverseSurfaceLight = Color(0xFF362F31)
val inverseOnSurfaceLight = Color(0xFFFAEEF0)
val inversePrimaryLight = Color(0xFFFFB1C8)


// DARK THEME COLORS
val primaryDark = Color(0xFFFFB1C8)
val onPrimaryDark = Color(0xFF65002B)
val primaryContainerDark = Color(0xFF8F0041)
val onPrimaryContainerDark = Color(0xFFFFD9E4)

val secondaryDark = Color(0xFFE6BDC9)
val onSecondaryDark = Color(0xFF432A35)
val secondaryContainerDark = Color(0xFF5C404B)
val onSecondaryContainerDark = Color(0xFFFFD9E4)

val tertiaryDark = Color(0xFFF2B9A0)
val onTertiaryDark = Color(0xFF4B281A)
val tertiaryContainerDark = Color(0xFF653D2D)
val onTertiaryContainerDark = Color(0xFFFFDBCC)

val errorDark = Color(0xFFFFB4AB)
val onErrorDark = Color(0xFF690005)
val errorContainerDark = Color(0xFF93000A)
val onErrorContainerDark = Color(0xFFFFDAD6)

val backgroundDark = Color(0xFF191114)
val onBackgroundDark = Color(0xFFEFDFE3)

val surfaceDark = Color(0xFF191114)
val onSurfaceDark = Color(0xFFEFDFE3)

val surfaceVariantDark = Color(0xFF514348)
val onSurfaceVariantDark = Color(0xFFD5C2C7)

val outlineDark = Color(0xFF9E8C92)
val outlineVariantDark = Color(0xFF514348)

val inverseSurfaceDark = Color(0xFFEFDFE3)
val inverseOnSurfaceDark = Color(0xFF362F31)
val inversePrimaryDark = Color(0xFFC2185B)


// LIGHT COLOR SCHEME
val lightScheme = lightColorScheme(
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
    inverseSurface = inverseSurfaceLight,
    inverseOnSurface = inverseOnSurfaceLight,
    inversePrimary = inversePrimaryLight
)


// DARK COLOR SCHEME
val darkScheme = darkColorScheme(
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
    inverseSurface = inverseSurfaceDark,
    inverseOnSurface = inverseOnSurfaceDark,
    inversePrimary = inversePrimaryDark
)
