package com.example.findit.ui.screens

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithText
import androidx.room.Room
import androidx.test.ext.junit.runners.AndroidJUnit4
import androidx.test.platform.app.InstrumentationRegistry
import com.example.findit.data.local.AppDatabase
import com.example.findit.data.repository.FindItRepository
import com.example.findit.ui.theme.FindItTheme
import com.example.findit.ui.viewmodel.AuthViewModel
import com.example.findit.ui.viewmodel.ItemViewModel
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class ProfileScreenTest {

    @get:Rule
    val composeTestRule = createComposeRule()

    @Test
    fun profileScreen_rendersProfileHeaderAndMyPosts() {
        val context = InstrumentationRegistry.getInstrumentation().targetContext
        val database = Room.inMemoryDatabaseBuilder(context, AppDatabase::class.java).build()
        val repository = FindItRepository(database.itemDao(), database.userDao(), context)
        val authViewModel = AuthViewModel(repository)
        val itemViewModel = ItemViewModel(repository)

        composeTestRule.setContent {
            FindItTheme {
                ProfileScreen(
                    authViewModel = authViewModel,
                    itemViewModel = itemViewModel,
                    onBackClick = {},
                    onLoginClick = {},
                    onLogoutSuccess = {},
                    onItemClick = {}
                )
            }
        }

        composeTestRule.onNodeWithText("Profile & My Posts", substring = true).assertIsDisplayed()
    }
}
