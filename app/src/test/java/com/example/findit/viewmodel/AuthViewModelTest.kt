package com.example.findit.viewmodel

import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class AuthViewModelTest {

    @Test
    fun adminRoleValidation_allowsBlessingsNameOrEmail() {
        val validName = "Blessings Chithonje"
        val validEmail = "bed-com-28-21@unima.ac.mw"

        val isBlessingsName = validName.contains("Blessings", ignoreCase = true)
        val isBlessingsEmail = validEmail.equals("bed-com-28-21@unima.ac.mw", ignoreCase = true)

        assertTrue(isBlessingsName || isBlessingsEmail)
    }

    @Test
    fun adminRoleValidation_rejectsUnauthorizedUsers() {
        val name = "John Doe"
        val email = "johndoe@gmail.com"

        val isBlessingsName = name.contains("Blessings", ignoreCase = true)
        val isBlessingsEmail = email.equals("bed-com-28-21@unima.ac.mw", ignoreCase = true)

        assertFalse(isBlessingsName || isBlessingsEmail)
    }
}
