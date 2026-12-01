package com.example.myapplication.ui.theme.viewModule

import android.util.Log
import androidx.compose.runtime.LaunchedEffect
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.myapplication.data.module.LoginQuest
import com.example.myapplication.data.service.RetrofitClient
import com.example.myapplication.data.service.TokenDataStore
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
//class LoginViewModule: ViewModel() {
//
//    fun loginTodo(loginRequest: LoginQuest){
//
//        viewModelScope.launch {
//
//            try {
//
//                val auth = RetrofitClient.auth.login(loginRequest)
//                //val todos = RetrofitClient.todos.getTodos(auth.token)
//                val token = auth.token
//                TokenDataStore.saveToken(token)
//                Log.d("TokenManager", "Токен успешно сохранен!")
//
//            } catch(ex: Exception){
//
//                Log.e("LoginViewModule","${ex.message}")
//            }
//        }
//    }
//}
sealed class LoginUiState {
    object Idle : LoginUiState()
    object Loading : LoginUiState()
    object Success : LoginUiState()
    data class Error(val message: String) : LoginUiState()
}

open class LoginViewModule : ViewModel() {

    private val _uiState = MutableStateFlow<LoginUiState>(LoginUiState.Idle)
    open val uiState: StateFlow<LoginUiState> = _uiState.asStateFlow()

    open fun loginTodo(loginRequest: LoginQuest) {
        viewModelScope.launch {
            _uiState.value = LoginUiState.Loading
            try {
                val auth = RetrofitClient.auth.login(loginRequest)
                val token = auth.token
                TokenDataStore.saveToken(token)
                Log.d("TokenManager", "Токен успешно сохранен!")

                TokenDataStore.saveUserData(
                    firstName = auth.record.firstName,
                    lastName = auth.record.lastName,
                    email = auth.record.email
                )

                _uiState.value = LoginUiState.Success
            } catch (ex: Exception) {
                Log.e("LoginViewModule", "${ex.message}")
                _uiState.value = LoginUiState.Error("Неверный логин или пароль")
            }
        }
    }

    fun clearError() {
        if (_uiState.value is LoginUiState.Error) {
            _uiState.value = LoginUiState.Idle
        }
    }
}
