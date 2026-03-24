package com.smartclinic.presentation.theme

import androidx.compose.material.MaterialTheme
import androidx.compose.material.lightColors
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val ClinicColors = lightColors(
    primary = MedicBlue,
    primaryVariant = MedicBlue,
    secondary = ClinicalTeal,
    background = SterileGray,
    surface = SurfaceWhite,
    onPrimary = Color.White,
    onSecondary = Color.White,
    onBackground = TextDark,
    onSurface = TextDark,
    error = ErrorRed
)

@Composable
fun ClinicTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colors = ClinicColors,
        typography = ClinicTypography,
        content = content
    )
}
