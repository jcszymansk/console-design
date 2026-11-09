package com.github.jcszymansk.console.design

import androidx.compose.material3.Typography
import androidx.compose.runtime.Immutable
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.em
import androidx.compose.ui.unit.sp

/**
 * Fonts are BUNDLED in res/font (SIL Open Font License) - do not use
 * Google "downloadable fonts": they need Play Services.
 *   res/font/archivo_regular.ttf, archivo_medium.ttf, archivo_semibold.ttf
 *   res/font/jetbrainsmono_regular.ttf, jetbrainsmono_medium.ttf
 */
val Archivo = FontFamily(
    Font(R.font.archivo_regular, FontWeight.Normal),
    Font(R.font.archivo_medium, FontWeight.Medium),
    Font(R.font.archivo_semibold, FontWeight.SemiBold),
)

val JetBrainsMono = FontFamily(
    Font(R.font.jetbrainsmono_regular, FontWeight.Normal),
    Font(R.font.jetbrainsmono_medium, FontWeight.Medium),
)

/**
 * Archivo = interface text. JetBrains Mono = DATA: times, dates in lists,
 * phone numbers, bitrates/codecs, server names, IDs, counters, section labels, tabs, tags.
 */
@Immutable
data class ConsoleType(
    val appTitle: TextStyle = TextStyle(fontFamily = Archivo, fontWeight = FontWeight.SemiBold, fontSize = 18.sp, lineHeight = 24.sp),
    val screenTitle: TextStyle = TextStyle(fontFamily = Archivo, fontWeight = FontWeight.Medium, fontSize = 17.sp, lineHeight = 24.sp),
    val headline: TextStyle = TextStyle(fontFamily = Archivo, fontWeight = FontWeight.SemiBold, fontSize = 22.sp, lineHeight = 28.sp),
    val bodyLarge: TextStyle = TextStyle(fontFamily = Archivo, fontWeight = FontWeight.Normal, fontSize = 16.sp, lineHeight = 24.sp),
    val body: TextStyle = TextStyle(fontFamily = Archivo, fontWeight = FontWeight.Normal, fontSize = 15.sp, lineHeight = 20.sp),
    val bodyStrong: TextStyle = TextStyle(fontFamily = Archivo, fontWeight = FontWeight.Medium, fontSize = 15.sp, lineHeight = 20.sp),
    val supporting: TextStyle = TextStyle(fontFamily = Archivo, fontWeight = FontWeight.Normal, fontSize = 14.sp, lineHeight = 19.sp),
    val button: TextStyle = TextStyle(fontFamily = Archivo, fontWeight = FontWeight.SemiBold, fontSize = 15.sp, lineHeight = 20.sp),
    val buttonSmall: TextStyle = TextStyle(fontFamily = Archivo, fontWeight = FontWeight.SemiBold, fontSize = 14.sp, lineHeight = 20.sp),
    val segment: TextStyle = TextStyle(fontFamily = Archivo, fontWeight = FontWeight.Medium, fontSize = 13.sp, lineHeight = 18.sp),
    /** Times in list rows (13:40), date/time picker fields. */
    val data: TextStyle = TextStyle(fontFamily = JetBrainsMono, fontWeight = FontWeight.Medium, fontSize = 15.sp, lineHeight = 20.sp),
    /** Metadata lines: "NL · MP3", "+1 555-010-0789", key-value values. */
    val dataSmall: TextStyle = TextStyle(fontFamily = JetBrainsMono, fontWeight = FontWeight.Normal, fontSize = 12.sp, lineHeight = 16.sp),
    val dataValue: TextStyle = TextStyle(fontFamily = JetBrainsMono, fontWeight = FontWeight.Normal, fontSize = 13.sp, lineHeight = 18.sp),
    /** Section headers and field labels: UPCOMING, NOTIFICATIONS, TO, MESSAGE. Always uppercase. */
    val label: TextStyle = TextStyle(fontFamily = JetBrainsMono, fontWeight = FontWeight.Medium, fontSize = 11.sp, lineHeight = 14.sp, letterSpacing = 0.08.em),
    /** Tabs: POPULAR, NEW ... Always uppercase. */
    val tab: TextStyle = TextStyle(fontFamily = JetBrainsMono, fontWeight = FontWeight.Medium, fontSize = 12.sp, lineHeight = 16.sp, letterSpacing = 0.06.em),
    /** Chips / filters. */
    val chip: TextStyle = TextStyle(fontFamily = JetBrainsMono, fontWeight = FontWeight.Medium, fontSize = 12.sp, lineHeight = 16.sp),
    /** Tags: URG, HIGH, LIVE, WEEKLY · THU, DELIVERED. Always uppercase. */
    val tag: TextStyle = TextStyle(fontFamily = JetBrainsMono, fontWeight = FontWeight.Medium, fontSize = 10.sp, lineHeight = 14.sp, letterSpacing = 0.05.em),
)

/** M3 typography mapped onto the same faces, for stock M3 components. */
fun ConsoleType.toMaterialTypography(): Typography = Typography(
    headlineSmall = headline,
    titleLarge = appTitle,
    titleMedium = screenTitle,
    titleSmall = bodyStrong,
    bodyLarge = bodyLarge,
    bodyMedium = body,
    bodySmall = supporting,
    labelLarge = buttonSmall,
    labelMedium = chip,
    labelSmall = tag,
)
