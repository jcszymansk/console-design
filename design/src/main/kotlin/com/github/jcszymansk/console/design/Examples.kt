package com.github.jcszymansk.console.design

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.outlined.ArrowBack
import androidx.compose.material.icons.outlined.WarningAmber
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

/*
 * Reference compositions. They show how the building blocks combine; copy the pattern,
 * not the hard-coded strings. Each @Preview is also a screenshot-test target.
 */

/** ntrecv message list row. Unacknowledged = semibold title in text colour; acknowledged = regular, secondary colour. */
@Composable
fun MessageRow(
    priority: Priority,
    topic: String,
    time: String,
    title: String,
    body: String,
    acknowledged: Boolean,
    onClick: () -> Unit,
) {
    val c = Console.colors
    Row(
        Modifier
            .fillMaxWidth()
            .bottomHairline(c.dividerRow)
            .clickable(onClick = onClick)
            .padding(start = 12.dp, end = 16.dp, top = 11.dp, bottom = 11.dp),
        horizontalArrangement = Arrangement.spacedBy(10.dp),
    ) {
        PriorityTag(priority, Modifier.padding(top = 2.dp))
        Column(Modifier.weight(1f)) {
            Row {
                Text(topic, style = Console.type.dataSmall, color = c.textTertiary, modifier = Modifier.weight(1f))
                Text(time, style = Console.type.dataSmall, color = c.textTertiary)
            }
            Text(
                title,
                style = if (acknowledged) Console.type.body else Console.type.body.copy(fontWeight = FontWeight.SemiBold),
                color = if (acknowledged) c.textSecondary else c.text,
                modifier = Modifier.padding(top = 3.dp),
            )
            Text(body, style = Console.type.supporting, color = c.textSecondary, maxLines = 2, overflow = TextOverflow.Ellipsis,
                modifier = Modifier.padding(top = 2.dp))
        }
    }
}

@Composable
private fun SettingsSample() {
    Column(Modifier.fillMaxSize().background(Console.colors.background)) {
        ConsoleTopBar(
            title = "Settings",
            navigation = { ConsoleIconButton(Icons.AutoMirrored.Outlined.ArrowBack, "Back", onClick = {}) },
        )
        WarningBanner(
            text = "“Pause app activity if unused” is on. Android may stop ntrecv.",
            icon = Icons.Outlined.WarningAmber,
            actionLabel = "Fix",
            onAction = {},
        )
        SectionHeader("Notifications")
        SettingRow("Silent times", "off", onClick = {})
        SettingSwitchRow("Urgent breaks Do Not Disturb", checked = false, onCheckedChange = {})
        SettingRow("Urgent stops sounding after", "10 min", onClick = {})
    }
}

@Composable
private fun MessagesSample() {
    Column(Modifier.fillMaxSize().background(Console.colors.background)) {
        ConsoleTopBar(title = "Messages", count = "3")
        Row(Modifier.padding(start = 16.dp, end = 16.dp, top = 2.dp, bottom = 10.dp), horizontalArrangement = Arrangement.spacedBy(6.dp)) {
            FilterChip("unacked", selected = false, onClick = {})
        }
        MessageRow(Priority.Urgent, "home-alerts", "13:18", "Water leak detected", "Leak sensor in the basement is wet.", false) {}
        MessageRow(Priority.High, "home-alerts", "12:52", "Disk almost full", "The /srv volume on homelab is at 92 percent.", false) {}
        MessageRow(Priority.Low, "home-alerts", "11:07", "Front door opened", "Front door sensor reported open at 11:07.", true) {}
    }
}

@Composable
private fun EditSample() {
    Column(Modifier.fillMaxSize().background(Console.colors.background)) {
        ConsoleTopBar(
            title = "Edit message",
            navigation = { ConsoleIconButton(Icons.AutoMirrored.Outlined.ArrowBack, "Close", onClick = {}) },
            actions = { SmallPrimaryButton("Save", onClick = {}) },
        )
        Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(16.dp)) {
            Column { FieldLabel("To"); ConsoleTextField("+1 555-010-0456", {}, mono = true) }
            Column {
                FieldLabel("Repeat")
                SegmentedPicker(listOf("Once", "Daily", "Weekly", "Monthly", "Yearly"), selected = 2, onSelect = {})
                DayOfWeekPicker(listOf("Mo", "Tu", "We", "Th", "Fr", "Sa", "Su"), selected = setOf(3), onToggle = {},
                    modifier = Modifier.padding(top = 8.dp))
            }
            Row { PrimaryButton("Acknowledge", onClick = {}, modifier = Modifier.weight(1f)) }
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) { Tag("Weekly · Thu", TagKind.Outline); Tag("Delivered", TagKind.Ok) }
        }
    }
}

@Preview(name = "Settings dark", widthDp = 360, heightDp = 800)
@Composable internal fun SettingsDark() = ConsoleTheme(darkTheme = true) { SettingsSample() }

@Preview(name = "Settings light", widthDp = 360, heightDp = 800)
@Composable internal fun SettingsLight() = ConsoleTheme(darkTheme = false) { SettingsSample() }

@Preview(name = "Messages dark", widthDp = 360, heightDp = 800)
@Composable internal fun MessagesDark() = ConsoleTheme(darkTheme = true) { MessagesSample() }

@Preview(name = "Messages light", widthDp = 360, heightDp = 800)
@Composable internal fun MessagesLight() = ConsoleTheme(darkTheme = false) { MessagesSample() }

@Preview(name = "Edit dark", widthDp = 360, heightDp = 800)
@Composable internal fun EditDark() = ConsoleTheme(darkTheme = true) { EditSample() }

@Preview(name = "Edit light", widthDp = 360, heightDp = 800)
@Composable internal fun EditLight() = ConsoleTheme(darkTheme = false) { EditSample() }
