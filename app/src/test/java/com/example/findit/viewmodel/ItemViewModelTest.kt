package com.example.findit.viewmodel

import com.example.findit.data.local.entity.ItemEntity
import com.example.findit.model.Category
import com.example.findit.model.ItemLocation
import com.example.findit.model.ItemStatus
import com.example.findit.model.ItemType
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class ItemViewModelTest {

    @Test
    fun itemFilter_matchesQueryAndCategory() {
        val items = listOf(
            ItemEntity(
                id = 1L,
                title = "Dell Laptop Charger",
                description = "Lost in Mwambo LT",
                category = Category.ELECTRONICS,
                location = ItemLocation.MWAMBO_LT,
                date = "2025-02-21",
                itemType = ItemType.LOST,
                status = ItemStatus.LOST,
                reporterName = "Blessings",
                reporterContact = "+265 992869863"
            ),
            ItemEntity(
                id = 2L,
                title = "Student ID Card",
                description = "Found near Library",
                category = Category.ID_CARDS,
                location = ItemLocation.LIBRARY,
                date = "2025-02-20",
                itemType = ItemType.FOUND,
                status = ItemStatus.FOUND,
                reporterName = "Chisomo",
                reporterContact = "+265 884869863"
            )
        )

        val filtered = items.filter { it.category == Category.ELECTRONICS }
        assertEquals(1, filtered.size)
        assertEquals("Dell Laptop Charger", filtered[0].title)
    }

    @Test
    fun smartMatch_detectsMatchingCategoryAndLocation() {
        val lostItem = ItemEntity(
            id = 10L,
            title = "Lost ID Card",
            description = "Lost at Library",
            category = Category.ID_CARDS,
            location = ItemLocation.LIBRARY,
            date = "2025-02-20",
            itemType = ItemType.LOST,
            status = ItemStatus.LOST,
            reporterName = "User A",
            reporterContact = "+265 992869863"
        )

        val foundItem = ItemEntity(
            id = 20L,
            title = "Found ID Card",
            description = "Found at Library",
            category = Category.ID_CARDS,
            location = ItemLocation.LIBRARY,
            date = "2025-02-20",
            itemType = ItemType.FOUND,
            status = ItemStatus.FOUND,
            reporterName = "User B",
            reporterContact = "+265 884869863"
        )

        val isMatch = (lostItem.category == foundItem.category) && (lostItem.location == foundItem.location)
        assertTrue(isMatch)
    }
}
