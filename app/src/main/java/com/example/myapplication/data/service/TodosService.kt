package com.example.myapplication.data.service

import com.example.myapplication.data.module.Todo
import com.example.myapplication.data.module.TodosResponse
import com.example.myapplication.data.module.UpdateTodoRequest
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.Header
import retrofit2.http.PATCH
import retrofit2.http.Path

interface TodosService {
    @GET("todos/records")
    suspend fun getTodos(@Header("Authorization")authHeader: String): TodosResponse

    @GET("todos/records/{id}")
    suspend fun getTodoById(
        @Header("Authorization") authHeader: String,
        @Path("id") id: String
    ): Todo

    @PATCH("todos/records/{id}")
    suspend fun updateTodo(
        @Header("Authorization") authHeader: String,
        @Path("id") id: String,
        @Body request: Todo
    ): Todo
}