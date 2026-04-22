package org.waymate.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

// ── Brand colors ──────────────────────────────────────────────────────────────
val Green900   = Color(0xFF1A5C4A)
val Green700   = Color(0xFF1A7A66)
val Green500   = Color(0xFF1A8A72)
val LimeGreen  = Color(0xFF7DC948)
val LimeBg     = Color(0xFFB8E060)

val BadgeDriverBg   = Color(0xFFFFF7CC)
val BadgeDriverText = Color(0xFFB07D00)
val BadgePassBg     = Color(0xFFE6F7F0)
val BadgePassText   = Color(0xFF1A7A66)

val SocialBg  = Color(0xFFF4F4F4)
val YandexRed = Color(0xFFFC3F1D)
val VKBlue    = Color(0xFF0077FF)

val Background    = Color(0xFFF7F7F7)
val CardBg        = Color(0xFFFFFFFF)
val CardBorder    = Color(0xFFECECEC)
val TextPrimary   = Color(0xFF1F2937)
val TextSecondary = Color(0xFF9C9C9C)
val TextHint      = Color(0xFFAAAAAA)

// ── Color schemes ─────────────────────────────────────────────────────────────
private val LightColors = lightColorScheme(
    primary      = Green700,
    onPrimary    = Color.White,
    secondary    = LimeGreen,
    onSecondary  = Color(0xFF2D4A00),
    background   = Background,
    surface      = CardBg,
    onBackground = TextPrimary,
    onSurface    = TextPrimary,
)

private val DarkColors = darkColorScheme(
    primary     = Green500,
    onPrimary   = Color.White,
    secondary   = LimeGreen,
    onSecondary = Color(0xFF2D4A00),
)

@Composable
fun WaymateTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = if (darkTheme) DarkColors else LightColors,
        typography  = WaymateTypography,
        content     = content
    )
}
