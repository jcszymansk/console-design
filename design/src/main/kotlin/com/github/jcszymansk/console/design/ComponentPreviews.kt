package com.github.jcszymansk.console.design

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.outlined.ArrowBack
import androidx.compose.material.icons.outlined.Add
import androidx.compose.material.icons.outlined.CalendarToday
import androidx.compose.material.icons.outlined.Close
import androidx.compose.material.icons.outlined.Schedule
import androidx.compose.material.icons.outlined.Search
import androidx.compose.material.icons.outlined.Star
import androidx.compose.material.icons.outlined.WarningAmber
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

/*
 * Previews of every component and each of its states. They are the screenshot-test targets for
 * the components, so each group is one sample rendered in dark and light. Full-width rows sit
 * outside the padded column, as they do on a screen.
 */

@Composable
private fun BarsSample() {
    Column(Modifier.fillMaxSize().background(Console.colors.background)) {
        ConsoleTopBar(title = "Messages", count = "3")
        ConsoleTopBar(
            title = "Edit message",
            navigation = { ConsoleIconButton(Icons.AutoMirrored.Outlined.ArrowBack, "Back", onClick = {}) },
            actions = {
                ConsoleIconButton(Icons.Outlined.Search, "Search", onClick = {})
                SmallPrimaryButton("Save", onClick = {})
            },
        )
        MonoTabs(listOf("Browse", "Genres", "Favourites", "Recent"), selected = 1, onSelect = {})
        SectionHeader("Upcoming")
        SectionHeader("Notifications", actionLabel = "Clear", onAction = {})
    }
}

@Composable
private fun ButtonsSample() {
    Column(Modifier.fillMaxSize().background(Console.colors.background)) {
        Column(Modifier.padding(ConsoleDimens.screenPadding), verticalArrangement = Arrangement.spacedBy(16.dp)) {
            Row { PrimaryButton("Acknowledge", onClick = {}, modifier = Modifier.weight(1f)) }
            Row { PrimaryButton("Schedule", onClick = {}, modifier = Modifier.weight(1f), icon = Icons.Outlined.CalendarToday) }
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                PrimaryButton("Play", onClick = {}, modifier = Modifier.weight(1f))
                GhostIconButton(Icons.Outlined.Star, "Favourite", onClick = {})
            }
            SmallPrimaryButton("Save", onClick = {})
            ConsoleIconButton(Icons.Outlined.Search, "Search", onClick = {})
            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.End) {
                ConsoleFab("New", Icons.Outlined.Add, onClick = {})
            }
        }
    }
}

@Composable
private fun TagsSample() {
    Column(Modifier.fillMaxSize().background(Console.colors.background)) {
        Column(Modifier.padding(ConsoleDimens.screenPadding), verticalArrangement = Arrangement.spacedBy(16.dp)) {
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                TagKind.entries.forEach { Tag(it.name, it) }
            }
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                Priority.entries.forEach { PriorityTag(it) }
            }
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                FilterChip("unacked", selected = false, onClick = {})
                FilterChip("server", selected = true, onClick = {})
                FilterChip("topic", selected = false, onClick = {}, trailingIcon = Icons.Outlined.Close)
            }
        }
    }
}

@Composable
private fun ControlsSample() {
    Column(Modifier.fillMaxSize().background(Console.colors.background)) {
        Column(Modifier.padding(ConsoleDimens.screenPadding), verticalArrangement = Arrangement.spacedBy(16.dp)) {
            Row(horizontalArrangement = Arrangement.spacedBy(16.dp)) {
                ConsoleSwitch(checked = true)
                ConsoleSwitch(checked = false)
            }
            SegmentedPicker(listOf("Once", "Daily", "Weekly", "Monthly", "Yearly"), selected = 2, onSelect = {})
            DayOfWeekPicker(listOf("Mo", "Tu", "We", "Th", "Fr", "Sa", "Su"), selected = setOf(0, 3), onToggle = {})
            DayOfWeekPicker(listOf("Mo", "Tu", "We", "Th", "Fr", "Sa", "Su"), selected = emptySet(), onToggle = {})
        }
    }
}

@Composable
private fun SettingsRowsSample() {
    Column(Modifier.fillMaxSize().background(Console.colors.background)) {
        WarningBanner(
            text = "Battery optimisation may stop ntrecv.",
            icon = Icons.Outlined.WarningAmber,
            actionLabel = "Fix",
            onAction = {},
        )
        SettingRow("Silent times", "off", onClick = {})
        SettingRow("Sound", null, onClick = {})
        SettingSwitchRow("Urgent breaks Do Not Disturb", checked = true, onCheckedChange = {})
        SettingSwitchRow("Keep screen on", checked = false, onCheckedChange = {})
    }
}

@Composable
private fun FieldsSample() {
    Column(Modifier.fillMaxSize().background(Console.colors.background)) {
        Column(Modifier.padding(ConsoleDimens.screenPadding), verticalArrangement = Arrangement.spacedBy(16.dp)) {
            Column { FieldLabel("Empty"); ConsoleTextField("", {}) }
            Column { FieldLabel("Filled"); ConsoleTextField("Weekly", {}) }
            Column { FieldLabel("To"); ConsoleTextField("+1 555-010-0456", {}, mono = true) }
            Column {
                FieldLabel("Message")
                ConsoleTextField("Leak sensor in the basement is wet.", {}, singleLine = false, minLines = 3)
            }
            Column {
                FieldLabel("Search")
                ConsoleTextField(
                    "ntrecv",
                    {},
                    trailing = { ConsoleIconButton(Icons.Outlined.Close, "Clear", onClick = {}) },
                )
            }
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                Column(Modifier.weight(1f)) {
                    FieldLabel("Date")
                    PickerField("2026-11-09", Icons.Outlined.CalendarToday, onClick = {})
                }
                Column(Modifier.weight(1f)) {
                    FieldLabel("Time")
                    PickerField("13:18", Icons.Outlined.Schedule, onClick = {})
                }
            }
        }
    }
}

@Composable
private fun DataSample() {
    Column(Modifier.fillMaxSize().background(Console.colors.background)) {
        Column(Modifier.padding(ConsoleDimens.screenPadding), verticalArrangement = Arrangement.spacedBy(16.dp)) {
            KeyValueTable(
                rows = listOf(
                    KeyValueRow("Station", "KEXP"),
                    KeyValueRow("Bitrate", "128 kbps"),
                    KeyValueRow("Codec", "MP3"),
                    KeyValueRow("Listeners", "42"),
                    KeyValueRow("Web", "arrow.nl", onClick = {}),
                ),
            )
            Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                InitialsTile("KX")
                InitialsTile("KX", active = true)
            }
        }
    }
}

@Preview(name = "Bars dark", widthDp = 360, heightDp = 800)
@Composable internal fun BarsDark() = ConsoleTheme(darkTheme = true) { BarsSample() }

@Preview(name = "Bars light", widthDp = 360, heightDp = 800)
@Composable internal fun BarsLight() = ConsoleTheme(darkTheme = false) { BarsSample() }

@Preview(name = "Buttons dark", widthDp = 360, heightDp = 800)
@Composable internal fun ButtonsDark() = ConsoleTheme(darkTheme = true) { ButtonsSample() }

@Preview(name = "Buttons light", widthDp = 360, heightDp = 800)
@Composable internal fun ButtonsLight() = ConsoleTheme(darkTheme = false) { ButtonsSample() }

@Preview(name = "Tags dark", widthDp = 360, heightDp = 800)
@Composable internal fun TagsDark() = ConsoleTheme(darkTheme = true) { TagsSample() }

@Preview(name = "Tags light", widthDp = 360, heightDp = 800)
@Composable internal fun TagsLight() = ConsoleTheme(darkTheme = false) { TagsSample() }

@Preview(name = "Controls dark", widthDp = 360, heightDp = 800)
@Composable internal fun ControlsDark() = ConsoleTheme(darkTheme = true) { ControlsSample() }

@Preview(name = "Controls light", widthDp = 360, heightDp = 800)
@Composable internal fun ControlsLight() = ConsoleTheme(darkTheme = false) { ControlsSample() }

@Preview(name = "Settings rows dark", widthDp = 360, heightDp = 800)
@Composable internal fun SettingsRowsDark() = ConsoleTheme(darkTheme = true) { SettingsRowsSample() }

@Preview(name = "Settings rows light", widthDp = 360, heightDp = 800)
@Composable internal fun SettingsRowsLight() = ConsoleTheme(darkTheme = false) { SettingsRowsSample() }

@Preview(name = "Fields dark", widthDp = 360, heightDp = 800)
@Composable internal fun FieldsDark() = ConsoleTheme(darkTheme = true) { FieldsSample() }

@Preview(name = "Fields light", widthDp = 360, heightDp = 800)
@Composable internal fun FieldsLight() = ConsoleTheme(darkTheme = false) { FieldsSample() }

@Preview(name = "Data dark", widthDp = 360, heightDp = 800)
@Composable internal fun DataDark() = ConsoleTheme(darkTheme = true) { DataSample() }

@Preview(name = "Data light", widthDp = 360, heightDp = 800)
@Composable internal fun DataLight() = ConsoleTheme(darkTheme = false) { DataSample() }
