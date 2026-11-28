package com.example.myapplication.ui.theme.viewModule

import android.util.Log
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.myapplication.data.module.LoginQuest
import com.example.myapplication.data.module.Todo
import com.example.myapplication.data.module.TodosResponse
import com.example.myapplication.data.module.UpdateTodoRequest
import com.example.myapplication.data.service.RetrofitClient
import com.example.myapplication.data.service.TokenDataStore
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class TodoViewModel: ViewModel() {

    private val _todo = MutableStateFlow<List<Todo>>(listOf())
    private val _errorMessage = MutableStateFlow<String?>(null)
    val errorMessage: StateFlow<String?> = _errorMessage.asStateFlow()
    private val _updateSuccess = MutableStateFlow(false)
    val updateSuccess: StateFlow<Boolean> = _updateSuccess.asStateFlow()
    val todos: StateFlow<List<Todo>> = _todo
    fun getTodo() {
        viewModelScope.launch {
            try {

               // val auth = RetrofitClient.auth.login(loginRequest)

               // val todos = RetrofitClient.todos.getTodos(auth.token)
                //val token = auth.token
                //TokenDataStore.saveToken(token)
                //Log.d("TokenManager", "Токен успешно сохранен!")

                val savedToken = TokenDataStore.getToken()
                if (savedToken != null) {
                    val todos = RetrofitClient.todos.getTodos(savedToken)

                    for (todo in todos.items)
                        Log.d(
                            "TodosViewModel", "id - ${todo.id}\n " +
                                    "todo - ${todo.todo}\n " +
                                    "completed -${todo.completed}\n " +
                                    "created - ${todo.created}\n " +
                                    "updated - ${todo.updated}"
                            )
                    }
                }  catch (ex: Exception){ Log.e("TodoViewModule","${ex.message}") }
            }
        }
    fun loadTodo(){
        viewModelScope.launch {
            try {
                val savedToken = TokenDataStore.getToken()
                if (savedToken != null) {
                    val todos = RetrofitClient.todos.getTodos(savedToken)
                    _todo.value = todos.items
                }
            }catch (ex: Exception){
                Log.e("viewModelScope", "${ex.message}")
            }
        }
    }
//    fun updateTodo(id: String, newTitle: String, newCompleted: Boolean) {
//        viewModelScope.launch {
//            try {
//                val savedToken = TokenDataStore.getToken()
//                if (savedToken != null) {
//                    val request = UpdateTodoRequest(todo = newTitle, completed = newCompleted )
//                    RetrofitClient.todos.updateTodo(
//                        authHeader = savedToken,
//                        id = id,
//                        request = request
//                    )
//                    loadTodo()
//                    _updateSuccess.value = true
//                }
//            } catch (ex: Exception) {
//                Log.e("TodoViewModel", "Ошибка обновления: ${ex.message}")
//                _errorMessage.value = "Не удалось сохранить изменения"
//            }
//        }
//    }

    fun resetUpdateState() {
        _updateSuccess.value = false
        _errorMessage.value = null
    }
}