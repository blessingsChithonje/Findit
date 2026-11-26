package com.example.findit.ui.screens

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithText
import androidx.room.Room
import androidx.test.ext.junit.runners.AndroidJUnit4
import androidx.test.platform.app.InstrumentationRegistry
import com.example.findit.data.local.AppDatabase
import com.example.findit.data.local.entity.UserEntity
import com.example.findit.data.repository.FindItRepository
import com.example.findit.ui.theme.FindItTheme
import com.example.findit.ui.viewmodel.ItemViewModel
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class HomeScreenTest {

    @get:Rule
    val composeTestRule = createComposeRule()

    @Test
    fun homeScreen_rendersTopBarSearchAndTabs() {
        val context = InstrumentationRegistry.getInstrumentation().targetContext
        val database = Room.inMemoryDatabaseBuilder(context, AppDatabase::class.java).build()
        val repository = FindItRepository(database.itemDao(), database.userDao(), context)
        val viewModel = ItemViewModel(repository)

        val testUser = UserEntity(
            name = "Blessings Chithonje",
            email = "bed-com-28-21@unima.ac.mw",
            phone = "+265 992869863",
            passwordHash = "password123",
            role = "Student"
        )

        composeTestRule.setContent {
            FindItTheme {
                HomeScreen(
                    currentUser = testUser,
                    viewModel = viewModel,
                    onMenuClick = {},
                    onProfileClick = {},
                    onItemClick = {},
                    onAddClick = {}
                )
            }
        }

        composeTestRule.onNodeWithText("FindIt UNIMA", substring = true).assertIsDisplayed()
        composeTestRule.onNodeWithText("Search lost & found items...", substring = true).assertIsDisplayed()
        composeTestRule.onNodeWithText("All Items", substring = true).assertIsDisplayed()
    }
}
