package com.github.jcszymansk.console.design

import androidx.compose.animation.core.animateDpAsState
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.RowScope
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.defaultMinSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBars
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.selection.selectable
import androidx.compose.foundation.selection.toggleable
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.material3.ripple
import androidx.compose.runtime.Composable
import androidx.compose.runtime.Immutable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.clearAndSetSemantics
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.semantics.text
import androidx.compose.ui.text.LinkAnnotation
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.withLink
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp

// ---------------------------------------------------------------------------
// Small helpers
// ---------------------------------------------------------------------------

/** 1 px hairline along the bottom edge (list rows, bars). */
fun Modifier.bottomHairline(color: Color): Modifier = drawBehind {
    val y = size.height - 0.5f
    drawLine(color, Offset(0f, y), Offset(size.width, y), strokeWidth = 1f)
}

// ---------------------------------------------------------------------------
// Top bar
// ---------------------------------------------------------------------------

/**
 * Top bar. Actions are ICONS ([ConsoleIconButton]) - never text links.
 * A primary action that saves (e.g. "Save") may be a [SmallPrimaryButton] at the end.
 * Root screens: no navigation icon, [ConsoleType.appTitle]. Sub-screens: back/close icon, [ConsoleType.screenTitle].
 */
@Composable
fun ConsoleTopBar(
    title: String,
    modifier: Modifier = Modifier,
    navigation: (@Composable () -> Unit)? = null,
    count: String? = null,
    titleStyle: TextStyle = if (navigation == null) Console.type.appTitle else Console.type.screenTitle,
    titleColor: Color = Console.colors.text,
    actions: @Composable RowScope.() -> Unit = {},
) {
    Row(
        modifier
            .fillMaxWidth()
            .background(Console.colors.background)
            .windowInsetsPadding(WindowInsets.statusBars)
            .height(ConsoleDimens.topBarHeight)
            .padding(start = if (navigation == null) 16.dp else 4.dp, end = 4.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        navigation?.invoke()
        Row(Modifier.weight(1f), verticalAlignment = Alignment.CenterVertically) {
            Text(title, style = titleStyle, color = titleColor, maxLines = 1, overflow = TextOverflow.Ellipsis)
            if (count != null) {
                Spacer(Modifier.width(8.dp))
                Tag(count, TagKind.Accent)
            }
        }
        actions()
    }
}

/** 48 dp touch target, 22 dp icon. Use outlined, 1.5-2 px stroke icons (e.g. Icons.Outlined.*). */
@Composable
fun ConsoleIconButton(
    icon: ImageVector,
    contentDescription: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    tint: Color = Console.colors.icon,
    size: Dp = ConsoleDimens.touchTarget,
) {
    Box(
        modifier
            .size(size)
            .clickable(
                interactionSource = remember { MutableInteractionSource() },
                indication = ripple(bounded = false, radius = size / 2),
                role = Role.Button,
                onClick = onClick,
            ),
        contentAlignment = Alignment.Center,
    ) {
        Icon(icon, contentDescription, tint = tint, modifier = Modifier.size(22.dp))
    }
}

// ---------------------------------------------------------------------------
// Tabs, section headers
// ---------------------------------------------------------------------------

/** Mono uppercase tabs with a 2 dp accent underline (FreeNetRadio browse). Scrolls if it does not fit. */
@Composable
fun MonoTabs(
    tabs: List<String>,
    selected: Int,
    onSelect: (Int) -> Unit,
    modifier: Modifier = Modifier,
) {
    val c = Console.colors
    Row(
        modifier
            .fillMaxWidth()
            .bottomHairline(c.divider)
            .horizontalScroll(rememberScrollState())
            .padding(horizontal = 16.dp),
        horizontalArrangement = Arrangement.spacedBy(18.dp),
    ) {
        tabs.forEachIndexed { i, label ->
            val on = i == selected
            Text(
                label.uppercase(),
                style = Console.type.tab,
                color = if (on) c.accent else c.textTertiary,
                modifier = Modifier
                    .selectable(selected = on, role = Role.Tab, onClick = { onSelect(i) })
                    .drawBehind {
                        if (on) drawRect(c.accent, topLeft = Offset(0f, size.height - 2.dp.toPx()))
                    }
                    .padding(top = 12.dp, bottom = 12.dp),
            )
        }
    }
}

/** UPCOMING / NOTIFICATIONS ... with an optional text action on the right (e.g. CLEAR). */
@Composable
fun SectionHeader(
    text: String,
    modifier: Modifier = Modifier,
    actionLabel: String? = null,
    onAction: (() -> Unit)? = null,
) {
    Row(
        modifier
            .fillMaxWidth()
            .padding(start = 16.dp, end = 16.dp, top = ConsoleDimens.sectionHeaderTop, bottom = ConsoleDimens.sectionHeaderBottom),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Text(text.uppercase(), style = Console.type.label, color = Console.colors.textTertiary, modifier = Modifier.weight(1f))
        if (actionLabel != null && onAction != null) {
            Text(
                actionLabel.uppercase(),
                style = Console.type.label,
                color = Console.colors.accent,
                modifier = Modifier
                    .clickable(role = Role.Button, onClick = onAction)
                    .padding(vertical = 6.dp),
            )
        }
    }
}

// ---------------------------------------------------------------------------
// Buttons
// ---------------------------------------------------------------------------

/** The ONE primary action of a screen (Pause, Acknowledge). Accent fill, 6 dp corners, never pill-shaped. */
@Composable
fun PrimaryButton(
    text: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    icon: ImageVector? = null,
) {
    val c = Console.colors
    Row(
        modifier
            .height(ConsoleDimens.primaryButtonHeight)
            .clip(ConsoleShapes.large)
            .background(c.accent)
            .clickable(role = Role.Button, onClick = onClick)
            .padding(horizontal = 18.dp),
        horizontalArrangement = Arrangement.spacedBy(10.dp, Alignment.CenterHorizontally),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        if (icon != null) Icon(icon, null, tint = c.onAccent, modifier = Modifier.size(20.dp))
        Text(text, style = Console.type.button, color = c.onAccent)
    }
}

/** "Save" at the end of an edit screen's top bar. */
@Composable
fun SmallPrimaryButton(text: String, onClick: () -> Unit, modifier: Modifier = Modifier) {
    val c = Console.colors
    Box(
        modifier
            .padding(end = 6.dp)
            .height(ConsoleDimens.smallButtonHeight)
            .clip(ConsoleShapes.medium)
            .background(c.accent)
            .clickable(role = Role.Button, onClick = onClick)
            .padding(horizontal = 16.dp),
        contentAlignment = Alignment.Center,
    ) {
        Text(text, style = Console.type.buttonSmall, color = c.onAccent)
    }
}

/** Square 56 dp secondary action next to a [PrimaryButton] (favourite, sleep timer, EQ). */
@Composable
fun GhostIconButton(
    icon: ImageVector,
    contentDescription: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    tint: Color = Console.colors.icon,
) {
    val c = Console.colors
    Box(
        modifier
            .size(ConsoleDimens.primaryButtonHeight)
            .clip(ConsoleShapes.large)
            .background(c.surface1)
            .border(1.dp, c.border, ConsoleShapes.large)
            .clickable(role = Role.Button, onClick = onClick),
        contentAlignment = Alignment.Center,
    ) {
        Icon(icon, contentDescription, tint = tint, modifier = Modifier.size(22.dp))
    }
}

/** Extended FAB: "+ New". Bottom-end, 16 dp from the edges. Only on list screens. */
@Composable
fun ConsoleFab(text: String, icon: ImageVector, onClick: () -> Unit, modifier: Modifier = Modifier) {
    val c = Console.colors
    Row(
        modifier
            .height(ConsoleDimens.fabHeight)
            .clip(ConsoleShapes.large)
            .background(c.accent)
            .clickable(role = Role.Button, onClick = onClick)
            .padding(start = 14.dp, end = 18.dp),
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Icon(icon, null, tint = c.onAccent, modifier = Modifier.size(20.dp))
        Text(text, style = Console.type.button, color = c.onAccent)
    }
}

// ---------------------------------------------------------------------------
// Tags, chips
// ---------------------------------------------------------------------------

enum class TagKind { Outline, Accent, Ok }

/** Small mono uppercase tag: LIVE, WEEKLY · THU, DELIVERED, unread count. */
@Composable
fun Tag(text: String, kind: TagKind = TagKind.Outline, modifier: Modifier = Modifier) {
    val c = Console.colors
    val base = modifier.clip(ConsoleShapes.tag)
    val styled = when (kind) {
        TagKind.Outline -> base.border(1.dp, c.borderStrong, ConsoleShapes.tag)
        TagKind.Ok -> base.border(1.dp, c.okBorder, ConsoleShapes.tag)
        TagKind.Accent -> base.background(c.accent)
    }
    val color = when (kind) {
        TagKind.Outline -> c.icon
        TagKind.Ok -> c.ok
        TagKind.Accent -> c.onAccent
    }
    Text(text.uppercase(), style = Console.type.tag, color = color, modifier = styled.padding(horizontal = 5.dp, vertical = 1.dp))
}

/** ntrecv priorities. */
enum class Priority(val label: String) { Urgent("URG"), High("HIGH"), Default("DEF"), Low("LOW"), Min("MIN") }

/** Fixed-width priority label, in its own column at the start of a message row. */
@Composable
fun PriorityTag(priority: Priority, modifier: Modifier = Modifier) {
    val c = Console.colors
    val box = modifier.width(40.dp).clip(ConsoleShapes.tag)
    val (m, color) = when (priority) {
        Priority.Urgent -> box.background(c.urgentContainer) to c.onUrgent
        Priority.High -> box.border(1.dp, c.high, ConsoleShapes.tag) to c.high
        Priority.Default -> box.border(1.dp, c.borderStrong, ConsoleShapes.tag) to c.textSecondary
        Priority.Low, Priority.Min -> box to c.textTertiary
    }
    Text(
        priority.label,
        style = Console.type.tag,
        color = color,
        textAlign = TextAlign.Center,
        modifier = m
            .padding(vertical = 2.dp)
            .semantics { contentDescription = "Priority ${priority.name}" },
    )
}

/** Filter chip (unacked, server, topic). Selected = accent text and border. */
@Composable
fun FilterChip(
    text: String,
    selected: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    trailingIcon: ImageVector? = null,
) {
    val c = Console.colors
    Row(
        modifier
            .height(30.dp)
            .clip(ConsoleShapes.small)
            .border(1.dp, if (selected) c.accent else c.border, ConsoleShapes.small)
            .selectable(selected = selected, role = Role.Checkbox, onClick = onClick)
            .padding(horizontal = 10.dp),
        horizontalArrangement = Arrangement.spacedBy(6.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Text(text, style = Console.type.chip, color = if (selected) c.accent else c.icon)
        if (trailingIcon != null) Icon(trailingIcon, null, tint = c.icon, modifier = Modifier.size(14.dp))
    }
}

// ---------------------------------------------------------------------------
// Selection controls
// ---------------------------------------------------------------------------

/** Square-ish switch (40 x 22, 4 dp corners). Prefer [SettingSwitchRow], which makes the whole row the target. */
@Composable
fun ConsoleSwitch(checked: Boolean, modifier: Modifier = Modifier) {
    val c = Console.colors
    val x by animateDpAsState(if (checked) 21.dp else 3.dp, label = "switchThumb")
    Box(
        modifier
            .size(width = 40.dp, height = 22.dp)
            .clip(ConsoleShapes.small)
            .background(if (checked) c.accent else c.switchTrackOff),
    ) {
        Box(
            Modifier
                .offset(x = x, y = 3.dp)
                .size(16.dp)
                .clip(ConsoleShapes.tag)
                .background(if (checked) c.onAccent else c.switchThumbOff),
        )
    }
}

/** Once / Daily / Weekly / Monthly / Yearly. Selected segment: raised surface + accent text. */
@Composable
fun SegmentedPicker(
    options: List<String>,
    selected: Int,
    onSelect: (Int) -> Unit,
    modifier: Modifier = Modifier,
) {
    val c = Console.colors
    Row(
        modifier
            .fillMaxWidth()
            .clip(ConsoleShapes.large)
            .background(c.surface1)
            .padding(4.dp),
        horizontalArrangement = Arrangement.spacedBy(4.dp),
    ) {
        options.forEachIndexed { i, label ->
            val on = i == selected
            Box(
                Modifier
                    .weight(1f)
                    .height(40.dp)
                    .clip(ConsoleShapes.small)
                    .background(if (on) c.surface3 else Color.Transparent)
                    .selectable(selected = on, role = Role.RadioButton, onClick = { onSelect(i) }),
                contentAlignment = Alignment.Center,
            ) {
                Text(label, style = Console.type.segment, color = if (on) c.accent else c.textSecondary, maxLines = 1)
            }
        }
    }
}

/** Mo..Su toggles for weekly repeats. [labels] come from the locale (first day of week too). */
@Composable
fun DayOfWeekPicker(
    labels: List<String>,
    selected: Set<Int>,
    onToggle: (Int) -> Unit,
    modifier: Modifier = Modifier,
    contentDescriptions: List<String> = labels,
) {
    val c = Console.colors
    Row(modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(4.dp)) {
        labels.forEachIndexed { i, label ->
            val on = i in selected
            Box(
                Modifier
                    .weight(1f)
                    .height(40.dp)
                    .clip(ConsoleShapes.small)
                    .then(if (on) Modifier.background(c.accent) else Modifier.border(1.dp, c.border, ConsoleShapes.small))
                    .toggleable(value = on, role = Role.Checkbox, onValueChange = { onToggle(i) })
                    .semantics { contentDescription = contentDescriptions[i] },
                contentAlignment = Alignment.Center,
            ) {
                Text(label, style = Console.type.chip, color = if (on) c.onAccent else c.textSecondary)
            }
        }
    }
}

// ---------------------------------------------------------------------------
// Settings
// ---------------------------------------------------------------------------

/** Title on the left, current value (mono) on the right. Opens a sub-screen or a simple picker. */
@Composable
fun SettingRow(
    title: String,
    value: String?,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val c = Console.colors
    Row(
        modifier
            .fillMaxWidth()
            .heightIn(min = ConsoleDimens.rowMinHeight)
            .bottomHairline(c.dividerRow)
            .clickable(onClick = onClick)
            .padding(horizontal = 16.dp, vertical = 12.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        Text(title, style = Console.type.body, color = c.text, modifier = Modifier.weight(1f))
        if (value != null) Text(value, style = Console.type.dataValue, color = c.textSecondary, textAlign = TextAlign.End)
    }
}

/** On/off setting. The whole row toggles. */
@Composable
fun SettingSwitchRow(
    title: String,
    checked: Boolean,
    onCheckedChange: (Boolean) -> Unit,
    modifier: Modifier = Modifier,
) {
    val c = Console.colors
    Row(
        modifier
            .fillMaxWidth()
            .heightIn(min = ConsoleDimens.rowMinHeight)
            .bottomHairline(c.dividerRow)
            .toggleable(value = checked, role = Role.Switch, onValueChange = onCheckedChange)
            .padding(horizontal = 16.dp, vertical = 12.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        Text(title, style = Console.type.body, color = c.text, modifier = Modifier.weight(1f))
        ConsoleSwitch(checked)
    }
}

/** Top-of-settings banner for a problem the user should fix (battery / app-hibernation settings). */
@Composable
fun WarningBanner(
    text: String,
    icon: ImageVector,
    actionLabel: String,
    onAction: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val c = Console.colors
    Row(
        modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 6.dp)
            .clip(ConsoleShapes.large)
            .background(c.warnContainer)
            .border(1.dp, c.warnBorder, ConsoleShapes.large)
            .padding(12.dp),
        horizontalArrangement = Arrangement.spacedBy(10.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Icon(icon, null, tint = c.warnIcon, modifier = Modifier.size(20.dp))
        Text(text, style = Console.type.supporting, color = c.onWarn, modifier = Modifier.weight(1f))
        Box(
            Modifier
                .height(32.dp)
                .clip(ConsoleShapes.small)
                .background(c.accent)
                .clickable(role = Role.Button, onClick = onAction)
                .padding(horizontal = 14.dp),
            contentAlignment = Alignment.Center,
        ) {
            Text(actionLabel, style = Console.type.buttonSmall, color = c.onAccent)
        }
    }
}

// ---------------------------------------------------------------------------
// Forms
// ---------------------------------------------------------------------------

/** TO / MESSAGE / STARTS ... above a field. */
@Composable
fun FieldLabel(text: String, modifier: Modifier = Modifier) {
    Text(text.uppercase(), style = Console.type.label, color = Console.colors.textTertiary, modifier = modifier.padding(bottom = 6.dp))
}

/**
 * Filled box field: surface1 background, 1 dp divider-colour border, 5 dp corners. No floating label -
 * put a [FieldLabel] above it. Use [mono] = true for phone numbers and other data.
 */
@Composable
fun ConsoleTextField(
    value: String,
    onValueChange: (String) -> Unit,
    modifier: Modifier = Modifier,
    mono: Boolean = false,
    singleLine: Boolean = true,
    minLines: Int = 1,
    trailing: (@Composable () -> Unit)? = null,
) {
    val c = Console.colors
    val style = (if (mono) Console.type.data.copy(fontWeight = Console.type.body.fontWeight) else Console.type.body)
        .copy(color = c.text)
    BasicTextField(
        value = value,
        onValueChange = onValueChange,
        textStyle = style,
        singleLine = singleLine,
        minLines = minLines,
        cursorBrush = SolidColor(c.accent),
        modifier = modifier.fillMaxWidth(),
        decorationBox = { inner ->
            Row(
                Modifier
                    .defaultMinSize(minHeight = ConsoleDimens.fieldMinHeight)
                    .clip(ConsoleShapes.medium)
                    .background(c.surface1)
                    .border(1.dp, c.divider, ConsoleShapes.medium)
                    .padding(start = 12.dp, end = if (trailing != null) 0.dp else 12.dp,
                        top = if (singleLine) 0.dp else 12.dp, bottom = if (singleLine) 0.dp else 12.dp),
                verticalAlignment = if (singleLine) Alignment.CenterVertically else Alignment.Top,
            ) {
                Box(Modifier.weight(1f)) { inner() }
                trailing?.invoke()
            }
        },
    )
}

/** Tappable field that opens a picker (date, time). Value in mono. */
@Composable
fun PickerField(
    value: String,
    icon: ImageVector,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val c = Console.colors
    Row(
        modifier
            .heightIn(min = ConsoleDimens.fieldMinHeight)
            .clip(ConsoleShapes.medium)
            .background(c.surface1)
            .border(1.dp, c.divider, ConsoleShapes.medium)
            .clickable(role = Role.Button, onClick = onClick)
            .padding(horizontal = 12.dp),
        horizontalArrangement = Arrangement.spacedBy(10.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Icon(icon, null, tint = c.textSecondary, modifier = Modifier.size(20.dp))
        Text(value, style = Console.type.data.copy(fontWeight = Console.type.body.fontWeight), color = c.text)
    }
}

// ---------------------------------------------------------------------------
// Data display
// ---------------------------------------------------------------------------

/**
 * One line of a [KeyValueTable]. A row with [onClick] is a link: its value is drawn in the accent,
 * the whole row is the click target, and it is the only use of the accent in this table.
 */
@Immutable
data class KeyValueRow(val key: String, val value: String, val onClick: (() -> Unit)? = null)

/**
 * Key-value block (stream info, message details): KEY in mono uppercase, value in mono. The accent
 * marks a link value and nothing else, so it must never be used to highlight a plain value.
 */
@Composable
fun KeyValueTable(
    rows: List<KeyValueRow>,
    modifier: Modifier = Modifier,
) {
    val c = Console.colors
    Column(
        modifier
            .fillMaxWidth()
            .drawBehind { drawLine(c.divider, Offset(0f, 0f), Offset(size.width, 0f), 1f) }
            .padding(vertical = 16.dp),
        verticalArrangement = Arrangement.spacedBy(10.dp),
    ) {
        rows.forEach { row ->
            val onClick = row.onClick
            if (onClick == null) {
                Row {
                    KeyValueKey(row.key)
                    Text(row.value, style = Console.type.dataValue, color = c.text)
                }
            } else {
                Row(
                    Modifier
                        .fillMaxWidth()
                        .heightIn(min = ConsoleDimens.touchTarget)
                        .clickable(onClick = onClick),
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    KeyValueKey(row.key)
                    // The link lives in the semantics only: a visible LinkAnnotation would add a
                    // glyph-sized click target inside the row.
                    val link = buildAnnotatedString {
                        withLink(LinkAnnotation.Clickable(tag = "link") { onClick() }) { append(row.value) }
                    }
                    Text(
                        row.value,
                        style = Console.type.dataValue,
                        color = c.accent,
                        modifier = Modifier.clearAndSetSemantics { text = link },
                    )
                }
            }
        }
    }
}

@Composable
private fun KeyValueKey(key: String) {
    Text(
        key.uppercase(),
        style = Console.type.dataSmall.copy(letterSpacing = Console.type.label.letterSpacing),
        color = Console.colors.textTertiary,
        modifier = Modifier.width(110.dp),
    )
}

/** Station logo placeholder / initials tile. [active] = currently playing. Real logos go in the same 38 dp box. */
@Composable
fun InitialsTile(initials: String, modifier: Modifier = Modifier, active: Boolean = false, size: Dp = ConsoleDimens.tileSize) {
    val c = Console.colors
    Box(
        modifier
            .size(size)
            .clip(ConsoleShapes.small)
            .background(if (active) c.accent else c.surface2),
        contentAlignment = Alignment.Center,
    ) {
        Text(initials, style = Console.type.dataValue.copy(fontWeight = Console.type.data.fontWeight),
            color = if (active) c.onAccent else c.icon)
    }
}

/** Standard padding for screen content below the top bar. */
val ScreenPadding = PaddingValues(horizontal = 16.dp, vertical = 8.dp)
