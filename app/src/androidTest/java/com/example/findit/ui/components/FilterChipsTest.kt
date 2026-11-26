package com.example.findit.ui.components

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithText
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.example.findit.model.Category
import com.example.findit.model.ItemLocation
import com.example.findit.ui.theme.FindItTheme
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class FilterChipsTest {

    @get:Rule
    val composeTestRule = createComposeRule()

    @Test
    fun filterChips_rendersAllCategoriesAndLocations() {
        composeTestRule.setContent {
            FindItTheme {
                FilterChips(
                    selectedCategory = Category.ALL,
                    onCategorySelected = {},
                    selectedLocation = ItemLocation.ALL,
                    onLocationSelected = {}
                )
            }
        }

        composeTestRule.onNodeWithText("All Categories", substring = true).assertIsDisplayed()
        composeTestRule.onNodeWithText("All Locations", substring = true).assertIsDisplayed()
    }
}
