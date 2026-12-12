# Lifecycle Adaptive App (задания 3–6)

| Задание | Реализация |
|---------|-----------|
| 3. Жизненный цикл | `MainActivity`: `onCreate/onStart/onResume/onPause/onStop/onDestroy` с `Log.d(TAG, ...)`, `TAG = "LifecycleDemo"` |
| 4. ViewModel | `CounterViewModel` (счётчик в `mutableIntStateOf`, метод `increment()`); значение сохраняется при повороте |
| 5. Навигация | `AdaptiveApp`: `NavHost` с маршрутами `home` и `details`, `navController.navigate(...)` / `popBackStack()` |
| 6. Адаптивность | `calculateWindowSizeClass` в `setContent`, `HomeScreen(windowSize)` с `when`: Compact — одна колонка, Medium/Expanded — две |

Запуск: открыть папку в Android Studio (JDK 17), дождаться Gradle Sync, выбрать эмулятор API 26+ (для задания 6 — Resizable) и нажать Run.
Logcat: фильтр `LifecycleDemo`.
