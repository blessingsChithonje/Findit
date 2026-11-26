package com.example.findit.ui.screens

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithText
import androidx.room.Room
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.example.findit.data.local.AppDatabase
import com.example.findit.data.repository.FindItRepository
import com.example.findit.ui.theme.FindItTheme
import com.example.findit.ui.viewmodel.AuthViewModel
import androidx.test.platform.app.InstrumentationRegistry
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class RegisterScreenTest {

    @get:Rule
    val composeTestRule = createComposeRule()

    @Test
    fun registerScreen_displaysFormAndFields() {
        val context = InstrumentationRegistry.getInstrumentation().targetContext
        val database = Room.inMemoryDatabaseBuilder(context, AppDatabase::class.java).build()
        val repository = FindItRepository(database.itemDao(), database.userDao(), context)
        val viewModel = AuthViewModel(repository)

        composeTestRule.setContent {
            FindItTheme {
                RegisterScreen(
                    authViewModel = viewModel,
                    onBackClick = {},
                    onLoginClick = {},
                    onRegisterSuccess = {}
                )
            }
        }

        composeTestRule.onNodeWithText("Join FindIt UNIMA", substring = true).assertIsDisplayed()
        composeTestRule.onNodeWithText("Register Account", substring = true).assertIsDisplayed()
        composeTestRule.onNodeWithText("Already have an account? Sign in", substring = true).assertIsDisplayed()
    }
}
