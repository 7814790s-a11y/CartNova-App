package com.example.e_commerce

import androidx.compose.ui.test.*
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import com.example.e_commerce.MainActivity
import org.junit.Rule
import org.junit.Test

class EcommerceUITest {

    @get:Rule
    val composeTestRule = createAndroidComposeRule<MainActivity>()

    // 1. Test if the app title is displayed
    @Test
    fun app_title_isDisplayed() {
        composeTestRule.onNodeWithText("CartNova").assertIsDisplayed()
    }

    // 2. Test if the Hero Banner is displayed on startup
    @Test
    fun heroBanner_isDisplayed() {
        composeTestRule.onNodeWithText("Summer Sale").assertIsDisplayed()
    }

    // 3. Test if product list is scrollable
    @Test
    fun productList_isScrollable() {
        // Use performScrollToNode to find the item automatically
        composeTestRule.onNodeWithTag("product_grid")
            .performScrollToNode(hasText("Scented Candle", substring = true))
        
        // Verify we found it
        composeTestRule.onNodeWithText("Scented Candle", substring = true).assertIsDisplayed()
    }

    // 4. Test clicking a product opens details
    @Test
    fun clickingProduct_opensDetails() {
        composeTestRule.onNodeWithText("Wireless Headphones").performClick()
        composeTestRule.onNodeWithText("Add to Cart").assertIsDisplayed()
    }

    // 5. Test search icon exists and is clickable
    @Test
    fun searchIcon_isClickable() {
        composeTestRule.onNodeWithContentDescription("Search").performClick()
        composeTestRule.onNodeWithText("Search products...").assertIsDisplayed()
    }

    // 6. Test filtering logic in UI
    @Test
    fun search_filtersProducts() {
        composeTestRule.onNodeWithContentDescription("Search").performClick()
        composeTestRule.onNodeWithText("Search products...").performTextInput("Laptop")
        composeTestRule.onNodeWithText("Laptop Pro 14").assertIsDisplayed()
        composeTestRule.onNodeWithText("Wireless Headphones").assertDoesNotExist()
    }

    // 7. Test adding to cart button exists
    @Test
    fun addToCart_button_existsInDetails() {
        composeTestRule.onNodeWithText("Smart Watch").performClick()
        composeTestRule.onNodeWithText("Add to Cart").assertHasClickAction()
    }

    // 8. Test if the "Featured Products" section is visible
    @Test
    fun featuredSection_isVisible() {
        composeTestRule.onNodeWithText("Featured Products").assertIsDisplayed()
    }

    // 9. Test "No products found" state
    @Test
    fun search_noResults_showsMessage() {
        composeTestRule.onNodeWithContentDescription("Search").performClick()
        composeTestRule.onNodeWithText("Search products...").performTextInput("UnknownItem123")
        composeTestRule.onNodeWithText("No products found").assertIsDisplayed()
    }

    // 10. Test clearing search restores the original view
    @Test
    fun clearingSearch_restoresList() {
        composeTestRule.onNodeWithContentDescription("Search").performClick()
        composeTestRule.onNodeWithText("Search products...").performTextInput("Laptop")
        composeTestRule.onNodeWithContentDescription("Close Search").performClick()
        composeTestRule.onNodeWithText("CartNova").assertIsDisplayed()
        composeTestRule.onNodeWithText("Summer Sale").assertIsDisplayed()
    }
}
