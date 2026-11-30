package com.example.ui.theme

import androidx.compose.runtime.Immutable
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Color

val OrangePrimaryDark = Color(0xFFF97316)
val OrangePrimaryLight = Color(0xFFEA580C)
val OrangeSoftTextDark = Color(0xFFFDBA74)
val OrangeBright = Color(0xFFFB923C)
val OrangeDeep = Color(0xFFC2410C)

val TealDark = Color(0xFF14B8A6)
val TealLight = Color(0xFF0F766E)
val TealSoftTextDark = Color(0xFF5EEAD4)

val DarkBg = Color(0xFF090D16)
val DarkSurface = Color(0xFF111827)
val DarkCard = Color(0xFF141C2F)
val DarkElevated = Color(0xFF1B253D)
val DarkBorder = Color(0xFF25324D)
val DarkText = Color(0xFFF1F5F9)
val DarkMuted = Color(0xFF94A3B8)

val LightBg = Color(0xFFF8FAFC)
val LightSurface = Color(0xFFFFFFFF)
val LightElevated = Color(0xFFF1F5F9)
val LightBorder = Color(0xFFE2E8F0)
val LightText = Color(0xFF0F172A)
val LightMuted = Color(0xFF475569)

val HeaderNavyTop = Color(0xFF0B1120)
val HeaderNavyBottom = Color(0xFF131C31)

val CrisisRedDark = Color(0xFFEF4444)
val CrisisRedLight = Color(0xFFDC2626)
val CrisisRedDeep = Color(0xFF991B1B)

val GreenTagDark = Color(0xFF4ADE80)
val GreenTagLight = Color(0xFF15803D)

val VioletStart = Color(0xFF7C3AED)
val VioletEnd = Color(0xFF5B21B6)

@Immutable
data class HomeyColors(
  val isDark: Boolean,
  val background: Color,
  val surface: Color,
  val card: Color,
  val elevated: Color,
  val border: Color,
  val text: Color,
  val muted: Color,
  val primary: Color,
  val primaryDeep: Color,
  val primarySoftBg: Color,
  val primarySoftText: Color,
  val teal: Color,
  val tealDeep: Color,
  val tealSoftBg: Color,
  val tealSoftText: Color,
  val crisis: Color,
  val crisisDeep: Color,
  val crisisSoftBg: Color,
  val crisisSoftText: Color,
  val greenSoftBg: Color,
  val greenSoftText: Color,
  val infoBg: Color,
  val infoBorder: Color,
  val infoText: Color,
  val communityBg: Color,
  val communityBorder: Color,
  val communityText: Color,
  val warningBg: Color,
  val warningBorder: Color,
  val warningText: Color,
  val navBackground: Color,
)

val DarkHomeyColors =
  HomeyColors(
    isDark = true,
    background = DarkBg,
    surface = DarkSurface,
    card = DarkCard,
    elevated = DarkElevated,
    border = DarkBorder,
    text = DarkText,
    muted = DarkMuted,
    primary = OrangePrimaryDark,
    primaryDeep = OrangePrimaryLight,
    primarySoftBg = Color(0x29F97316),
    primarySoftText = OrangeBright,
    teal = TealDark,
    tealDeep = Color(0xFF0D9488),
    tealSoftBg = Color(0x2914B8A6),
    tealSoftText = TealSoftTextDark,
    crisis = CrisisRedDark,
    crisisDeep = CrisisRedDeep,
    crisisSoftBg = Color(0x24EF4444),
    crisisSoftText = Color(0xFFFCA5A5),
    greenSoftBg = Color(0x244ADE80),
    greenSoftText = GreenTagDark,
    infoBg = Color(0x243B82F6),
    infoBorder = Color(0x5260A5FA),
    infoText = Color(0xFFBFDBFE),
    communityBg = Color(0x2410B981),
    communityBorder = Color(0x5934D399),
    communityText = Color(0xFF6EE7B7),
    warningBg = Color(0x24F59E0B),
    warningBorder = Color(0x4DF59E0B),
    warningText = Color(0xFFFDE68A),
    navBackground = Color(0xF50F1626),
  )

val LightHomeyColors =
  HomeyColors(
    isDark = false,
    background = LightBg,
    surface = LightSurface,
    card = LightSurface,
    elevated = LightElevated,
    border = LightBorder,
    text = LightText,
    muted = LightMuted,
    primary = OrangePrimaryLight,
    primaryDeep = OrangeDeep,
    primarySoftBg = Color(0xFFFFEDD5),
    primarySoftText = OrangeDeep,
    teal = TealLight,
    tealDeep = Color(0xFF115E59),
    tealSoftBg = Color(0xFFCCFBF1),
    tealSoftText = TealLight,
    crisis = CrisisRedLight,
    crisisDeep = CrisisRedDeep,
    crisisSoftBg = Color(0xFFFEE2E2),
    crisisSoftText = CrisisRedDeep,
    greenSoftBg = Color(0xFFDCFCE7),
    greenSoftText = GreenTagLight,
    infoBg = Color(0xFFEFF6FF),
    infoBorder = Color(0x663B82F6),
    infoText = Color(0xFF1E40AF),
    communityBg = Color(0xFFECFDF5),
    communityBorder = Color(0x6610B981),
    communityText = Color(0xFF065F46),
    warningBg = Color(0xFFFEF3C7),
    warningBorder = Color(0x66D97706),
    warningText = Color(0xFF92400E),
    navBackground = Color(0xFAFFFFFF),
  )

val LocalHomeyColors = staticCompositionLocalOf { DarkHomeyColors }
