package com.example.findit.data.local

import androidx.room.Room
import androidx.test.ext.junit.runners.AndroidJUnit4
import androidx.test.platform.app.InstrumentationRegistry
import com.example.findit.data.local.dao.UserDao
import com.example.findit.data.local.entity.UserEntity
import kotlinx.coroutines.runBlocking
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertNull
import org.junit.Before
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class UserDaoTest {

    private lateinit var database: AppDatabase
    private lateinit var userDao: UserDao

    @Before
    fun createDb() {
        val context = InstrumentationRegistry.getInstrumentation().targetContext
        database = Room.inMemoryDatabaseBuilder(context, AppDatabase::class.java)
            .allowMainThreadQueries()
            .build()
        userDao = database.userDao()
    }

    @After
    fun closeDb() {
        database.close()
    }

    @Test
    fun insertUser_and_loginWithEmail() = runBlocking {
        val user = UserEntity(
            name = "Blessings Chithonje",
            email = "bed-com-28-21@unima.ac.mw",
            phone = "+265 992869863",
            passwordHash = "password123",
            role = "Student"
        )
        val userId = userDao.insertUser(user)

        val loggedInUser = userDao.login("bed-com-28-21@unima.ac.mw", "password123")
        assertNotNull(loggedInUser)
        assertEquals(userId, loggedInUser?.id)
        assertEquals("Blessings Chithonje", loggedInUser?.name)
    }

    @Test
    fun loginWithPhone_returnsMatchingUser() = runBlocking {
        val user = UserEntity(
            name = "Chisomo Mwale",
            email = "chisomo@gmail.com",
            phone = "+265 884869863",
            passwordHash = "password123",
            role = "Student"
        )
        userDao.insertUser(user)

        val loggedInUser = userDao.login("+265 884869863", "password123")
        assertNotNull(loggedInUser)
        assertEquals("Chisomo Mwale", loggedInUser?.name)
    }

    @Test
    fun loginWithWrongPassword_returnsNull() = runBlocking {
        val user = UserEntity(
            name = "Test User",
            email = "test@unima.ac.mw",
            phone = "+265 990000000",
            passwordHash = "correctpassword",
            role = "Student"
        )
        userDao.insertUser(user)

        val loggedInUser = userDao.login("test@unima.ac.mw", "wrongpassword")
        assertNull(loggedInUser)
    }
}
