package com.example.todolist.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.todolist.presentation.ui.screen.TodoDetailScreen
import com.example.todolist.presentation.ui.screen.TodoListScreen
import com.example.todolist.presentation.viewmodel.TodoViewModel

object Routes {
    const val LIST = "list"
    const val ARG_ID = "id"
    const val DETAIL = "detail/{$ARG_ID}"

    fun detail(id: Int) = "detail/$id"
}

@Composable
fun AppNavGraph(
    viewModel: TodoViewModel,
    navController: NavHostController = rememberNavController()
) {
    val todos by viewModel.todos.collectAsStateWithLifecycle()

    NavHost(navController = navController, startDestination = Routes.LIST) {
        composable(Routes.LIST) {
            TodoListScreen(
                todos = todos,
                onToggle = viewModel::onToggle,
                onTodoClick = { id -> navController.navigate(Routes.detail(id)) }
            )
        }
        composable(
            route = Routes.DETAIL,
            arguments = listOf(navArgument(Routes.ARG_ID) { type = NavType.IntType })
        ) { backStackEntry ->
            val id = backStackEntry.arguments?.getInt(Routes.ARG_ID)
            TodoDetailScreen(
                todo = todos.firstOrNull { it.id == id },
                onBack = { navController.popBackStack() }
            )
        }
    }
}
