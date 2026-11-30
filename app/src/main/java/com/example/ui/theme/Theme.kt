package com.example.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable

private val VintageLightColorScheme = lightColorScheme(
  primary = CoffeeBrown,
  onPrimary = CreamPaper,
  primaryContainer = WarmSand,
  onPrimaryContainer = InkDark,
  secondary = DarkOlive,
  onSecondary = CreamPaper,
  secondaryContainer = SoftGoldTint,
  onSecondaryContainer = InkDark,
  tertiary = AgedBronze,
  onTertiary = MatteBlack,
  tertiaryContainer = EspressoDark,
  onTertiaryContainer = AntiqueGold,
  background = AgedParchment,
  onBackground = InkDark,
  surface = CreamPaper,
  onSurface = InkDark,
  surfaceVariant = WarmSand,
  onSurfaceVariant = InkMuted,
  outline = AgedBronze,
  outlineVariant = SoftTaupe,
  error = BarberRed,
  onError = CreamPaper,
)

private val VintageDarkColorScheme = darkColorScheme(
  primary = AntiqueGold,
  onPrimary = MatteBlack,
  primaryContainer = CoffeeBrown,
  onPrimaryContainer = InkOnDark,
  secondary = OliveMuted,
  onSecondary = CreamPaper,
  secondaryContainer = DarkOlive,
  onSecondaryContainer = InkOnDark,
  tertiary = AgedBronze,
  onTertiary = MatteBlack,
  tertiaryContainer = WarmWalnut,
  onTertiaryContainer = InkOnDark,
  background = MatteBlack,
  onBackground = InkOnDark,
  surface = EspressoDark,
  onSurface = InkOnDark,
  surfaceVariant = CoffeeBrown,
  onSurfaceVariant = InkMutedOnDark,
  outline = AgedBronze,
  outlineVariant = WarmWalnut,
  error = BarberRed,
  onError = CreamPaper,
)

@Composable
fun BarberShopCentralTheme(
  darkTheme: Boolean = isSystemInDarkTheme(),
  content: @Composable () -> Unit,
) {
  val colorScheme = if (darkTheme) VintageDarkColorScheme else VintageLightColorScheme

  MaterialTheme(
    colorScheme = colorScheme,
    typography = BarberTypography,
    shapes = BarberShapes,
    content = content,
  )
}
