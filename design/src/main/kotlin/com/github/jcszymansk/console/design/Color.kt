package com.github.jcszymansk.console.design

import androidx.compose.material3.ColorScheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Immutable
import androidx.compose.ui.graphics.Color

/**
 * Colour tokens for the shared "Console" look (variant B, blue accent).
 * Names match the CSS variables in the mockups (design-reference/console-*.html).
 *
 * Rule of thumb:
 *  - accent       -> selected / active state and the ONE primary action per screen
 *  - urgent/high  -> ntrecv priority only, never decoration
 *  - ok           -> success state (e.g. "DELIVERED")
 *  - warn*        -> the "Android may stop the app" banner
 */
@Immutable
data class ConsoleColors(
    val background: Color,     // --bg     screen background
    val surface1: Color,       // --s1     raised rows, input boxes, mini player, selected row
    val surface2: Color,       // --s2     station tiles, placeholders
    val surface3: Color,       // --s3     selected segment in a segmented control
    val divider: Color,        // --ln     section / bar separators
    val dividerRow: Color,     // --ln2    hairline between list rows
    val border: Color,         // --bd     outlined controls (chips, day buttons, ghost buttons)
    val borderStrong: Color,   // --bd2    outlined tags
    val text: Color,           // --tx
    val textSecondary: Color,  // --tx2    supporting text, values
    val textTertiary: Color,   // --tx3    section labels, timestamps
    val icon: Color,           // --ctl    icon buttons
    val iconMuted: Color,      // --mi     inactive icons (outline heart)
    val accent: Color,         // --acc
    val onAccent: Color,       // --onacc
    val urgentContainer: Color,// --urgbg
    val onUrgent: Color,       // --urgtx
    val high: Color,           // --high
    val ok: Color,             // --ok
    val okBorder: Color,       // --okbd
    val danger: Color,         // --del    destructive text actions
    val warnContainer: Color,  // --wbg
    val warnBorder: Color,     // --wbd
    val onWarn: Color,         // --wtx
    val warnIcon: Color,       // --wic
    val switchTrackOff: Color, // --swoff
    val switchThumbOff: Color, // --knob
    val isDark: Boolean,
)

val DarkConsoleColors = ConsoleColors(
    background = Color(0xFF111315),
    surface1 = Color(0xFF1A1D20),
    surface2 = Color(0xFF23272B),
    surface3 = Color(0xFF33383D),
    divider = Color(0xFF262A2E),
    dividerRow = Color(0xFF1E2225),
    border = Color(0xFF2E3337),
    borderStrong = Color(0xFF3A4045),
    text = Color(0xFFE8EAEB),
    textSecondary = Color(0xFF9AA1A6),
    textTertiary = Color(0xFF8D959A),
    icon = Color(0xFFC9CED1),
    iconMuted = Color(0xFF5F676C),
    accent = Color(0xFF7FA8FF),
    onAccent = Color(0xFF0A1530),
    urgentContainer = Color(0xFFFF6B5E),
    onUrgent = Color(0xFF1F0703),
    high = Color(0xFFE3B341),
    ok = Color(0xFF8FD19A),
    okBorder = Color(0xFF3D5A40),
    danger = Color(0xFFFF7A6E),
    warnContainer = Color(0xFF1C1A12),
    warnBorder = Color(0xFF4A4020),
    onWarn = Color(0xFFE9DFC4),
    warnIcon = Color(0xFFE3B341),
    switchTrackOff = Color(0xFF2E3337),
    switchThumbOff = Color(0xFF8D959A),
    isDark = true,
)

val LightConsoleColors = ConsoleColors(
    background = Color(0xFFF6F7F8),
    surface1 = Color(0xFFECEEF0),
    surface2 = Color(0xFFE1E4E7),
    surface3 = Color(0xFFFFFFFF),
    divider = Color(0xFFDADEE2),
    dividerRow = Color(0xFFE6E9EC),
    border = Color(0xFFCDD2D6),
    borderStrong = Color(0xFFB9C0C5),
    text = Color(0xFF15181B),
    textSecondary = Color(0xFF4F585E),
    textTertiary = Color(0xFF5E676D),
    icon = Color(0xFF3A4247),
    iconMuted = Color(0xFF9AA1A6),
    accent = Color(0xFF2457D6),
    onAccent = Color(0xFFFFFFFF),
    urgentContainer = Color(0xFFC42B21),
    onUrgent = Color(0xFFFFFFFF),
    high = Color(0xFF8A5A00),
    ok = Color(0xFF2E6B37),
    okBorder = Color(0xFF9CC7A2),
    danger = Color(0xFFB42318),
    warnContainer = Color(0xFFFFF6DB),
    warnBorder = Color(0xFFEBD9A0),
    onWarn = Color(0xFF3D2E00),
    warnIcon = Color(0xFF8A5A00),
    switchTrackOff = Color(0xFFCDD2D6),
    switchThumbOff = Color(0xFFFFFFFF),
    isDark = false,
)

/**
 * Material 3 scheme derived from the tokens, so stock M3 pieces we still use
 * (dialogs, menus, snackbars, date/time pickers, text selection) match.
 * Never use dynamic colour (dynamicDarkColorScheme / dynamicLightColorScheme).
 */
fun ConsoleColors.toMaterialScheme(): ColorScheme =
    if (isDark) darkColorScheme(
        primary = accent, onPrimary = onAccent,
        primaryContainer = surface3, onPrimaryContainer = accent,
        secondary = accent, onSecondary = onAccent,
        secondaryContainer = surface3, onSecondaryContainer = text,
        background = background, onBackground = text,
        surface = background, onSurface = text,
        surfaceVariant = surface1, onSurfaceVariant = textSecondary,
        surfaceContainerLowest = background, surfaceContainerLow = surface1,
        surfaceContainer = surface1, surfaceContainerHigh = surface2,
        surfaceContainerHighest = surface3,
        outline = border, outlineVariant = divider,
        error = urgentContainer, onError = onUrgent,
        errorContainer = urgentContainer, onErrorContainer = onUrgent,
        inverseSurface = text, inverseOnSurface = background, inversePrimary = LightConsoleColors.accent,
        scrim = Color.Black,
    ) else lightColorScheme(
        primary = accent, onPrimary = onAccent,
        primaryContainer = surface1, onPrimaryContainer = accent,
        secondary = accent, onSecondary = onAccent,
        secondaryContainer = surface1, onSecondaryContainer = text,
        background = background, onBackground = text,
        surface = background, onSurface = text,
        surfaceVariant = surface1, onSurfaceVariant = textSecondary,
        surfaceContainerLowest = surface3, surfaceContainerLow = surface1,
        surfaceContainer = surface1, surfaceContainerHigh = surface2,
        surfaceContainerHighest = surface2,
        outline = border, outlineVariant = divider,
        error = urgentContainer, onError = onUrgent,
        errorContainer = urgentContainer, onErrorContainer = onUrgent,
        inverseSurface = text, inverseOnSurface = background, inversePrimary = DarkConsoleColors.accent,
        scrim = Color.Black,
    )
