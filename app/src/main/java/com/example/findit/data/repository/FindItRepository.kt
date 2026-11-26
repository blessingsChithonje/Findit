package com.example.findit.data.repository

import android.content.Context
import com.example.findit.data.local.dao.ItemDao
import com.example.findit.data.local.dao.UserDao
import com.example.findit.data.local.entity.ItemEntity
import com.example.findit.data.local.entity.UserEntity
import com.example.findit.model.Category
import com.example.findit.model.ItemLocation
import com.example.findit.model.ItemStatus
import com.example.findit.model.ItemType
import kotlinx.coroutines.flow.Flow

class FindItRepository(
    private val itemDao: ItemDao,
    private val userDao: UserDao,
    private val context: Context
) {
    val allItems: Flow<List<ItemEntity>> = itemDao.getAllItems()
    val returnedItems: Flow<List<ItemEntity>> = itemDao.getReturnedItems()

    private val prefs = context.getSharedPreferences("findit_user_session", Context.MODE_PRIVATE)

    suspend fun getSavedUser(): UserEntity? {
        val savedUserId = prefs.getLong("logged_in_user_id", -1L)
        if (savedUserId != -1L) {
            return userDao.getUserById(savedUserId)
        }
        return null
    }

    fun saveUserSession(userId: Long) {
        prefs.edit().putLong("logged_in_user_id", userId).apply()
    }

    fun clearUserSession() {
        prefs.edit().remove("logged_in_user_id").apply()
    }

    suspend fun getItemById(id: Long): ItemEntity? = itemDao.getItemById(id)

    suspend fun insertItem(item: ItemEntity): Long = itemDao.insertItem(item)

    suspend fun updateItem(item: ItemEntity) = itemDao.updateItem(item)

    suspend fun deleteItem(item: ItemEntity) = itemDao.deleteItem(item)

    suspend fun updateItemStatus(id: Long, status: ItemStatus) = itemDao.updateItemStatus(id, status)

    fun getItemsByUser(userId: Long): Flow<List<ItemEntity>> = itemDao.getItemsByUser(userId)

    suspend fun login(email: String, pass: String): UserEntity? {
        val user = userDao.login(email.trim(), pass.trim())
        if (user != null) {
            saveUserSession(user.id)
        }
        return user
    }

    suspend fun register(name: String, email: String, phone: String, pass: String, role: String): Long {
        val existing = userDao.getUserByEmail(email.trim())
        if (existing != null) return -1L
        val user = UserEntity(
            name = name,
            email = email.trim(),
            phone = phone.trim(),
            passwordHash = pass.trim(),
            role = role
        )
        val userId = userDao.insertUser(user)
        if (userId > 0) {
            saveUserSession(userId)
        }
        return userId
    }

    suspend fun seedSampleDataIfEmpty() {
        if (itemDao.getItemCount() == 0) {
            val defaultUser = UserEntity(
                name = "Blessings S.M.C",
                email = "bed-com-28-21@unima.ac.mw",
                phone = "0992869863",
                passwordHash = "password123",
                role = "Student"
            )
            val userId = userDao.insertUser(defaultUser)

            val sampleItems = listOf(
                ItemEntity(
                    title = "UNIMA Student ID Card (Blessings Phiri)",
                    description = "Found a student ID card belonging to Blessings Phiri near the UNIMA Library entrance counter. Handed to porter on duty.",
                    category = Category.ID_CARDS,
                    location = ItemLocation.LIBRARY,
                    date = "2025-02-20",
                    itemType = ItemType.FOUND,
                    status = ItemStatus.FOUND,
                    reporterName = "Blessings S.M.C",
                    reporterContact = "0992869863",
                    reporterEmail = "bed-com-28-21@unima.ac.mw",
                    userId = userId
                ),
                ItemEntity(
                    title = "Black Dell Laptop Charger",
                    description = "Lost a round-pin Dell laptop charger inside Mwambo Lecture Theatre during 10 AM Lecture.",
                    category = Category.ELECTRONICS,
                    location = ItemLocation.MWAMBO_LT,
                    date = "2025-02-21",
                    itemType = ItemType.LOST,
                    status = ItemStatus.LOST,
                    reporterName = "Chisomo Mwale",
                    reporterContact = "0884869863",
                    reporterEmail = "bed-com-29-21@unima.ac.mw",
                    userId = userId
                ),
                ItemEntity(
                    title = "Black Nike Backpack with Notebooks",
                    description = "Lost my black Nike backpack containing Computer Science lecture notes near Wadonda Lecture Theatre.",
                    category = Category.BAGS,
                    location = ItemLocation.WADONDA_LT,
                    date = "2025-02-19",
                    itemType = ItemType.LOST,
                    status = ItemStatus.LOST,
                    reporterName = "Yamikani Tembo",
                    reporterContact = "0992869863",
                    reporterEmail = "bed-com-30-21@unima.ac.mw",
                    userId = userId
                ),
                ItemEntity(
                    title = "Bunch of Keys with Toyota Keychain",
                    description = "Found 3 keys on a silver keyring with a Toyota logo keychain near the Sports Complex pavilion.",
                    category = Category.KEYS,
                    location = ItemLocation.SPORTS_COMPLEX,
                    date = "2025-02-22",
                    itemType = ItemType.FOUND,
                    status = ItemStatus.FOUND,
                    reporterName = "Security Officer Banda",
                    reporterContact = "0884869863",
                    reporterEmail = "security@unima.ac.mw",
                    userId = userId
                ),
                ItemEntity(
                    title = "Brown Leather Wallet",
                    description = "Lost a brown leather wallet near Hostels block D. Contains driver's license and national ID.",
                    category = Category.WALLETS,
                    location = ItemLocation.HOSTELS,
                    date = "2025-02-18",
                    itemType = ItemType.LOST,
                    status = ItemStatus.RETURNED,
                    reporterName = "Kondwani Hara",
                    reporterContact = "0992869863",
                    reporterEmail = "bed-com-31-21@unima.ac.mw",
                    userId = userId
                ),
                ItemEntity(
                    title = "Samsung Galaxy A54 (Blue)",
                    description = "Blue Samsung phone in a clear case found on a seat in The Great Hall.",
                    category = Category.ELECTRONICS,
                    location = ItemLocation.THE_GREAT_HALL,
                    date = "2025-02-22",
                    itemType = ItemType.FOUND,
                    status = ItemStatus.FOUND,
                    reporterName = "Porters Lodge Guard",
                    reporterContact = "0884869863",
                    reporterEmail = "porters@unima.ac.mw",
                    userId = userId
                ),
                ItemEntity(
                    title = "Scientific Calculator (Casio fx-991EX)",
                    description = "Found a Casio scientific calculator in the Chemistry Laboratory bench.",
                    category = Category.ELECTRONICS,
                    location = ItemLocation.LABORATORIES,
                    date = "2025-02-23",
                    itemType = ItemType.FOUND,
                    status = ItemStatus.FOUND,
                    reporterName = "Lab Tech Chisale",
                    reporterContact = "0884869863",
                    reporterEmail = "bed-com-28-21@unima.ac.mw",
                    userId = userId
                )
            )
            itemDao.insertItems(sampleItems)
        }
    }
}
