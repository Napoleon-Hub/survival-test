package com.wildlifesurvivaltest.ui.themes

import androidx.compose.runtime.Composable
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle

// UI Цвета
val LabGreen = Color(0xFF0D0D0D)
val LabSurface = Color(0xFF161B16)
val LabError = Color(0xFFCF0000)

// Текстовые цвета
val LabTextPrimary = Color(0xFFC5E1A5)
val LabTextSecondary = Color(0xFF689F38)


data class MainTestColors(
    val primaryBackground: Color = LabGreen,
    val primaryText: Color = LabTextPrimary,
    val primaryElement: Color = LabSurface,
    val secondaryText: Color = LabTextSecondary,
    val error: Color = LabError
)

data class MainTestTypography(
    val heading: TextStyle,
    val description: TextStyle,
    val subText: TextStyle,
    val buttonText: TextStyle,
    val noteText: TextStyle,
    val dialogTitle: TextStyle,
    val dialogDescription: TextStyle
)

object MainTestTheme {
    val colors: MainTestColors
        @Composable
        get() = LocalGayTestColors.current

    val typography: MainTestTypography
        @Composable
        get() = LocalGayTestTypography.current

}

val LocalGayTestColors = staticCompositionLocalOf<MainTestColors> {
    error("No colors provided")
}

val LocalGayTestTypography = staticCompositionLocalOf<MainTestTypography> {
    error("No font provided")
}