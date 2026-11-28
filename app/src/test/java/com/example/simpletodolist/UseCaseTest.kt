package com.example.simpletodolist

import com.example.simpletodolist.domain.usecase.GetTodosUseCase
import com.example.simpletodolist.domain.usecase.ToggleTodoUseCase
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class UseCaseTest {

    @Test
    fun getTodosUseCase_returns3Tasks() = runTest {
        val repository = FakeTodoRepository()
        val getTodosUseCase = GetTodosUseCase(repository)

        val result = getTodosUseCase()
        assertEquals(3, result.size)
    }

    @Test
    fun toggleTodoUseCase_changesIsCompleted() = runTest {
        val repository = FakeTodoRepository()
        val toggleTodoUseCase = ToggleTodoUseCase(repository)
        val getTodosUseCase = GetTodosUseCase(repository)

        toggleTodoUseCase(1)
        val updatedTask = getTodosUseCase().first { it.id == 1 }
        assertTrue(updatedTask.isCompleted)
    }
}