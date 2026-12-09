package com.example.medigo_project.viewmodel

import androidx.lifecycle.ViewModel
import com.example.medigo_project.data.model.User
import com.example.medigo_project.data.repository.AuthRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

class AuthViewModel(private val authRepository: AuthRepository = AuthRepository()) : ViewModel() {
    val currentUser: StateFlow<User?> = authRepository.currentUser

    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading.asStateFlow()

    private val _errorMessage = MutableStateFlow<String?>(null)
    val errorMessage: StateFlow<String?> = _errorMessage.asStateFlow()

    fun login(email: String, pass: String, onSuccess: () -> Unit) {
        _isLoading.value = true
        _errorMessage.value = null
        authRepository.login(email, pass) { success, error ->
            _isLoading.value = false
            if (success) {
                onSuccess()
            } else {
                _errorMessage.value = error
            }
        }
    }

    fun register(
        fullName: String,
        email: String,
        phone: String,
        address: String,
        pass: String,
        onSuccess: () -> Unit
    ) {
        _isLoading.value = true
        _errorMessage.value = null
        authRepository.register(fullName, email, phone, address, pass) { success, error ->
            _isLoading.value = false
            if (success) {
                onSuccess()
            } else {
                _errorMessage.value = error
            }
        }
    }

    fun logout() {
        authRepository.logout()
    }

    fun resetPassword(email: String, onSuccess: () -> Unit) {
        _isLoading.value = true
        _errorMessage.value = null
        authRepository.resetPassword(email) { success, error ->
            _isLoading.value = false
            if (success) {
                onSuccess()
            } else {
                _errorMessage.value = error
            }
        }
    }

    fun clearError() {
        _errorMessage.value = null
    }
}
