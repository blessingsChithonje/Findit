package com.example.findit.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.findit.data.local.entity.UserEntity
import com.example.findit.data.repository.FindItRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

data class AuthUiState(
    val currentUser: UserEntity? = null,
    val isLoggedIn: Boolean = false,
    val isGuest: Boolean = false,
    val isLoading: Boolean = false,
    val errorMessage: String? = null,
    val successMessage: String? = null,
    val isInitialized: Boolean = false
)

class AuthViewModel(private val repository: FindItRepository) : ViewModel() {

    private val _uiState = MutableStateFlow(AuthUiState())
    val uiState: StateFlow<AuthUiState> = _uiState.asStateFlow()

    init {
        viewModelScope.launch {
            repository.seedSampleDataIfEmpty()
            val savedUser = repository.getSavedUser()
            if (savedUser != null) {
                _uiState.value = AuthUiState(
                    currentUser = savedUser,
                    isLoggedIn = true,
                    isGuest = false,
                    isInitialized = true
                )
            } else {
                _uiState.value = AuthUiState(
                    currentUser = null,
                    isLoggedIn = false,
                    isGuest = false,
                    isInitialized = true
                )
            }
        }
    }

    fun login(email: String, pass: String) {
        if (email.isBlank() || pass.isBlank()) {
            _uiState.value = _uiState.value.copy(errorMessage = "Please enter email and password.")
            return
        }
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(isLoading = true, errorMessage = null)
            val user = repository.login(email, pass)
            if (user != null) {
                _uiState.value = AuthUiState(
                    currentUser = user,
                    isLoggedIn = true,
                    isGuest = false,
                    isLoading = false,
                    isInitialized = true,
                    successMessage = "Welcome back, ${user.name}!"
                )
            } else {
                _uiState.value = _uiState.value.copy(
                    isLoading = false,
                    errorMessage = "Invalid email or password."
                )
            }
        }
    }

    fun register(name: String, email: String, phone: String, pass: String, role: String) {
        if (name.isBlank() || email.isBlank() || phone.isBlank() || pass.isBlank()) {
            _uiState.value = _uiState.value.copy(errorMessage = "Please fill in all fields.")
            return
        }

        // Restrict System Admin registration exclusively to Blessings S.M.C / bed-com-28-21@unima.ac.mw
        if (role.equals("System Admin", ignoreCase = true) || role.contains("Admin", ignoreCase = true)) {
            val isBlessingsName = name.contains("Blessings", ignoreCase = true)
            val isBlessingsEmail = email.equals("bed-com-28-21@unima.ac.mw", ignoreCase = true)
            if (!isBlessingsName && !isBlessingsEmail) {
                _uiState.value = _uiState.value.copy(
                    errorMessage = "System Admin role is restricted. Only authorized system administrator (Blessings S.M.C) can register as System Admin."
                )
                return
            }
        }

        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(isLoading = true, errorMessage = null)
            val userId = repository.register(name, email, phone, pass, role)
            if (userId > 0) {
                val newUser = UserEntity(
                    id = userId,
                    name = name,
                    email = email,
                    phone = phone,
                    passwordHash = pass,
                    role = role
                )
                _uiState.value = AuthUiState(
                    currentUser = newUser,
                    isLoggedIn = true,
                    isGuest = false,
                    isLoading = false,
                    isInitialized = true,
                    successMessage = "Account created successfully!"
                )
            } else {
                _uiState.value = _uiState.value.copy(
                    isLoading = false,
                    errorMessage = "Account with this email already exists."
                )
            }
        }
    }

    fun logout() {
        repository.clearUserSession()
        _uiState.value = AuthUiState(isGuest = false, isLoggedIn = false, isInitialized = true)
    }

    fun clearMessages() {
        _uiState.value = _uiState.value.copy(errorMessage = null, successMessage = null)
    }
}

class AuthViewModelFactory(private val repository: FindItRepository) : ViewModelProvider.Factory {
    @Suppress("UNCHECKED_CAST")
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(AuthViewModel::class.java)) {
            return AuthViewModel(repository) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}
