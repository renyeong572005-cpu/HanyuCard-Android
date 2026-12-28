package com.example.hanyucard.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Typography
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp

val VermilionLight = Color(0xFFC44133)
val VermilionDark = Color(0xFFE36556)
val WarmGoldLight = Color(0xFFC78A1B)
val WarmGoldDark = Color(0xFFE5B04C)
val JadeMasteredLight = Color(0xFF1F7A5C)
val JadeMasteredDark = Color(0xFF4AB38E)

private val HanyuLightColorScheme = lightColorScheme(
    primary = VermilionLight,
    onPrimary = Color.White,
    secondary = WarmGoldLight,
    onSecondary = Color.White,
    tertiary = JadeMasteredLight,
    background = Color(0xFFFAF7F2),
    onBackground = Color(0xFF231C18),
    surface = Color(0xFFFFFFFF),
    onSurface = Color(0xFF231C18),
    surfaceVariant = Color(0xFFEFE9DF),
    onSurfaceVariant = Color(0xFF6C6058),
    outline = Color(0xFFE8E0D5)
)

private val HanyuDarkColorScheme = darkColorScheme(
    primary = VermilionDark,
    onPrimary = Color(0xFF161210),
    secondary = WarmGoldDark,
    onSecondary = Color(0xFF161210),
    tertiary = JadeMasteredDark,
    background = Color(0xFF161210),
    onBackground = Color(0xFFF5EFE8),
    surface = Color(0xFF211B18),
    onSurface = Color(0xFFF5EFE8),
    surfaceVariant = Color(0xFF2F2723),
    onSurfaceVariant = Color(0xFFB0A49B),
    outline = Color(0xFF362C26)
)

private val HanyuTypography = Typography(
    headlineMedium = TextStyle(
        fontSize = 26.sp,
        lineHeight = 32.sp,
        fontWeight = FontWeight.Bold
    ),
    titleLarge = TextStyle(
        fontSize = 20.sp,
        lineHeight = 26.sp,
        fontWeight = FontWeight.Bold
    ),
    titleMedium = TextStyle(
        fontSize = 16.sp,
        lineHeight = 22.sp,
        fontWeight = FontWeight.SemiBold
    ),
    bodyMedium = TextStyle(
        fontSize = 14.sp,
        lineHeight = 20.sp
    ),
    labelMedium = TextStyle(
        fontSize = 12.sp,
        lineHeight = 16.sp,
        fontWeight = FontWeight.Medium
    )
)

@Composable
fun HanyuCardTheme(
    darkTheme: Boolean,
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = if (darkTheme) HanyuDarkColorScheme else HanyuLightColorScheme,
        typography = HanyuTypography,
        content = content
    )
}
