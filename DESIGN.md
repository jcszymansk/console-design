# UI design rules ("Console" look)

FreeNetRadio, msgsched and ntrecv share this look. Keep them consistent.
If a rule here conflicts with a habit or a Material default, the rule wins.

Source of truth, in this order:
1. `design/` Kotlin package: `Color.kt`, `Type.kt`, `Theme.kt`, `Components.kt`. Use these. Do not restate colours, fonts or sizes in screens.
2. This file.
3. `design-reference/png/<app>-<screen>-<dark|light>.png` for layout. `design-reference/console-*.html` holds exact sizes in CSS if a PNG is ambiguous (1 CSS px = 1 dp).

## Theme
- Wrap the app in `ConsoleTheme { }`. It follows the system dark/light setting. Support both themes on every screen.
- **No dynamic colour** (no `dynamicDarkColorScheme` / `dynamicLightColorScheme`). The three apps must look the same.
- Read colours from `Console.colors.*` and text styles from `Console.type.*`. Never write `Color(0x...)` or `fontSize = ...sp` in screen code.
- The accent (blue) marks only: the selected tab/segment/day, the currently playing item, the single primary action, active switches, unread counts, links in key-value tables. Never use it for decoration, headers or icons at rest.
- Red (`urgentContainer`) and yellow (`high`) are for ntrecv priorities only. `warn*` is for the "Android may stop the app" banner only. `danger` is for destructive text actions.

## Type
- Archivo for interface text. JetBrains Mono for **data**: times, dates in lists, phone numbers, bitrates/codecs/country codes, server names, IDs, counters, key-value tables.
- Section headers, field labels, tabs and tags are mono and **uppercase**: `Console.type.label`, `.tab`, `.tag`.
- No emoji anywhere in the interface. Show message tags as plain text (e.g. `rotating_light`), not converted to emoji.

## Layout and structure
- Top bar (`ConsoleTopBar`): title on the left, actions as **icon buttons** on the right. Never text links like "Settings" or "Accounts" in the bar.
- Root screens have no back arrow. Sub-screens have a back arrow (or close ✕ for edit screens).
- **One primary action per screen.** It is a `PrimaryButton` (or `SmallPrimaryButton` "Save" in an edit screen's top bar, or `ConsoleFab` on a list). Other actions are icons in the top bar or `GhostIconButton`s.
- Buttons have 4–6 dp corners. **No pill-shaped buttons.** A primary button may fill the content width only when it is alone in its row.
- Lists: rows separated by 1 px `dividerRow` hairlines (`Modifier.bottomHairline`), no cards, no shadows, no elevation, no gradients.
- Grouping: mono uppercase `SectionHeader`s (UPCOMING, SENT, NOTIFICATIONS ...). Do not wrap groups in cards.
- Settings: `SettingRow` (title left, current value right in mono) and `SettingSwitchRow` (whole row toggles). Never a long list of two-line rows with explanatory paragraphs. Explanations go in a sub-screen or are cut.
- Do not use dialogs for settings, sleep timer, equalizer or source selection. Use a screen or a bottom sheet. Dialogs are only for confirming a destructive action.
- Forms: `FieldLabel` above a `ConsoleTextField` / `PickerField`. No M3 outlined fields with floating labels.
- Empty states: one short line of text plus the FAB. Do not repeat the FAB's action as a second button.
- Edge to edge: content draws under the system bars. `ConsoleTopBar` pads for the status bar. Lists pad for the navigation bar.

## Icons
- Outlined, thin stroke, 22 dp in 48 dp touch targets: `Icons.Outlined.*` / `Icons.AutoMirrored.Outlined.*` from `material-icons-extended`. Do not mix filled and outlined, except a filled heart for "is favourite".
- Every icon-only button has a `contentDescription`.

## Formats
- Times follow the system 12/24-hour setting (`DateFormat.is24HourFormat`). Never hard-code `h:mm a`.
- Dates in lists: "Today", "Thu 12 Nov". In detail tables: ISO-like `2026-11-08 13:18:02`.
- Phone numbers are formatted per locale and shown in mono.

## App specifics
**FreeNetRadio** (migrating from Views to Compose)
- Replace the navigation drawer with `MonoTabs`: FAV · POPULAR · NEW · COUNTRY · GENRE, plus search and overflow icons in the top bar.
- Station row: `InitialsTile` (real logo in the same 38 dp box when available), name, `CC · CODEC` meta in mono, bitrate right-aligned in mono, heart.
- Persistent mini player above the navigation bar: tile, name, `LIVE` tag + now-playing title, square pause button. Tapping it opens Now playing.
- Now playing: artwork, station, track; `PrimaryButton` Pause/Play with ghost buttons for favourite, sleep timer, EQ; `KeyValueTable` with country, stream, buffer, sleep, EQ, website.
- Settings, sleep timer, EQ: screens or bottom sheets, not dialogs.

**msgsched**
- List grouped by day (`SectionHeader` "TODAY · SUN 8 NOV"), time in mono left column, message (1 line), number in mono; repeats as `Tag` ("WEEKLY · THU"); sent items dimmed with a `DELIVERED` tag. FAB "+ New".
- Edit: close ✕, title, delete icon, Save. Fields TO, MESSAGE (counter "36/160 · 1 SMS"), STARTS (date + time `PickerField`s), REPEAT (`SegmentedPicker` + `DayOfWeekPicker` for weekly), then a mono "next … / then …" preview.

**ntrecv**
- Messages: count tag in the title, icons for servers, settings, overflow; filter chips (unacked, server, topic). Rows: fixed-width `PriorityTag`, topic and time in mono, title (semibold if unacknowledged), 2-line body.
- Message detail: back, topic as dimmed mono title, copy and delete icons; priority tag + time; title; full body; one `PrimaryButton` "Acknowledge"; `KeyValueTable` with server, sent, received, tags, ID.
- Settings: `WarningBanner` at the top when battery/hibernation settings will stop delivery, then NOTIFICATIONS / MESSAGES / DIAGNOSTICS sections.

## Definition of done for any UI change
1. Builds, and no hard-coded colours or text sizes in screen code.
2. Screenshot each changed screen in **both** themes (Compose screenshot test with Roborazzi/Paparazzi, or `adb exec-out screencap -p` on an emulator) and compare with the matching reference PNG. Fix differences in spacing, type, colour and structure before reporting done.
3. Text is legible (no grey-on-grey below 4.5:1), touch targets ≥ 48 dp, TalkBack labels on icon buttons.
