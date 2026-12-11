package com.example.cse226

import Unit_6.ShoppingCartScreen
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner

@RunWith(RobolectricTestRunner::class)
class ShoppingCartTest {

    @get:Rule
    val composeTestRule = createComposeRule()

    @Test
    fun testAddToCartButton() {
        composeTestRule.setContent {
            ShoppingCartScreen()
        }

        composeTestRule
            .onNodeWithText("Cart Amount: ₹0")
            .assertExists()

        composeTestRule
            .onNodeWithText("Add to Cart")
            .performClick()

        composeTestRule
            .onNodeWithText("Cart Amount: ₹500")
            .assertExists()
    }
}