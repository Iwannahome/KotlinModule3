# TodoList — Clean Architecture (задания 7–8)

Приложение TodoList: три слоя (Presentation, Domain, Data), навигация List → Detail,
заглушка репозитория, читающая задачи из `app/src/main/assets/todos.json`.

## Структура

```
com.example.todolist/
├── data/
│   ├── local/TodoJsonDataSource.kt        чтение JSON из assets
│   ├── repository/TodoRepositoryImpl.kt   реализация TodoRepository, статус меняется локально
│   └── model/TodoItemDto.kt               DTO + маппер в доменную модель
├── domain/
│   ├── model/TodoItem.kt
│   ├── repository/TodoRepository.kt       интерфейс
│   └── usecase/GetTodosUseCase.kt, ToggleTodoUseCase.kt
├── presentation/
│   ├── ui/screen/TodoListScreen.kt, TodoDetailScreen.kt
│   ├── ui/component/TodoItemCard.kt
│   └── viewmodel/TodoViewModel.kt
├── navigation/AppNavGraph.kt
└── MainActivity.kt                        сборка зависимостей и запуск
```

## Тесты

* `app/src/test` — unit-тесты: `GetTodosUseCase` возвращает 3 задачи; `ToggleTodoUseCase` меняет `isCompleted`.
* `app/src/androidTest` — UI-тесты: отображаются 3 задачи из JSON; чекбокс переключает статус;
  навигация List → Detail → List (нужен эмулятор или устройство).

Запуск: открыть папку в Android Studio (JDK 17), дождаться Gradle Sync.
Unit-тесты: ПКМ по `app/src/test` → Run Tests. UI-тесты: ПКМ по `app/src/androidTest` → Run Tests (эмулятор API 26+).
