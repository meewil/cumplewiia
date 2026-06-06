package com.cumplewii.app.ui.theme

import androidx.compose.ui.graphics.Color
import androidx.compose.runtime.staticCompositionLocalOf

data class WiThemeColors(
    val name: String,
    val primary: Color,
    val secondary: Color,
    val gold: Color,
    val goldSoft: Color,
    val bgBase: Color,
    val bgSoft: Color,
    val bg10: Color,
    val cream: Color,
    val surfaceHigh: Color,
    val surfaceVariant: Color,
    val text700: Color,
    val text500: Color,
    val text300: Color,
    val isDark: Boolean = false
)

val PazThemeColors = WiThemeColors(
    name = "Paz",
    primary = Color(0xFF1B6A1E),
    secondary = Color(0xFF25B62A),
    gold = Color(0xFF25B62A),
    goldSoft = Color(0xFFA8E6AB),
    bgBase = Color(0xFFCCFFCE),
    bgSoft = Color(0xFFEBFFEB),
    bg10 = Color(0xFFE5FFE6),
    cream = Color(0xFFF2FFF3),
    surfaceHigh = Color(0xFFA8E6AB),
    surfaceVariant = Color(0xFFB9F1BD),
    text700 = Color(0xFF001A00),
    text500 = Color(0xFF003300),
    text300 = Color(0xFF006600)
)

val CieloThemeColors = WiThemeColors(
    name = "Cielo",
    primary = Color(0xFF0A559E),
    secondary = Color(0xFF1978D7),
    gold = Color(0xFF1978D7),
    goldSoft = Color(0xFFB8D9EB),
    bgBase = Color(0xFFCCEFFF),
    bgSoft = Color(0xFFE5F7FF),
    bg10 = Color(0xFFE5F7FF),
    cream = Color(0xFFF0FAFF),
    surfaceHigh = Color(0xFFB8D9EB),
    surfaceVariant = Color(0xFFCBE5F5),
    text700 = Color(0xFF000000),
    text500 = Color(0xFF1A1A1A),
    text300 = Color(0xFF333333)
)

val DulceThemeColors = WiThemeColors(
    name = "Dulce",
    primary = Color(0xFFBA1A1A),
    secondary = Color(0xFFFF3849),
    gold = Color(0xFFFF3849),
    goldSoft = Color(0xFFFFB3BA),
    bgBase = Color(0xFFFFCCD1),
    bgSoft = Color(0xFFFFEBED),
    bg10 = Color(0xFFFFE5E7),
    cream = Color(0xFFFFF5F6),
    surfaceHigh = Color(0xFFFFB3BA),
    surfaceVariant = Color(0xFFFFC5CB),
    text700 = Color(0xFF1A0000),
    text500 = Color(0xFF330000),
    text300 = Color(0xFF660000)
)

val OroThemeColors = WiThemeColors(
    name = "Oro",
    primary = Color(0xFF725C00),
    secondary = Color(0xFF6C5700),
    gold = Color(0xFFFACC00),
    goldSoft = Color(0xFFFFE066),
    bgBase = Color(0xFFFFF8D1),
    bgSoft = Color(0xFFFFFDE8),
    bg10 = Color(0xFFFFFBE7),
    cream = Color(0xFFFFF9ED),
    surfaceHigh = Color(0xFFFFF4CC),
    surfaceVariant = Color(0xFFFAEEC2),
    text700 = Color(0xFF1A1500),
    text500 = Color(0xFF332B00),
    text300 = Color(0xFF665500)
)

val MoraThemeColors = WiThemeColors(
    name = "Mora",
    primary = Color(0xFF4C00BD),
    secondary = Color(0xFF6A00F5),
    gold = Color(0xFF6A00F5),
    goldSoft = Color(0xFFC9A3FF),
    bgBase = Color(0xFFE4CCFF),
    bgSoft = Color(0xFFF4EBFF),
    bg10 = Color(0xFFF1E5FF),
    cream = Color(0xFFFAF5FF),
    surfaceHigh = Color(0xFFC9A3FF),
    surfaceVariant = Color(0xFFD4B8FF),
    text700 = Color(0xFF1A001A),
    text500 = Color(0xFF330033),
    text300 = Color(0xFF660066)
)

val FuturoThemeColors = WiThemeColors(
    name = "Futuro",
    primary = Color(0xFFFFDA34),
    secondary = Color(0xFFFFE066),
    gold = Color(0xFFFFDA34),
    goldSoft = Color(0xFF4B536A),
    bgBase = Color(0xFF21273B),
    bgSoft = Color(0xFF2A3148),
    bg10 = Color(0xFF303852),
    cream = Color(0xFF252C42),
    surfaceHigh = Color(0xFF2D3A52),
    surfaceVariant = Color(0xFF36405D),
    text700 = Color(0xFFFFF8D1),
    text500 = Color(0xFFE9E0B8),
    text300 = Color(0xFFCFC49A),
    isDark = true
)

val LocalWiThemeColors = staticCompositionLocalOf { OroThemeColors }
