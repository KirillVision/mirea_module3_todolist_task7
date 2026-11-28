package com.example.simpletodolist.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.simpletodolist.presentation.ui.screen.TodoDetailScreen
import com.example.simpletodolist.presentation.ui.screen.TodoListScreen
import com.example.simpletodolist.presentation.viewmodel.TodoViewModel

@Composable
fun AppNavGraph(
    viewModel: TodoViewModel,
    modifier: Modifier = Modifier
) {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = "list",
        modifier = modifier
    ) {
        composable("list") {
            TodoListScreen(
                viewModel = viewModel,
                onTodoClick = { id ->
                    navController.navigate("detail/$id")
                }
            )
        }
        composable(
            route = "detail/{todoId}",
            arguments = listOf(navArgument("todoId") { type = NavType.IntType })
        ) { backStackEntry ->
            val todoId = backStackEntry.arguments?.getInt("todoId") ?: -1
            val todo = viewModel.getTodoById(todoId)
            TodoDetailScreen(
                todo = todo,
                onBackClick = { navController.popBackStack() }
            )
        }
    }
}