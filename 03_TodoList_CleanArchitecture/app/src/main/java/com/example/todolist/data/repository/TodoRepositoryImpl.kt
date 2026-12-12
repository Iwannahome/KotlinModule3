package com.example.todolist.data.repository

import com.example.todolist.data.local.TodoJsonDataSource
import com.example.todolist.domain.model.TodoItem
import com.example.todolist.domain.repository.TodoRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.sync.Mutex
import kotlinx.coroutines.sync.withLock
import kotlinx.coroutines.withContext

/**
 * Реализация репозитория-заглушки. Задачи один раз читаются из JSON и хранятся в памяти,
 * поэтому переключение статуса выполняется локально (в файл изменения не записываются).
 */
class TodoRepositoryImpl(
    private val dataSource: TodoJsonDataSource
) : TodoRepository {

    private val mutex = Mutex()
    private var cache: List<TodoItem>? = null

    override suspend fun getTodos(): List<TodoItem> = mutex.withLock { loadIfNeeded() }

    override suspend fun toggleTodo(id: Int) {
        mutex.withLock {
            cache = loadIfNeeded().map { todo ->
                if (todo.id == id) todo.copy(isCompleted = !todo.isCompleted) else todo
            }
        }
    }

    private suspend fun loadIfNeeded(): List<TodoItem> {
        cache?.let { return it }
        val loaded = withContext(Dispatchers.IO) {
            dataSource.getTodos().map { it.toDomain() }
        }
        cache = loaded
        return loaded
    }
}
