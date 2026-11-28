package com.example.ui.theme

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

private val LightStorybookColors = lightColorScheme(
    primary = MagicPlum,
    onPrimary = Color.White,
    primaryContainer = MagicPlumContainer,
    onPrimaryContainer = TwilightInk,
    secondary = SunburstGold,
    onSecondary = TwilightInk,
    secondaryContainer = SunburstGoldContainer,
    onSecondaryContainer = TwilightInk,
    tertiary = MeadowMint,
    onTertiary = Color.White,
    tertiaryContainer = MeadowMintContainer,
    onTertiaryContainer = TwilightInk,
    error = BerryCoral,
    onError = Color.White,
    errorContainer = BerryCoralContainer,
    onErrorContainer = TwilightInk,
    background = StorybookCream,
    onBackground = TwilightInk,
    surface = StorybookCardSurface,
    onSurface = TwilightInk,
    surfaceVariant = StorybookWarmSurface,
    onSurfaceVariant = TwilightMuted,
    outline = Color(0xFFE2D6C8)
)

private val DarkStorybookColors = darkColorScheme(
    primary = Color(0xFFB394FF),
    onPrimary = TwilightInk,
    primaryContainer = Color(0xFF472F8C),
    onPrimaryContainer = DarkTwilightText,
    secondary = SunburstGold,
    onSecondary = TwilightInk,
    secondaryContainer = Color(0xFF5D4316),
    onSecondaryContainer = SunburstGoldContainer,
    tertiary = MeadowMint,
    onTertiary = TwilightInk,
    tertiaryContainer = Color(0xFF154F3B),
    onTertiaryContainer = MeadowMintContainer,
    error = BerryCoral,
    onError = Color.White,
    background = DarkTwilightBg,
    onBackground = DarkTwilightText,
    surface = DarkTwilightSurface,
    onSurface = DarkTwilightText,
    surfaceVariant = DarkTwilightCard,
    onSurfaceVariant = Color(0xFFCBBEE6),
    outline = Color(0xFF4F4173)
)

val StorybookShapes = Shapes(
    small = RoundedCornerShape(14.dp),
    medium = RoundedCornerShape(22.dp),
    large = RoundedCornerShape(28.dp),
    extraLarge = RoundedCornerShape(36.dp)
)

@Composable
fun LumiPovestiTheme(
    darkTheme: Boolean = false,
    content: @Composable () -> Unit
) {
    val colorScheme = if (darkTheme) DarkStorybookColors else LightStorybookColors

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        shapes = StorybookShapes,
        content = content
    )
}
