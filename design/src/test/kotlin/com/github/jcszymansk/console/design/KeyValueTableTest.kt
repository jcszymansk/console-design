package com.github.jcszymansk.console.design

import androidx.compose.ui.semantics.SemanticsProperties
import androidx.compose.ui.test.assertHasNoClickAction
import androidx.compose.ui.test.assertHeightIsAtLeast
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.compose.ui.text.AnnotatedString
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config
import org.robolectric.annotation.GraphicsMode

/** Behaviour of a [KeyValueTable] row that has an `onClick`: a click target and a link for accessibility. */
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

    @Test fun linkRowIsAtLeastTouchTargetTall() {
        setTable()

        composeRule.onNodeWithText("arrow.nl").assertHeightIsAtLeast(ConsoleDimens.touchTarget)
    }

    @Test fun linkRowExposesValueAsLink() {
        setTable()

        // The merged row also carries the key text, so pick the value out of the list.
        val texts = composeRule.onNodeWithText("arrow.nl").fetchSemanticsNode().config[SemanticsProperties.Text]
        val value: AnnotatedString = texts.first { it.text == "arrow.nl" }

        assertEquals("arrow.nl", value.text)
        assertTrue("link annotation", value.getLinkAnnotations(0, value.length).isNotEmpty())
    }
}
