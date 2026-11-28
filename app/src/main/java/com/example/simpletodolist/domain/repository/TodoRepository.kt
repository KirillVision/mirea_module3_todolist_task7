package com.example.simpletodolist.domain.repository

import com.example.simpletodolist.domain.model.TodoItem

interface TodoRepository {
    suspend fun getTodos(): List<TodoItem>
    suspend fun toggleTodo(id: Int)
}