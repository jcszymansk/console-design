package com.github.jcszymansk.console.design

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.ReadOnlyComposable
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.unit.dp

/** Corner radii. Nothing in the UI is pill-shaped except the round heart/icon touch areas. */
object ConsoleShapes {
    val tag = RoundedCornerShape(3.dp)        // URG / LIVE / WEEKLY tags, switch thumb
    val small = RoundedCornerShape(4.dp)      // chips, day buttons, segments, switch track, tiles
    val medium = RoundedCornerShape(5.dp)     // input boxes, Save button
    val large = RoundedCornerShape(6.dp)      // primary buttons, FAB, ghost buttons, banners, artwork
}

/** Spacing and sizes, in dp. */
object ConsoleDimens {
    val screenPadding = 16.dp       // horizontal page padding
    val topBarHeight = 52.dp
    val touchTarget = 48.dp         // every icon button
    val rowMinHeight = 50.dp        // settings rows
    val listRowHeight = 60.dp       // station rows
    val tileSize = 38.dp            // station logo tile in lists
    val primaryButtonHeight = 56.dp // full-size primary (Pause, Acknowledge)
    val smallButtonHeight = 36.dp   // Save in a top bar
    val fabHeight = 52.dp
    val fieldMinHeight = 46.dp
    val sectionHeaderTop = 18.dp
    val sectionHeaderBottom = 8.dp
}

private val LocalConsoleColors = staticCompositionLocalOf { DarkConsoleColors }
private val LocalConsoleType = staticCompositionLocalOf { ConsoleType() }

/** Access tokens anywhere: Console.colors.accent, Console.type.label ... */
object Console {
    val colors: ConsoleColors
        @Composable @ReadOnlyComposable get() = LocalConsoleColors.current
    val type: ConsoleType
        @Composable @ReadOnlyComposable get() = LocalConsoleType.current
}

/**
 * Wrap every app's content in this. Follows the system dark/light setting by default;
 * the apps' own "Theme: System / Light / Dark" preference should feed [darkTheme].
 * No dynamic colour, on purpose: the three apps must look the same.
 */
@Composable
fun ConsoleTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit,
) {
    val colors = if (darkTheme) DarkConsoleColors else LightConsoleColors
    val type = ConsoleType()
    CompositionLocalProvider(
        LocalConsoleColors provides colors,
        LocalConsoleType provides type,
    ) {
        MaterialTheme(
            colorScheme = colors.toMaterialScheme(),
            typography = type.toMaterialTypography(),
            shapes = Shapes(
                extraSmall = ConsoleShapes.small,
                small = ConsoleShapes.small,
                medium = ConsoleShapes.large,
                large = ConsoleShapes.large,
                extraLarge = ConsoleShapes.large,
            ),
            content = content,
        )
    }
}
