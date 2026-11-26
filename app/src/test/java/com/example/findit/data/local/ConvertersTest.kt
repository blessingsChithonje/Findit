package com.example.findit.data.local

import com.example.findit.model.Category
import com.example.findit.model.ItemLocation
import com.example.findit.model.ItemStatus
import com.example.findit.model.ItemType
import org.junit.Assert.assertEquals
import org.junit.Before
import org.junit.Test

class ConvertersTest {

    private lateinit var converters: Converters

    @Before
    fun setUp() {
        converters = Converters()
    }

    @Test
    fun category_conversion_isSymmetric() {
        val category = Category.ID_CARDS
        val stringVal = converters.fromCategory(category)
        val convertedBack = converters.toCategory(stringVal)
        assertEquals(category, convertedBack)
    }

    @Test
    fun category_invalidString_fallbackToOthers() {
        val converted = converters.toCategory("UNKNOWN_CATEGORY_XYZ")
        assertEquals(Category.OTHERS, converted)
    }

    @Test
    fun itemLocation_conversion_isSymmetric() {
        val location = ItemLocation.LIBRARY
        val stringVal = converters.fromItemLocation(location)
        val convertedBack = converters.toItemLocation(stringVal)
        assertEquals(location, convertedBack)
    }

    @Test
    fun itemLocation_invalidString_fallbackToOthers() {
        val converted = converters.toItemLocation("UNKNOWN_LOCATION_XYZ")
        assertEquals(ItemLocation.OTHERS, converted)
    }

    @Test
    fun itemStatus_conversion_isSymmetric() {
        val status = ItemStatus.RETURNED
        val stringVal = converters.fromItemStatus(status)
        val convertedBack = converters.toItemStatus(stringVal)
        assertEquals(status, convertedBack)
    }

    @Test
    fun itemType_conversion_isSymmetric() {
        val type = ItemType.FOUND
        val stringVal = converters.fromItemType(type)
        val convertedBack = converters.toItemType(stringVal)
        assertEquals(type, convertedBack)
    }
}
