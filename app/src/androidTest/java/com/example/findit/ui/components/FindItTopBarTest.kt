package com.example.findit.ui.components

import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithContentDescription
import androidx.compose.ui.test.onNodeWithText
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.example.findit.data.local.entity.UserEntity
import com.example.findit.ui.theme.FindItTheme
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

@OptIn(ExperimentalMaterial3Api::class)
@RunWith(AndroidJUnit4::class)
class FindItTopBarTest {

    @get:Rule
    val composeTestRule = createComposeRule()

    @Test
    fun findItTopBar_rendersAppTitleAndSideBarIcon() {
        val testUser = UserEntity(
            name = "Blessings Chithonje",
            email = "bed-com-28-21@unima.ac.mw",
            phone = "+265 992869863",
            passwordHash = "password123",
            role = "Student"
        )

        composeTestRule.setContent {
            FindItTheme {
                FindItTopBar(
                    currentUser = testUser,
                    onMenuClick = {},
                    onProfileClick = {}
                )
            }
        }

        composeTestRule.onNodeWithText("FindIt UNIMA", substring = true).assertIsDisplayed()
        composeTestRule.onNodeWithContentDescription("Open Navigation Side Bar", substring = true).assertIsDisplayed()
    }
}
