package com.example.notes

import androidx.compose.ui.test.assertCountEquals
import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.assertIsOff
import androidx.compose.ui.test.assertIsOn
import androidx.compose.ui.test.filter
import androidx.compose.ui.test.isOff
import androidx.compose.ui.test.isOn
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import androidx.compose.ui.test.onAllNodesWithTag
import androidx.compose.ui.test.onAllNodesWithText
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.compose.ui.test.performTextInput
import androidx.compose.ui.test.performTextReplacement
import androidx.test.ext.junit.runners.AndroidJUnit4
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class NotesAppUITest {

    @get:Rule
    val composeRule = createAndroidComposeRule<MainActivity>()

    @Test
    fun testAddNewNoteUI() {
        composeRule.onNodeWithTag("add_note_fab").performClick()
        composeRule.onNodeWithTag("dialog_title_field").performTextInput("UI Test Note")
        composeRule.onNodeWithTag("dialog_content_field").performTextInput("Hello from test")
        composeRule.onNodeWithTag("dialog_save_button").performClick()

        composeRule.onNodeWithText("UI Test Note").assertIsDisplayed()

        composeRule.onNodeWithText("UI Test Note").performClick()
        composeRule.onNodeWithTag("dialog_delete_button").performClick()
    }

    @Test
    fun testEditNoteUI() {
        composeRule.onNodeWithTag("add_note_fab").performClick()
        composeRule.onNodeWithTag("dialog_title_field").performTextInput("Before")
        composeRule.onNodeWithTag("dialog_content_field").performTextInput("xxx")
        composeRule.onNodeWithTag("dialog_save_button").performClick()

        composeRule.onNodeWithText("Before").performClick()
        composeRule.onNodeWithTag("dialog_title_field").performTextReplacement("Before Edited")
        composeRule.onNodeWithTag("dialog_save_button").performClick()

        composeRule.waitUntil(timeoutMillis = 5000) {
            composeRule.onAllNodesWithText("Before Edited").fetchSemanticsNodes().isNotEmpty()
        }
        composeRule.onNodeWithText("Before Edited").assertIsDisplayed()

        composeRule.onNodeWithText("Before Edited").performClick()
        composeRule.onNodeWithTag("dialog_delete_button").performClick()
    }

    @Test
    fun testDeleteNoteUI() {
        composeRule.onNodeWithTag("add_note_fab").performClick()
        composeRule.onNodeWithTag("dialog_title_field").performTextInput("ToDelete")
        composeRule.onNodeWithTag("dialog_content_field").performTextInput("gone soon")
        composeRule.onNodeWithTag("dialog_save_button").performClick()

        composeRule.onNodeWithText("ToDelete").performClick()
        composeRule.onNodeWithTag("dialog_delete_button").performClick()

        composeRule.onAllNodesWithText("ToDelete").assertCountEquals(0)
    }

    @Test
    fun testToggleDarkMode() {
        composeRule.onNodeWithTag("dark_mode_switch").assertIsOff()

        composeRule.onNodeWithTag("dark_mode_switch").performClick()
        composeRule.waitUntil(timeoutMillis = 5000) {
            composeRule.onAllNodesWithTag("dark_mode_switch")
                .filter(isOn())
                .fetchSemanticsNodes()
                .isNotEmpty()
        }
        composeRule.onNodeWithTag("dark_mode_switch").assertIsOn()

        composeRule.onNodeWithTag("dark_mode_switch").performClick()
        composeRule.waitUntil(timeoutMillis = 5000) {
            composeRule.onAllNodesWithTag("dark_mode_switch")
                .filter(isOff())
                .fetchSemanticsNodes()
                .isNotEmpty()
        }
        composeRule.onNodeWithTag("dark_mode_switch").assertIsOff()
    }
}
