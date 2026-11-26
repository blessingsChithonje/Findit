package com.example.findit.util

import org.junit.Assert.assertEquals
import org.junit.Test

class PhoneUtilTest {

    @Test
    fun formatMalawiPhone_withLeadingZero_addsCountryCode() {
        val input = "0992869863"
        val expected = "+265 992869863"
        val result = formatMalawiPhone(input)
        assertEquals(expected, result)
    }

    @Test
    fun formatMalawiPhone_alreadyHasCountryCode_returnsSame() {
        val input = "+265 884869863"
        val result = formatMalawiPhone(input)
        assertEquals("+265 884869863", result)
    }

    @Test
    fun formatMalawiPhone_rawDigits_addsCountryCode() {
        val input = "884869863"
        val expected = "+265 884869863"
        val result = formatMalawiPhone(input)
        assertEquals(expected, result)
    }

    @Test
    fun formatMalawiPhone_blankInput_returnsEmptyString() {
        val result = formatMalawiPhone("   ")
        assertEquals("", result)
    }
}
