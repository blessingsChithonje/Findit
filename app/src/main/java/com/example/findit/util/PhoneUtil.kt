package com.example.findit.util

fun formatMalawiPhone(input: String): String {
    val trimmed = input.trim()
    if (trimmed.isBlank()) return ""

    val digitsOnly = trimmed.replace(Regex("[^0-9]"), "")
    if (digitsOnly.isBlank()) return ""

    val localDigits = when {
        digitsOnly.startsWith("265") -> digitsOnly.substring(3)
        digitsOnly.startsWith("0") -> digitsOnly.substring(1)
        else -> digitsOnly
    }

    return "+265 $localDigits"
}
