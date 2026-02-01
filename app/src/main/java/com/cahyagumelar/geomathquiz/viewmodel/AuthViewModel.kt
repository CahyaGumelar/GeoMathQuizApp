package com.cahyagumelar.geomathquiz.viewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.cahyagumelar.geomathquiz.data.entity.User
import com.cahyagumelar.geomathquiz.data.repository.UserRepository
import kotlinx.coroutines.launch

class AuthViewModel(private val repository: UserRepository) : ViewModel() {

    private val _registerResult = MutableLiveData<AuthResult>()
    val registerResult: LiveData<AuthResult> = _registerResult

    private val _loginResult = MutableLiveData<AuthResult>()
    val loginResult: LiveData<AuthResult> = _loginResult

    fun register(user: User) {
        viewModelScope.launch {
            try {
                val existingUser = repository.getUserByUsername(user.username)
                if (existingUser != null) {
                    _registerResult.value = AuthResult.Error("Username sudah digunakan!")
                    return@launch
                }

                repository.insert(user)
                _registerResult.value = AuthResult.Success(user)
            } catch (e: Exception) {
                _registerResult.value = AuthResult.Error(e.message ?: "Terjadi kesalahan")
            }
        }
    }

    fun login(username: String, password: String) {
        viewModelScope.launch {
            try {
                val user = repository.login(username, password)
                if (user != null) {
                    _loginResult.value = AuthResult.Success(user)
                } else {
                    _loginResult.value = AuthResult.Error("Username atau password salah!")
                }
            } catch (e: Exception) {
                _loginResult.value = AuthResult.Error(e.message ?: "Terjadi kesalahan")
            }
        }
    }

    sealed class AuthResult {
        data class Success(val user: User) : AuthResult()
        data class Error(val message: String) : AuthResult()
    }
}