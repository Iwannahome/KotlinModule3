# Compose Lists Theme (задания 1–2)

**Задание 1** — прокручиваемый список `LazyColumn`: `CardItem` (заголовок, описание, идентификатор изображения),
коллекция `cardList`, `items(...)`, каждый элемент — `Card` с `Row { Image + Column { Text, Text } }`.

**Задание 2** — тема приложения (`ui/theme`):

| Файл | Содержимое |
|------|-----------|
| `Color.kt` | цвета светлой и тёмной схем (роли Material 3) |
| `Theme.kt` | `AppTheme`: `colorScheme`, `typography`, `shapes` |
| `Type.kt` | `Montserrat` из `res/font` и пользовательская `AppTypography` |
| `Shape.kt` | `AppShapes`: small = 12 dp, medium = 20 dp, large = 28 dp |

Шрифты Montserrat (Google Fonts, лицензия SIL OFL) лежат в `app/src/main/res/font`.

Запуск: открыть папку в Android Studio (JDK 17), дождаться Gradle Sync, выбрать эмулятор API 26+ и нажать Run.
