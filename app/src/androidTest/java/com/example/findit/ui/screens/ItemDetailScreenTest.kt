package com.example.findit.ui.screens

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithText
import androidx.room.Room
import androidx.test.ext.junit.runners.AndroidJUnit4
import androidx.test.platform.app.InstrumentationRegistry
import com.example.findit.data.local.AppDatabase
import com.example.findit.data.local.entity.ItemEntity
import com.example.findit.data.local.entity.UserEntity
import com.example.findit.data.repository.FindItRepository
import com.example.findit.model.Category
import com.example.findit.model.ItemLocation
import com.example.findit.model.ItemStatus
import com.example.findit.model.ItemType
import com.example.findit.ui.theme.FindItTheme
import com.example.findit.ui.viewmodel.ItemViewModel
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class ItemDetailScreenTest {

    @get:Rule
    val composeTestRule = createComposeRule()

    @Test
    fun itemDetailScreen_displaysItemDetailsAndCallButton() {
        val context = InstrumentationRegistry.getInstrumentation().targetContext
        val database = Room.inMemoryDatabaseBuilder(context, AppDatabase::class.java).build()
        val repository = FindItRepository(database.itemDao(), database.userDao(), context)
        val viewModel = ItemViewModel(repository)

        val testItem = ItemEntity(
            id = 3001L,
            title = "Dell Laptop Charger",
            description = "Lost in Mwambo LT during 10 AM class",
            category = Category.ELECTRONICS,
            location = ItemLocation.MWAMBO_LT,
            date = "2025-02-21",
            itemType = ItemType.LOST,
            status = ItemStatus.LOST,
            reporterName = "Blessings Chithonje",
            reporterContact = "+265 992869863",
            reporterEmail = "bed-com-28-21@unima.ac.mw"
        )

        val testUser = UserEntity(
            id = 1L,
            name = "Blessings Chithonje",
            email = "bed-com-28-21@unima.ac.mw",
            phone = "+265 992869863",
            passwordHash = "password123"
        )

        composeTestRule.setContent {
            FindItTheme {
                ItemDetailScreen(
                    item = testItem,
                    currentUser = testUser,
                    viewModel = viewModel,
                    onBackClick = {}
                )
            }
        }

        composeTestRule.onNodeWithText("Dell Laptop Charger", substring = true).assertIsDisplayed()
        composeTestRule.onNodeWithText("Mwambo Lecture Theatre", substring = true).assertIsDisplayed()
        composeTestRule.onNodeWithText("Phones & Electronics", substring = true).assertIsDisplayed()
        composeTestRule.onNodeWithText("Call", substring = true).assertIsDisplayed()
    }
}
