package com.example.findit.model

enum class ItemType(val displayName: String) {
    LOST("Lost"),
    FOUND("Found")
}

enum class ItemStatus(val displayName: String) {
    LOST("Lost"),
    FOUND("Found"),
    RETURNED("Returned / Claimed")
}

enum class Category(val displayName: String) {
    ALL("All Categories"),
    ID_CARDS("ID / Cards"),
    ELECTRONICS("Phones & Electronics"),
    BOOKS("Books & Documents"),
    BAGS("Bags & Backpacks"),
    WALLETS("Wallets & Purses"),
    KEYS("Keys"),
    CLOTHING("Clothing & Accessories"),
    OTHERS("Others")
}

enum class ItemLocation(val displayName: String) {
    ALL("All Locations"),
    MWAMBO_LT("Mwambo Lecture Theatre"),
    WADONDA_LT("Wadonda Lecture Theatre"),
    THE_GREAT_HALL("The Great Hall"),
    LABORATORIES("Laboratories"),
    LIBRARY("UNIMA Library"),
    CAFETERIA("Student Cafeteria"),
    HOSTELS("Student Hostels"),
    SPORTS_COMPLEX("Sports Complex"),
    PORTERS_LODGE("Porter's Lodge / Security"),
    ADMIN_BLOCK("Administration Block"),
    OTHERS("Other Campus Location")
}
