package com.example.findit.data.local

import androidx.room.TypeConverter
import com.example.findit.model.Category
import com.example.findit.model.ItemLocation
import com.example.findit.model.ItemStatus
import com.example.findit.model.ItemType

class Converters {
    @TypeConverter
    fun fromCategory(value: Category): String {
        return value.name
    }

    @TypeConverter
    fun toCategory(value: String): Category {
        return try {
            Category.valueOf(value)
        } catch (e: Exception) {
            Category.OTHERS
        }
    }

    @TypeConverter
    fun fromItemLocation(value: ItemLocation): String {
        return value.name
    }

    @TypeConverter
    fun toItemLocation(value: String): ItemLocation {
        return try {
            ItemLocation.valueOf(value)
        } catch (e: Exception) {
            ItemLocation.OTHERS
        }
    }

    @TypeConverter
    fun fromItemStatus(value: ItemStatus): String {
        return value.name
    }

    @TypeConverter
    fun toItemStatus(value: String): ItemStatus {
        return try {
            ItemStatus.valueOf(value)
        } catch (e: Exception) {
            ItemStatus.LOST
        }
    }

    @TypeConverter
    fun fromItemType(value: ItemType): String {
        return value.name
    }

    @TypeConverter
    fun toItemType(value: String): ItemType {
        return try {
            ItemType.valueOf(value)
        } catch (e: Exception) {
            ItemType.LOST
        }
    }
}
