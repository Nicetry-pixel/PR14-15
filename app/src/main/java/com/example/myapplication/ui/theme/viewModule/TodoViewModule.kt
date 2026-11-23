package com.example.myapplication.ui.theme.viewModule

import android.util.Log
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.myapplication.data.module.LoginQuest
import com.example.myapplication.data.module.Todo
import com.example.myapplication.data.service.RetrofitClient
import com.example.myapplication.data.service.TokenDataStore
import kotlinx.coroutines.launch

class TodoViewModel: ViewModel() {

    var todoo by mutableStateOf<List<Todo>>(emptyList())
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
                    todoo = todos.items
                }
            }catch (ex: Exception){
                Log.e("viewModelScope", "${ex.message}")
            }
        }
    }
    fun updateTodoCompleted(todoId: String, isCompleted: Boolean) {
        todoo = todoo.map { todo ->
            if (todo.id == todoId) {
                todo.copy(completed = isCompleted)
            } else {
                todo
            }
        }
    }
    }