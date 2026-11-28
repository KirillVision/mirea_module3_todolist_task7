package com.example.simpletodolist

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.simpletodolist.data.local.TodoJsonDataSource
import com.example.simpletodolist.data.repository.TodoRepositoryImpl
import com.example.simpletodolist.domain.usecase.GetTodosUseCase
import com.example.simpletodolist.domain.usecase.ToggleTodoUseCase
import com.example.simpletodolist.navigation.AppNavGraph
import com.example.simpletodolist.presentation.viewmodel.TodoViewModel
import com.example.simpletodolist.ui.theme.SimpleTodoListTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        val dataSource = TodoJsonDataSource(applicationContext)
        val repository = TodoRepositoryImpl(dataSource)
        val getTodosUseCase = GetTodosUseCase(repository)
        val toggleTodoUseCase = ToggleTodoUseCase(repository)
        val factory = TodoViewModel.Factory(getTodosUseCase, toggleTodoUseCase)

        setContent {
            SimpleTodoListTheme {
                val viewModel: TodoViewModel = viewModel(factory = factory)
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    AppNavGraph(
                        viewModel = viewModel,
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}