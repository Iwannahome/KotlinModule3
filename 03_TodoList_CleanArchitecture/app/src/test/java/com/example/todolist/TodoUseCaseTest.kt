package com.example.todolist

import com.example.todolist.domain.model.TodoItem
import com.example.todolist.domain.repository.TodoRepository
import com.example.todolist.domain.usecase.GetTodosUseCase
import com.example.todolist.domain.usecase.ToggleTodoUseCase
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

/** Репозиторий-заглушка для изоляции use case-классов от слоя Data. */
class FakeTodoRepository : TodoRepository {
    private val items = mutableListOf(
        TodoItem(1, "Купить молоко", "2 литра, обезжиренное", false),
        TodoItem(2, "Позвонить маме", "Спросить про выходные", true),
        TodoItem(3, "Сделать ДЗ по Android", "Clean Architecture + Compose", false)
    )

    override suspend fun getTodos(): List<TodoItem> = items.toList()

    override suspend fun toggleTodo(id: Int) {
        val index = items.indexOfFirst { it.id == id }
        if (index >= 0) {
            items[index] = items[index].copy(isCompleted = !items[index].isCompleted)
        }
    }
}

class TodoUseCaseTest {

    // Unit-тест 1: GetTodosUseCase возвращает 3 задачи
    @Test
    fun getTodosUseCase_returnsThreeTodos() = runTest {
        val todos = GetTodosUseCase(FakeTodoRepository())()

        assertEquals(3, todos.size)
    }

    // Unit-тест 2: toggleTodo меняет isCompleted
    @Test
    fun toggleTodoUseCase_changesIsCompleted() = runTest {
        val repository = FakeTodoRepository()
        val toggle = ToggleTodoUseCase(repository)

        toggle(1) // false -> true
        assertTrue(repository.getTodos().first { it.id == 1 }.isCompleted)

        toggle(1) // true -> false
        assertFalse(repository.getTodos().first { it.id == 1 }.isCompleted)

        toggle(2) // true -> false
        assertFalse(repository.getTodos().first { it.id == 2 }.isCompleted)
    }
}
