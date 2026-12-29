package com.rhymerya.heritage.ui.viewmodel

import android.app.Application
import android.util.Patterns
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.rhymerya.heritage.data.local.RhymeryaDatabase
import com.rhymerya.heritage.data.local.entity.UserEntity
import com.rhymerya.heritage.data.preferences.SessionManager
import com.rhymerya.heritage.util.PasswordHasher
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.launch

data class AuthUiState(
    val isLoading: Boolean = true,
    val currentUser: UserEntity? = null,
    val errorMessage: String? = null
)

class AuthViewModel(application: Application) : AndroidViewModel(application) {
    private val userDao = RhymeryaDatabase.getInstance(application).userDao()
    private val sessionManager = SessionManager(application)

    private val _uiState = MutableStateFlow(AuthUiState())
    val uiState: StateFlow<AuthUiState> = _uiState.asStateFlow()

    init {
        viewModelScope.launch {
            sessionManager.currentUserId.collectLatest { userId ->
                val user = if (userId != null) userDao.getUserById(userId) else null
                _uiState.value = _uiState.value.copy(
                    isLoading = false,
                    currentUser = user
                )
            }
        }
    }

    fun clearError() {
        _uiState.value = _uiState.value.copy(errorMessage = null)
    }

    fun signIn(email: String, password: String) {
        val trimmedEmail = email.trim().lowercase()
        if (!Patterns.EMAIL_ADDRESS.matcher(trimmedEmail).matches()) {
            _uiState.value = _uiState.value.copy(errorMessage = "Please enter a valid email address.")
            return
        }
        if (password.length < 6) {
            _uiState.value = _uiState.value.copy(errorMessage = "Password must be at least 6 characters.")
            return
        }

        viewModelScope.launch {
            val user = userDao.getUserByEmail(trimmedEmail)
            if (user == null || !PasswordHasher.verifyPassword(password, user.salt, user.passwordHash)) {
                _uiState.value = _uiState.value.copy(errorMessage = "Invalid email or password.")
                return@launch
            }
            sessionManager.saveSession(user.id)
            _uiState.value = _uiState.value.copy(currentUser = user, errorMessage = null)
        }
    }

    fun signUp(name: String, email: String, password: String, confirmPassword: String) {
        val trimmedName = name.trim()
        val trimmedEmail = email.trim().lowercase()

        when {
            trimmedName.length < 2 -> {
                _uiState.value = _uiState.value.copy(errorMessage = "Name must be at least 2 characters.")
                return
            }
            !Patterns.EMAIL_ADDRESS.matcher(trimmedEmail).matches() -> {
                _uiState.value = _uiState.value.copy(errorMessage = "Please enter a valid email address.")
                return
            }
            password.length < 6 -> {
                _uiState.value = _uiState.value.copy(errorMessage = "Password must be at least 6 characters.")
                return
            }
            password != confirmPassword -> {
                _uiState.value = _uiState.value.copy(errorMessage = "Passwords do not match.")
                return
            }
        }

        viewModelScope.launch {
            if (userDao.getUserByEmail(trimmedEmail) != null) {
                _uiState.value = _uiState.value.copy(errorMessage = "An account with this email already exists.")
                return@launch
            }
            val salt = PasswordHasher.generateSalt()
            val hash = PasswordHasher.hashPassword(password, salt)
            val newUser = UserEntity(
                name = trimmedName,
                email = trimmedEmail,
                passwordHash = hash,
                salt = salt
            )
            val id = userDao.insertUser(newUser)
            sessionManager.saveSession(id)
            _uiState.value = _uiState.value.copy(
                currentUser = newUser.copy(id = id),
                errorMessage = null
            )
        }
    }

    fun signOut() {
        viewModelScope.launch {
            sessionManager.clearSession()
            _uiState.value = _uiState.value.copy(currentUser = null, errorMessage = null)
        }
    }
}
