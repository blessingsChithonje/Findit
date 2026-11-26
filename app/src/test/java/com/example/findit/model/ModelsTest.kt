package com.example.findit.model

import org.junit.Assert.assertEquals
import org.junit.Test

class ModelsTest {

    @Test
    fun category_displayNames_areCorrect() {
        assertEquals("ID / Cards", Category.ID_CARDS.displayName)
        assertEquals("Phones & Electronics", Category.ELECTRONICS.displayName)
        assertEquals("Bags & Backpacks", Category.BAGS.displayName)
    }

    @Test
    fun itemLocation_displayNames_areUNIMA() {
        assertEquals("UNIMA Library", ItemLocation.LIBRARY.displayName)
        assertEquals("Mwambo Lecture Theatre", ItemLocation.MWAMBO_LT.displayName)
        assertEquals("Wadonda Lecture Theatre", ItemLocation.WADONDA_LT.displayName)
        assertEquals("Student Cafeteria", ItemLocation.CAFETERIA.displayName)
    }

    @Test
    fun itemStatus_displayNames_areCorrect() {
        assertEquals("Lost", ItemStatus.LOST.displayName)
        assertEquals("Found", ItemStatus.FOUND.displayName)
        assertEquals("Returned / Claimed", ItemStatus.RETURNED.displayName)
    }
}
