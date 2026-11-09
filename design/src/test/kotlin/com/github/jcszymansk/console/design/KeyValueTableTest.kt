package com.github.jcszymansk.console.design

import androidx.compose.ui.semantics.SemanticsActions
import androidx.compose.ui.test.assertHasNoClickAction
import androidx.compose.ui.test.assertTouchHeightIsEqualTo
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import org.junit.Assert.assertEquals
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config
import org.robolectric.annotation.GraphicsMode

/** Behaviour of a [KeyValueTable] row that has an `onClick`: a click target at row height with a labelled click action. */
@RunWith(RobolectricTestRunner::class)
@GraphicsMode(GraphicsMode.Mode.NATIVE)
@Config(qualifiers = "w360dp-h800dp-xhdpi")
class KeyValueTableTest {
    @get:Rule val composeRule = createComposeRule()

    private var clicks = 0

    private fun setTable() {
        composeRule.setContent {
            ConsoleTheme(darkTheme = true) {
                KeyValueTable(
                    rows = listOf(
                        KeyValueRow("Station", "KEXP"),
                        KeyValueRow("Web", "arrow.nl", onClick = { clicks++ }),
                    ),
                )
            }
        }
    }

    @Test fun linkRowClickInvokesOnClickOnce() {
        setTable()

        composeRule.onNodeWithText("arrow.nl").performClick()
        composeRule.waitForIdle()

        assertEquals("clicks", 1, clicks)
    }

    @Test fun plainRowHasNoClickAction() {
        setTable()

        composeRule.onNodeWithText("KEXP").assertHasNoClickAction()
    }

    @Test fun linkRowTouchHeightIsTouchTarget() {
        setTable()

        composeRule.onNodeWithText("arrow.nl").assertTouchHeightIsEqualTo(ConsoleDimens.touchTarget)
    }

    @Test fun linkRowHasPlainRowHeight() {
        setTable()

        // The plain row has no semantics node of its own, so its value text gives the row height.
        val linkHeight = composeRule.onNodeWithText("arrow.nl").fetchSemanticsNode().size.height
        val plainHeight = composeRule.onNodeWithText("KEXP").fetchSemanticsNode().size.height

        assertEquals("row height", plainHeight, linkHeight)
    }

    @Test fun linkRowClickActionIsLabelledOpenLink() {
        setTable()

        val action = composeRule.onNodeWithText("arrow.nl").fetchSemanticsNode().config[SemanticsActions.OnClick]

        assertEquals("Open link", action.label)
    }
}
