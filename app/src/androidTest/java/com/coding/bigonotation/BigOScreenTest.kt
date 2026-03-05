package com.coding.bigonotation

import androidx.activity.ComponentActivity
import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import androidx.compose.ui.test.onNodeWithText
import com.coding.bigonotation.ui.BigOScreen
import org.junit.Rule
import org.junit.Test

class BigOScreenTest {

    @get:Rule
    val composeRule = createAndroidComposeRule<ComponentActivity>()

    @Test
    fun bigOScreen_displaysAllComplexityLabels() {
        composeRule.setContent {
            BigOScreen()
        }

        composeRule.onNodeWithText("O(1)").assertIsDisplayed()
        composeRule.onNodeWithText("O(log n)").assertIsDisplayed()
        composeRule.onNodeWithText("O(n)").assertIsDisplayed()
        composeRule.onNodeWithText("O(n log n)").assertIsDisplayed()
        composeRule.onNodeWithText("O(n^2)").assertIsDisplayed()
    }
}

