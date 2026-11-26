package com.example.findit.data.local

import androidx.room.Room
import androidx.test.ext.junit.runners.AndroidJUnit4
import androidx.test.platform.app.InstrumentationRegistry
import com.example.findit.data.local.dao.ItemDao
import com.example.findit.data.local.entity.ItemEntity
import com.example.findit.model.Category
import com.example.findit.model.ItemLocation
import com.example.findit.model.ItemStatus
import com.example.findit.model.ItemType
import kotlinx.coroutines.runBlocking
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertNull
import org.junit.Before
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class ItemDaoTest {

    private lateinit var database: AppDatabase
    private lateinit var itemDao: ItemDao

    @Before
    fun createDb() {
        val context = InstrumentationRegistry.getInstrumentation().targetContext
        database = Room.inMemoryDatabaseBuilder(context, AppDatabase::class.java)
            .allowMainThreadQueries()
            .build()
        itemDao = database.itemDao()
    }

    @After
    fun closeDb() {
        database.close()
    }

    @Test
    fun insertItem_and_queryById() = runBlocking {
        val item = ItemEntity(
            title = "Dell Laptop Charger",
            description = "Lost in Mwambo LT",
            category = Category.ELECTRONICS,
            location = ItemLocation.MWAMBO_LT,
            date = "2025-02-21",
            itemType = ItemType.LOST,
            status = ItemStatus.LOST,
            reporterName = "Blessings Chithonje",
            reporterContact = "+265 992869863"
        )

        val itemId = itemDao.insertItem(item)
        val retrieved = itemDao.getItemById(itemId)

        assertNotNull(retrieved)
        assertEquals("Dell Laptop Charger", retrieved?.title)
        assertEquals(ItemStatus.LOST, retrieved?.status)
    }

    @Test
    fun updateItemStatus_changesStatusToReturned() = runBlocking {
        val item = ItemEntity(
            title = "Keys Found",
            description = "Found near Sports Complex",
            category = Category.KEYS,
            location = ItemLocation.SPORTS_COMPLEX,
            date = "2025-02-22",
            itemType = ItemType.FOUND,
            status = ItemStatus.FOUND,
            reporterName = "Security Officer",
            reporterContact = "+265 884869863"
        )

        val itemId = itemDao.insertItem(item)
        itemDao.updateItemStatus(itemId, ItemStatus.RETURNED)

        val updated = itemDao.getItemById(itemId)
        assertEquals(ItemStatus.RETURNED, updated?.status)
    }

    @Test
    fun deleteItem_removesFromDatabase() = runBlocking {
        val item = ItemEntity(
            title = "Calculator",
            description = "Casio fx-991EX",
            category = Category.ELECTRONICS,
            location = ItemLocation.LABORATORIES,
            date = "2025-02-23",
            itemType = ItemType.FOUND,
            status = ItemStatus.FOUND,
            reporterName = "Chisale",
            reporterContact = "+265 884869863"
        )

        val itemId = itemDao.insertItem(item)
        val inserted = itemDao.getItemById(itemId)!!

        itemDao.deleteItem(inserted)

        val deleted = itemDao.getItemById(itemId)
        assertNull(deleted)
    }
}
