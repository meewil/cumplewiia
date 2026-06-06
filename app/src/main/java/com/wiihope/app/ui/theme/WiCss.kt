package com.cumplewii.app.ui.theme

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ColorScheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Typography
import androidx.compose.material3.lightColorScheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.googlefonts.Font
import androidx.compose.ui.text.googlefonts.GoogleFont
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.cumplewii.app.R

private val googleFontProvider = GoogleFont.Provider(
    providerAuthority = "com.google.android.gms.fonts",
    providerPackage = "com.google.android.gms",
    certificates = R.array.com_google_android_gms_fonts_certs,
)

val WiiFontFamily = FontFamily(
    Font(GoogleFont("Poppins"), googleFontProvider, FontWeight.Normal),
    Font(GoogleFont("Poppins"), googleFontProvider, FontWeight.Medium),
    Font(GoogleFont("Poppins"), googleFontProvider, FontWeight.SemiBold),
    Font(GoogleFont("Poppins"), googleFontProvider, FontWeight.Bold),
)

val WiiDisplayFontFamily = FontFamily(
    Font(GoogleFont("Outfit"), googleFontProvider, FontWeight.Medium),
    Font(GoogleFont("Outfit"), googleFontProvider, FontWeight.SemiBold),
    Font(GoogleFont("Outfit"), googleFontProvider, FontWeight.Bold),
)

object WiCss {
    // Dynamic Reactive Colors mapped directly from LocalWiThemeColors CompositionLocal
    val primary: Color @Composable get() = LocalWiThemeColors.current.primary
    val secondary: Color @Composable get() = LocalWiThemeColors.current.secondary
    val gold: Color @Composable get() = LocalWiThemeColors.current.gold
    val goldSoft: Color @Composable get() = LocalWiThemeColors.current.goldSoft
    val bgBase: Color @Composable get() = LocalWiThemeColors.current.bgBase
    val bgSoft: Color @Composable get() = LocalWiThemeColors.current.bgSoft
    val bg10: Color @Composable get() = LocalWiThemeColors.current.bg10
    val cream: Color @Composable get() = LocalWiThemeColors.current.cream
    val surfaceHigh: Color @Composable get() = LocalWiThemeColors.current.surfaceHigh
    val surfaceVariant: Color @Composable get() = LocalWiThemeColors.current.surfaceVariant
    val text700: Color @Composable get() = LocalWiThemeColors.current.text700
    val text500: Color @Composable get() = LocalWiThemeColors.current.text500
    val text300: Color @Composable get() = LocalWiThemeColors.current.text300
    val isDark: Boolean @Composable get() = LocalWiThemeColors.current.isDark

    // Standard static base colors
    val goldGlow = Color(0x4DFACC00)
    val glassWhite = Color(0xCCFFFDE8)
    val white = Color.White
    val black = Color(0xFF1A1500)
    val gray = Color(0xFF665500)
    val grayLight = Color(0xFFD1C6AB)
    val error = Color(0xFFBA1A1A)
    val errorContainer = Color(0xFFFFDAD6)
    val warning = Color(0xFFFF9800)
    val info = Color(0xFF2196F3)

    // Dynamic Brushes and Gradients
    val gradBase: Brush @Composable get() = Brush.radialGradient(
        colors = listOf(bgSoft, bgBase),
        radius = 1200f,
    )
    val gradPremium: Brush @Composable get() = Brush.linearGradient(
        colors = if (isDark) listOf(bgBase, bgSoft, cream) else listOf(bgSoft, bgBase, cream),
    )
    val gradHero: Brush @Composable get() = Brush.verticalGradient(
        colors = if (isDark) {
            listOf(bg10.copy(alpha = 0.98f), surfaceVariant.copy(alpha = 0.88f), bgSoft.copy(alpha = 0.76f))
        } else {
            listOf(bg10, surfaceHigh.copy(alpha = 0.20f), bgSoft.copy(alpha = 0.60f))
        },
    )
    val gradGold: Brush @Composable get() = Brush.linearGradient(
        colors = listOf(goldSoft, gold),
    )
    val gradGoldSoft: Brush @Composable get() = Brush.linearGradient(
        colors = listOf(goldSoft.copy(alpha = 0.8f), gold),
    )

    // Design layout tokens
    val r8 = 8.dp
    val r12 = 12.dp
    val r16 = 16.dp
    val r20 = 20.dp
    val r24 = 24.dp
    val r28 = 28.dp
    val r32 = 32.dp
    val s8 = 8.dp
    val s12 = 12.dp
    val s16 = 16.dp
    val s20 = 20.dp
    val s24 = 24.dp
    val s32 = 32.dp

    val padM = PaddingValues(horizontal = 16.dp, vertical = 10.dp)
    val padL = PaddingValues(horizontal = 20.dp, vertical = 16.dp)

    fun glassShape(intensity: Float = 0.55f) =
        RoundedCornerShape(if (intensity > 0.75f) r24 else r20)

    @Composable
    fun glassBorder(intensity: Float = 0.55f) =
        BorderStroke(
            if (isDark) 0.5.dp else 1.dp,
            if (isDark) primary.copy(alpha = 0.11f + intensity * 0.11f) else goldSoft.copy(alpha = 0.40f + intensity * 0.25f),
        )

    @Composable
    fun glassColors(intensity: Float = 0.55f) = CardDefaults.cardColors(
        containerColor = if (isDark) {
            bg10.copy(alpha = 0.72f + intensity * 0.18f)
        } else {
            bg10.copy(alpha = 0.72f + intensity * 0.18f)
        },
        contentColor = text700,
    )

    @Composable
    fun softSurface(alpha: Float = 0.70f): Color =
        if (isDark) bg10.copy(alpha = alpha) else white.copy(alpha = alpha)

    @Composable
    fun chromeSurface(alpha: Float = 0.98f): Color =
        if (isDark) cream.copy(alpha = alpha) else cream.copy(alpha = alpha)
}

private val CumpleWiiTypography = Typography(
    displayLarge = TextStyle(fontFamily = WiiDisplayFontFamily, fontWeight = FontWeight.SemiBold, fontSize = 48.sp, lineHeight = 52.sp),
    displayMedium = TextStyle(fontFamily = WiiDisplayFontFamily, fontWeight = FontWeight.SemiBold, fontSize = 36.sp, lineHeight = 44.sp),
    headlineLarge = TextStyle(fontFamily = WiiDisplayFontFamily, fontWeight = FontWeight.Medium, fontSize = 28.sp, lineHeight = 36.sp),
    headlineMedium = TextStyle(fontFamily = WiiDisplayFontFamily, fontWeight = FontWeight.Medium, fontSize = 22.sp, lineHeight = 30.sp),
    headlineSmall = TextStyle(fontFamily = WiiDisplayFontFamily, fontWeight = FontWeight.Medium, fontSize = 18.sp, lineHeight = 24.sp),
    titleLarge = TextStyle(fontFamily = WiiFontFamily, fontWeight = FontWeight.SemiBold, fontSize = 18.sp, lineHeight = 24.sp),
    titleMedium = TextStyle(fontFamily = WiiFontFamily, fontWeight = FontWeight.SemiBold, fontSize = 16.sp, lineHeight = 22.sp),
    titleSmall = TextStyle(fontFamily = WiiFontFamily, fontWeight = FontWeight.Medium, fontSize = 14.sp, lineHeight = 20.sp),
    bodyLarge = TextStyle(fontFamily = WiiFontFamily, fontWeight = FontWeight.Normal, fontSize = 16.sp, lineHeight = 26.sp),
    bodyMedium = TextStyle(fontFamily = WiiFontFamily, fontWeight = FontWeight.Normal, fontSize = 14.sp, lineHeight = 22.sp),
    bodySmall = TextStyle(fontFamily = WiiFontFamily, fontWeight = FontWeight.Normal, fontSize = 12.sp, lineHeight = 18.sp),
    labelLarge = TextStyle(fontFamily = WiiFontFamily, fontWeight = FontWeight.SemiBold, fontSize = 14.sp, letterSpacing = 0.05.sp),
    labelMedium = TextStyle(fontFamily = WiiFontFamily, fontWeight = FontWeight.Medium, fontSize = 12.sp),
    labelSmall = TextStyle(fontFamily = WiiFontFamily, fontWeight = FontWeight.Medium, fontSize = 10.sp, letterSpacing = 0.04.sp),
)

object WiText {
    val display: TextStyle @Composable get() = TextStyle(fontFamily = WiiDisplayFontFamily, fontSize = 34.sp, fontWeight = FontWeight.Bold, color = WiCss.text700, lineHeight = 40.sp)
    val h1: TextStyle @Composable get() = TextStyle(fontFamily = WiiDisplayFontFamily, fontSize = 27.sp, fontWeight = FontWeight.SemiBold, color = WiCss.text700, lineHeight = 33.sp)
    val h2: TextStyle @Composable get() = TextStyle(fontFamily = WiiDisplayFontFamily, fontSize = 21.sp, fontWeight = FontWeight.SemiBold, color = WiCss.text700, lineHeight = 29.sp)
    val h3: TextStyle @Composable get() = TextStyle(fontFamily = WiiDisplayFontFamily, fontSize = 16.sp, fontWeight = FontWeight.SemiBold, color = WiCss.text700, lineHeight = 22.sp)
    val body: TextStyle @Composable get() = TextStyle(fontFamily = WiiFontFamily, fontSize = 14.sp, fontWeight = FontWeight.Normal, color = WiCss.text500, lineHeight = 22.sp)
    val small: TextStyle @Composable get() = TextStyle(fontFamily = WiiFontFamily, fontSize = 12.sp, fontWeight = FontWeight.Medium, color = WiCss.text300, lineHeight = 18.sp)
    val tiny: TextStyle @Composable get() = TextStyle(fontFamily = WiiFontFamily, fontSize = 10.sp, fontWeight = FontWeight.Medium, color = WiCss.text300, lineHeight = 15.sp)
    val label: TextStyle @Composable get() = TextStyle(fontFamily = WiiFontFamily, fontSize = 11.sp, fontWeight = FontWeight.SemiBold, color = WiCss.text300, letterSpacing = 0.8.sp)
    val gold: TextStyle @Composable get() = TextStyle(fontFamily = WiiFontFamily, fontSize = 14.sp, fontWeight = FontWeight.SemiBold, color = WiCss.secondary)
}

@Composable
fun Modifier.premiumBackground(): Modifier = background(WiCss.gradPremium)

@Composable
fun Modifier.softGlassShadow(): Modifier = shadow(
    elevation = if (WiCss.isDark) 12.dp else 20.dp,
    shape = RoundedCornerShape(WiCss.r20),
    ambientColor = WiCss.primary.copy(alpha = if (WiCss.isDark) 0.18f else 0.10f),
    spotColor = WiCss.gold.copy(alpha = if (WiCss.isDark) 0.12f else 0.18f),
)

@Composable
fun Modifier.goldGlowShadow(): Modifier = shadow(
    elevation = 12.dp,
    shape = RoundedCornerShape(WiCss.r16),
    ambientColor = WiCss.gold.copy(alpha = 0.08f),
    spotColor = WiCss.gold.copy(alpha = 0.20f),
)

@Composable
fun CumpleWiiTheme(themeColors: WiThemeColors = PazThemeColors, content: @Composable () -> Unit) {
    CompositionLocalProvider(LocalWiThemeColors provides themeColors) {
        val dynamicColorScheme = if (WiCss.isDark) {
            darkColorScheme(
                primary = WiCss.primary,
                onPrimary = WiCss.bgBase,
                primaryContainer = WiCss.bg10,
                onPrimaryContainer = WiCss.text700,
                secondary = WiCss.secondary,
                onSecondary = WiCss.bgBase,
                background = WiCss.bgBase,
                surface = WiCss.cream,
                surfaceVariant = WiCss.surfaceVariant,
                onSurface = WiCss.text700,
                onSurfaceVariant = WiCss.text500,
                error = WiCss.error,
            )
        } else {
            lightColorScheme(
                primary = WiCss.primary,
                onPrimary = WiCss.white,
                primaryContainer = WiCss.gold,
                onPrimaryContainer = WiCss.black,
                secondary = WiCss.secondary,
                onSecondary = WiCss.white,
                background = WiCss.bgBase,
                surface = WiCss.cream,
                surfaceVariant = WiCss.surfaceVariant,
                onSurface = WiCss.text700,
                onSurfaceVariant = WiCss.text500,
                error = WiCss.error,
            )
        }
        MaterialTheme(
            colorScheme = dynamicColorScheme,
            typography = CumpleWiiTypography,
            content = content,
        )
    }
}
