package com.example.simpletodolist.domain.usecase

import com.example.simpletodolist.domain.model.TodoItem
import com.example.simpletodolist.domain.repository.TodoRepository

class GetTodosUseCase(private val repository: TodoRepository) {
    suspend operator fun invoke(): List<TodoItem> = repository.getTodos()
}