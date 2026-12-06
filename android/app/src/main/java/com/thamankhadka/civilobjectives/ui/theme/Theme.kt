package com.thamankhadka.civilobjectives.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Typography
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp

val BluePrimary = Color(0xFF1D4ED8)
val BlueSecondary = Color(0xFF0284C7)
val BlueDeep = Color(0xFF1E3A8A)
val BlueSurfaceTint = Color(0xFFEFF6FF)
val SlateBackground = Color(0xFFF8FAFC)
val SlateSurface = Color(0xFFFFFFFF)
val SlateText = Color(0xFF0F172A)
val SlateMuted = Color(0xFF475569)
val SlateOutline = Color(0xFFE2E8F0)
val EmeraldCorrect = Color(0xFF047857)
val EmeraldSurface = Color(0xFFECFDF5)
val RoseWrong = Color(0xFFBE123C)
val RoseSurface = Color(0xFFFFF1F2)
val AmberNotice = Color(0xFFB45309)
val AmberSurface = Color(0xFFFFFBEB)

private val CivilLightColorScheme = lightColorScheme(
    primary = BluePrimary,
    onPrimary = Color.White,
    primaryContainer = BlueSurfaceTint,
    onPrimaryContainer = BlueDeep,
    secondary = BlueSecondary,
    onSecondary = Color.White,
    background = SlateBackground,
    onBackground = SlateText,
    surface = SlateSurface,
    onSurface = SlateText,
    surfaceVariant = Color(0xFFF1F5F9),
    onSurfaceVariant = SlateMuted,
    outline = SlateOutline
)

private val CivilTypography = Typography(
    headlineLarge = TextStyle(
        fontWeight = FontWeight.Bold,
        fontSize = 26.sp,
        lineHeight = 32.sp
    ),
    headlineMedium = TextStyle(
        fontWeight = FontWeight.Bold,
        fontSize = 22.sp,
        lineHeight = 28.sp
    ),
    titleLarge = TextStyle(
        fontWeight = FontWeight.SemiBold,
        fontSize = 18.sp,
        lineHeight = 24.sp
    ),
    titleMedium = TextStyle(
        fontWeight = FontWeight.SemiBold,
        fontSize = 16.sp,
        lineHeight = 22.sp
    ),
    bodyLarge = TextStyle(
        fontWeight = FontWeight.Normal,
        fontSize = 15.sp,
        lineHeight = 22.sp
    ),
    bodyMedium = TextStyle(
        fontWeight = FontWeight.Normal,
        fontSize = 14.sp,
        lineHeight = 20.sp
    ),
    labelMedium = TextStyle(
        fontWeight = FontWeight.Medium,
        fontSize = 12.sp,
        lineHeight = 16.sp
    )
)

@Composable
fun CivilObjectivesTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = CivilLightColorScheme,
        typography = CivilTypography,
        content = content
    )
}
