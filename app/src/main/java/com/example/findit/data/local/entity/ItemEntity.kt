package com.example.findit.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.example.findit.model.Category
import com.example.findit.model.ItemLocation
import com.example.findit.model.ItemStatus
import com.example.findit.model.ItemType

@Entity(tableName = "items")
data class ItemEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val title: String,
    val description: String,
    val category: Category,
    val location: ItemLocation,
    val date: String,
    val itemType: ItemType, // LOST or FOUND
    val status: ItemStatus, // LOST, FOUND, or RETURNED
    val imageUri: String? = null,
    val reporterName: String,
    val reporterContact: String,
    val reporterEmail: String = "",
    val userId: Long = 0,
    val createdAt: Long = System.currentTimeMillis()
)
