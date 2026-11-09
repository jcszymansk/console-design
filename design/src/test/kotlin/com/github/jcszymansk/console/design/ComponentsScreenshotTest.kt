package com.github.jcszymansk.console.design

import androidx.compose.runtime.Composable
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onRoot
import com.github.takahirom.roborazzi.captureRoboImage
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config
import org.robolectric.annotation.GraphicsMode

private const val OUTPUT_DIR = "build/outputs/roborazzi"

/**
 * Renders each component preview to its own PNG under `design/build/outputs/roborazzi/`. The
 * previews show every component and its states. There are no baselines, so no test compares pixels.
 */
@RunWith(RobolectricTestRunner::class)
@GraphicsMode(GraphicsMode.Mode.NATIVE)
@Config(qualifiers = "w360dp-h800dp-xhdpi")
class ComponentsScreenshotTest {
    @get:Rule val composeRule = createComposeRule()

    @Test fun barsDark() = capture("bars_dark") { BarsDark() }

    @Test fun barsLight() = capture("bars_light") { BarsLight() }

    @Test fun buttonsDark() = capture("buttons_dark") { ButtonsDark() }

    @Test fun buttonsLight() = capture("buttons_light") { ButtonsLight() }

    @Test fun tagsDark() = capture("tags_dark") { TagsDark() }

    @Test fun tagsLight() = capture("tags_light") { TagsLight() }

    @Test fun controlsDark() = capture("controls_dark") { ControlsDark() }

    @Test fun controlsLight() = capture("controls_light") { ControlsLight() }

    @Test fun settingsRowsDark() = capture("settings_rows_dark") { SettingsRowsDark() }

    @Test fun settingsRowsLight() = capture("settings_rows_light") { SettingsRowsLight() }

    @Test fun fieldsDark() = capture("fields_dark") { FieldsDark() }

    @Test fun fieldsLight() = capture("fields_light") { FieldsLight() }

    @Test fun dataDark() = capture("data_dark") { DataDark() }

    @Test fun dataLight() = capture("data_light") { DataLight() }

    private fun capture(name: String, content: @Composable () -> Unit) {
        composeRule.setContent(content)
        composeRule.onRoot().captureRoboImage("$OUTPUT_DIR/components_$name.png")
    }
}
