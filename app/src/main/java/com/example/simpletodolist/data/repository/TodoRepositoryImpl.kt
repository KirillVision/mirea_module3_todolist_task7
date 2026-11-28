package com.example.simpletodolist.data.repository

import com.example.simpletodolist.data.local.TodoJsonDataSource
import com.example.simpletodolist.domain.model.TodoItem
import com.example.simpletodolist.domain.repository.TodoRepository

class TodoRepositoryImpl(
    private val dataSource: TodoJsonDataSource
) : TodoRepository {

    private var cachedTodos: MutableList<TodoItem>? = null

    override suspend fun getTodos(): List<TodoItem> {
        if (cachedTodos == null) {
            cachedTodos = dataSource.getTodos().map { dto ->
                TodoItem(
                    id = dto.id,
                    title = dto.title,
                    description = dto.description,
                    isCompleted = dto.isCompleted
                )
            }.toMutableList()
        }
        return cachedTodos!!.toList()
    }

    override suspend fun toggleTodo(id: Int) {
        val list = cachedTodos ?: return
        val index = list.indexOfFirst { it.id == id }
        if (index != -1) {
            val item = list[index]
            list[index] = item.copy(isCompleted = !item.isCompleted)
        }
    }
}