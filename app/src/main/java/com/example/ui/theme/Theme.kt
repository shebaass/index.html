package com.example.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.ReadOnlyComposable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

private val HomeyDarkColorScheme =
  darkColorScheme(
    primary = OrangePrimaryDark,
    onPrimary = Color.White,
    primaryContainer = Color(0x29F97316),
    onPrimaryContainer = OrangeSoftTextDark,
    secondary = TealDark,
    onSecondary = Color.White,
    secondaryContainer = Color(0x2914B8A6),
    onSecondaryContainer = TealSoftTextDark,
    background = DarkBg,
    onBackground = DarkText,
    surface = DarkSurface,
    onSurface = DarkText,
    surfaceVariant = DarkElevated,
    onSurfaceVariant = DarkMuted,
    outline = DarkBorder,
    error = CrisisRedDark,
    onError = Color.White,
  )

private val HomeyLightColorScheme =
  lightColorScheme(
    primary = OrangePrimaryLight,
    onPrimary = Color.White,
    primaryContainer = Color(0xFFFFEDD5),
    onPrimaryContainer = OrangeDeep,
    secondary = TealLight,
    onSecondary = Color.White,
    secondaryContainer = Color(0xFFCCFBF1),
    onSecondaryContainer = TealLight,
    background = LightBg,
    onBackground = LightText,
    surface = LightSurface,
    onSurface = LightText,
    surfaceVariant = LightElevated,
    onSurfaceVariant = LightMuted,
    outline = LightBorder,
    error = CrisisRedLight,
    onError = Color.White,
  )

private val HomeyShapes =
  Shapes(
    small = androidx.compose.foundation.shape.RoundedCornerShape(10.dp),
    medium = androidx.compose.foundation.shape.RoundedCornerShape(14.dp),
    large = androidx.compose.foundation.shape.RoundedCornerShape(18.dp),
  )

object HomeyTheme {
  val colors: HomeyColors
    @Composable
    @ReadOnlyComposable
    get() = LocalHomeyColors.current
}

@Composable
fun HookMeUpHomeyTheme(
  darkTheme: Boolean = true,
  content: @Composable () -> Unit,
) {
  val homeyColors = if (darkTheme) DarkHomeyColors else LightHomeyColors
  val materialScheme = if (darkTheme) HomeyDarkColorScheme else HomeyLightColorScheme

  CompositionLocalProvider(LocalHomeyColors provides homeyColors) {
    MaterialTheme(
      colorScheme = materialScheme,
      typography = HomeyTypography,
      shapes = HomeyShapes,
      content = content,
    )
  }
}
