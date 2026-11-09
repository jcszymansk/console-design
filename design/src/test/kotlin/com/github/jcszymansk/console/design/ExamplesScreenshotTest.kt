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
 * Renders each example preview to a PNG under `design/build/outputs/roborazzi/`, for comparison
 * with `design-reference/png/`. There are no baselines yet, so no test compares pixels.
 */
@RunWith(RobolectricTestRunner::class)
@GraphicsMode(GraphicsMode.Mode.NATIVE)
@Config(qualifiers = "w360dp-h800dp-xhdpi")
class ExamplesScreenshotTest {
    @get:Rule val composeRule = createComposeRule()

    @Test fun settingsDark() = capture("settings_dark") { SettingsDark() }

    @Test fun settingsLight() = capture("settings_light") { SettingsLight() }

    @Test fun messagesDark() = capture("messages_dark") { MessagesDark() }

    @Test fun messagesLight() = capture("messages_light") { MessagesLight() }

    @Test fun editDark() = capture("edit_dark") { EditDark() }

    @Test fun editLight() = capture("edit_light") { EditLight() }

    private fun capture(name: String, content: @Composable () -> Unit) {
        composeRule.setContent(content)
        composeRule.onRoot().captureRoboImage("$OUTPUT_DIR/examples_$name.png")
    }
}
