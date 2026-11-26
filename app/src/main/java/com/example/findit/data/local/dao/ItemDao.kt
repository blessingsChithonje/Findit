package com.example.findit.data.local.dao

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import com.example.findit.data.local.entity.ItemEntity
import com.example.findit.model.ItemStatus
import kotlinx.coroutines.flow.Flow

@Dao
interface ItemDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertItem(item: ItemEntity): Long

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertItems(items: List<ItemEntity>)

    @Update
    suspend fun updateItem(item: ItemEntity): Int

    @Delete
    suspend fun deleteItem(item: ItemEntity): Int

    @Query("SELECT * FROM items WHERE id = :id")
    suspend fun getItemById(id: Long): ItemEntity?

    @Query("SELECT * FROM items ORDER BY createdAt DESC")
    fun getAllItems(): Flow<List<ItemEntity>>

    @Query("SELECT * FROM items WHERE status = 'RETURNED' ORDER BY createdAt DESC")
    fun getReturnedItems(): Flow<List<ItemEntity>>

    @Query("SELECT * FROM items WHERE userId = :userId ORDER BY createdAt DESC")
    fun getItemsByUser(userId: Long): Flow<List<ItemEntity>>

    @Query("SELECT COUNT(*) FROM items")
    suspend fun getItemCount(): Int

    @Query("UPDATE items SET status = :status WHERE id = :id")
    suspend fun updateItemStatus(id: Long, status: ItemStatus): Int
}
