package com.example.findit.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.findit.data.local.entity.ItemEntity
import com.example.findit.data.repository.FindItRepository
import com.example.findit.model.Category
import com.example.findit.model.ItemLocation
import com.example.findit.model.ItemStatus
import com.example.findit.model.ItemType
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

data class MatchPair(
    val lostItem: ItemEntity,
    val foundItem: ItemEntity,
    val matchReason: String
)

class ItemViewModel(private val repository: FindItRepository) : ViewModel() {

    private val _searchQuery = MutableStateFlow("")
    val searchQuery: StateFlow<String> = _searchQuery.asStateFlow()

    private val _selectedCategory = MutableStateFlow(Category.ALL)
    val selectedCategory: StateFlow<Category> = _selectedCategory.asStateFlow()

    private val _selectedLocation = MutableStateFlow(ItemLocation.ALL)
    val selectedLocation: StateFlow<ItemLocation> = _selectedLocation.asStateFlow()

    private val _selectedTab = MutableStateFlow("ALL") // ALL, LOST, FOUND, RETURNED
    val selectedTab: StateFlow<String> = _selectedTab.asStateFlow()

    private val _selectedItem = MutableStateFlow<ItemEntity?>(null)
    val selectedItem: StateFlow<ItemEntity?> = _selectedItem.asStateFlow()

    private val _postSuccessMessage = MutableStateFlow<String?>(null)
    val postSuccessMessage: StateFlow<String?> = _postSuccessMessage.asStateFlow()

    // Combined filtered items stream
    val filteredItems: StateFlow<List<ItemEntity>> = combine(
        repository.allItems,
        _searchQuery,
        _selectedCategory,
        _selectedLocation,
        _selectedTab
    ) { items, query, category, location, tab ->
        items.filter { item ->
            // Search query filter
            val matchesQuery = query.isBlank() ||
                item.title.contains(query, ignoreCase = true) ||
                item.description.contains(query, ignoreCase = true) ||
                item.reporterName.contains(query, ignoreCase = true)

            // Category filter
            val matchesCategory = category == Category.ALL || item.category == category

            // Location filter
            val matchesLocation = location == ItemLocation.ALL || item.location == location

            // Tab / Status filter
            val matchesTab = when (tab) {
                "LOST" -> item.itemType == ItemType.LOST && item.status == ItemStatus.LOST
                "FOUND" -> item.itemType == ItemType.FOUND && item.status == ItemStatus.FOUND
                "RETURNED" -> item.status == ItemStatus.RETURNED
                else -> true // ALL
            }

            matchesQuery && matchesCategory && matchesLocation && matchesTab
        }
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = emptyList()
    )

    // Match pairs stream
    val matchPairs: StateFlow<List<MatchPair>> = repository.allItems.combine(_searchQuery) { items, _ ->
        val lostItems = items.filter { it.itemType == ItemType.LOST && it.status == ItemStatus.LOST }
        val foundItems = items.filter { it.itemType == ItemType.FOUND && it.status == ItemStatus.FOUND }

        val pairs = mutableListOf<MatchPair>()
        for (lost in lostItems) {
            for (found in foundItems) {
                if (lost.category == found.category && lost.location == found.location) {
                    pairs.add(MatchPair(lost, found, "Exact Category & Location Match (${lost.category.displayName} at ${lost.location.displayName})"))
                } else if (lost.category == found.category) {
                    pairs.add(MatchPair(lost, found, "Matching Category (${lost.category.displayName})"))
                }
            }
        }
        pairs
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = emptyList()
    )

    fun onSearchQueryChange(query: String) {
        _searchQuery.value = query
    }

    fun onCategoryChange(category: Category) {
        _selectedCategory.value = category
    }

    fun onLocationChange(location: ItemLocation) {
        _selectedLocation.value = location
    }

    fun onTabChange(tab: String) {
        _selectedTab.value = tab
    }

    fun selectItem(item: ItemEntity?) {
        _selectedItem.value = item
    }

    fun markAsReturned(item: ItemEntity) {
        viewModelScope.launch {
            repository.updateItemStatus(item.id, ItemStatus.RETURNED)
            _selectedItem.value = item.copy(status = ItemStatus.RETURNED)
        }
    }

    fun deleteItem(item: ItemEntity) {
        viewModelScope.launch {
            repository.deleteItem(item)
            if (_selectedItem.value?.id == item.id) {
                _selectedItem.value = null
            }
        }
    }

    fun createPost(
        title: String,
        description: String,
        category: Category,
        location: ItemLocation,
        date: String,
        itemType: ItemType,
        imageUri: String?,
        reporterName: String,
        reporterContact: String,
        reporterEmail: String,
        userId: Long
    ) {
        viewModelScope.launch {
            val status = if (itemType == ItemType.LOST) ItemStatus.LOST else ItemStatus.FOUND
            val newEntity = ItemEntity(
                title = title,
                description = description,
                category = category,
                location = location,
                date = date,
                itemType = itemType,
                status = status,
                imageUri = imageUri,
                reporterName = reporterName,
                reporterContact = reporterContact,
                reporterEmail = reporterEmail,
                userId = userId
            )
            repository.insertItem(newEntity)
            _postSuccessMessage.value = "Item post created successfully!"
        }
    }

    fun clearPostSuccessMessage() {
        _postSuccessMessage.value = null
    }
}

class ItemViewModelFactory(private val repository: FindItRepository) : ViewModelProvider.Factory {
    @Suppress("UNCHECKED_CAST")
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(ItemViewModel::class.java)) {
            return ItemViewModel(repository) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}
