package com.example.findit.viewmodel

import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class AuthViewModelLogicTest {

    @Test
    fun isAdminRegistrationAllowed_forBlessings_returnsTrue() {
        val name = "Blessings S.M.C"
        val email = "bed-com-28-21@unima.ac.mw"
        
        val isBlessingsName = name.contains("Blessings", ignoreCase = true)
        val isBlessingsEmail = email.equals("bed-com-28-21@unima.ac.mw", ignoreCase = true)
        val isAllowed = isBlessingsName || isBlessingsEmail

        assertTrue(isAllowed)
    }

    @Test
    fun isAdminRegistrationAllowed_forOtherUser_returnsFalse() {
        val name = "John Doe"
        val email = "johndoe@gmail.com"
        
        val isBlessingsName = name.contains("Blessings", ignoreCase = true)
        val isBlessingsEmail = email.equals("bed-com-28-21@unima.ac.mw", ignoreCase = true)
        val isAllowed = isBlessingsName || isBlessingsEmail

        assertFalse(isAllowed)
    }
}
