package com.example.todolist

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.material3.MaterialTheme
import com.example.todolist.data.local.TodoJsonDataSource
import com.example.todolist.data.repository.TodoRepositoryImpl
import com.example.todolist.domain.usecase.GetTodosUseCase
import com.example.todolist.domain.usecase.ToggleTodoUseCase
import com.example.todolist.navigation.AppNavGraph
import com.example.todolist.presentation.viewmodel.TodoViewModel

class MainActivity : ComponentActivity() {

    // Здесь собираются зависимости: Data -> Domain -> Presentation
    private val viewModel: TodoViewModel by viewModels {
        val repository = TodoRepositoryImpl(TodoJsonDataSource(applicationContext))
        TodoViewModel.getViewModelFactory(
            getTodosUseCase = GetTodosUseCase(repository),
            toggleTodoUseCase = ToggleTodoUseCase(repository)
        )
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MaterialTheme {
                AppNavGraph(viewModel = viewModel)
            }
        }
    }
}
