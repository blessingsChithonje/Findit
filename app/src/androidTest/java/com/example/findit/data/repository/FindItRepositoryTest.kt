package com.example.findit.data.repository

import androidx.room.Room
import androidx.test.ext.junit.runners.AndroidJUnit4
import androidx.test.platform.app.InstrumentationRegistry
import com.example.findit.data.local.AppDatabase
import com.example.findit.data.local.entity.ItemEntity
import com.example.findit.data.local.entity.UserEntity
import com.example.findit.model.Category
import com.example.findit.model.ItemLocation
import com.example.findit.model.ItemStatus
import com.example.findit.model.ItemType
import kotlinx.coroutines.runBlocking
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotNull
import org.junit.Before
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class FindItRepositoryTest {

    private lateinit var database: AppDatabase
    private lateinit var repository: FindItRepository

    @Before
    fun setUp() {
        val context = InstrumentationRegistry.getInstrumentation().targetContext
        database = Room.inMemoryDatabaseBuilder(context, AppDatabase::class.java)
            .allowMainThreadQueries()
            .build()
        repository = FindItRepository(database.itemDao(), database.userDao(), context)
    }

    @After
    fun tearDown() {
        database.close()
    }

    @Test
    fun repository_registersUserAndSavesSession() = runBlocking {
        val userId = repository.register(
            name = "Blessings Chithonje",
            email = "bed-com-28-21@unima.ac.mw",
            phone = "+265 992869863",
            pass = "password123",
            role = "Student"
        )

        val savedUser = repository.getSavedUser()
        assertNotNull(savedUser)
        assertEquals(userId, savedUser?.id)
        assertEquals("Blessings Chithonje", savedUser?.name)
    }

    @Test
    fun repository_insertsItemAndRetrieves() = runBlocking {
        val item = ItemEntity(
            title = "Calculator",
            description = "Found in Chem Lab",
            category = Category.ELECTRONICS,
            location = ItemLocation.LABORATORIES,
            date = "2025-02-23",
            itemType = ItemType.FOUND,
            status = ItemStatus.FOUND,
            reporterName = "Chisale",
            reporterContact = "+265 884869863"
        )

        val itemId = repository.insertItem(item)
        val retrieved = repository.getItemById(itemId)

        assertNotNull(retrieved)
        assertEquals("Calculator", retrieved?.title)
    }
}
