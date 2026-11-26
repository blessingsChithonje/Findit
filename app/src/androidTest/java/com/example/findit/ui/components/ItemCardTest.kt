package com.example.findit.ui.components

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithText
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.example.findit.data.local.entity.ItemEntity
import com.example.findit.model.Category
import com.example.findit.model.ItemLocation
import com.example.findit.model.ItemStatus
import com.example.findit.model.ItemType
import com.example.findit.ui.theme.FindItTheme
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class ItemCardTest {

    @get:Rule
    val composeTestRule = createComposeRule()

    @Test
    fun itemCard_rendersTitleCategoryLocationAndBadge() {
        val testItem = ItemEntity(
            id = 2001L,
            title = "UNIMA Student ID Card",
            description = "Found near UNIMA Library entrance",
            category = Category.ID_CARDS,
            location = ItemLocation.LIBRARY,
            date = "2025-02-20",
            itemType = ItemType.FOUND,
            status = ItemStatus.FOUND,
            reporterName = "Blessings Chithonje",
            reporterContact = "+265 992869863"
        )

        composeTestRule.setContent {
            FindItTheme {
                ItemCard(
                    item = testItem,
                    onClick = {}
                )
            }
        }

        composeTestRule.onNodeWithText("UNIMA Student ID Card", substring = true).assertIsDisplayed()
        composeTestRule.onNodeWithText("Found near UNIMA Library entrance", substring = true).assertIsDisplayed()
        composeTestRule.onNodeWithText("ID / Cards", substring = true).assertIsDisplayed()
        composeTestRule.onNodeWithText("UNIMA Library", substring = true).assertIsDisplayed()
        composeTestRule.onNodeWithText("FOUND ITEM", substring = true).assertIsDisplayed()
        composeTestRule.onNodeWithText("Blessings Chithonje", substring = true).assertIsDisplayed()
    }
}
