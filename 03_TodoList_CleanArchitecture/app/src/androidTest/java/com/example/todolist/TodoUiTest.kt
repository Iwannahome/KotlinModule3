package com.example.todolist

import androidx.compose.ui.test.assertIsOff
import androidx.compose.ui.test.assertIsOn
import androidx.compose.ui.test.hasTestTag
import androidx.compose.ui.test.hasText
import androidx.compose.ui.test.isOff
import androidx.compose.ui.test.isOn
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import androidx.compose.ui.test.onNodeWithContentDescription
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import org.junit.Before
import org.junit.Rule
import org.junit.Test

class TodoUiTest {

    @get:Rule
    val composeRule = createAndroidComposeRule<MainActivity>()

    // Задачи читаются из JSON и попадают на экран асинхронно — ждём их появления
    @Before
    fun waitForTodos() {
        composeRule.waitUntil(timeoutMillis = 5_000) {
            composeRule.onAllNodes(hasText("Купить молоко")).fetchSemanticsNodes().isNotEmpty()
        }
    }

    private fun waitForChecked(tag: String, checked: Boolean) {
        composeRule.waitUntil(timeoutMillis = 5_000) {
            composeRule
                .onAllNodes(hasTestTag(tag) and (if (checked) isOn() else isOff()))
                .fetchSemanticsNodes()
                .isNotEmpty()
        }
    }

    // UI-тест 1: отображаются все 3 задачи из JSON
    @Test
    fun allThreeTodosFromJsonAreDisplayed() {
        composeRule.onNodeWithText("Купить молоко").assertExists()
        composeRule.onNodeWithText("Позвонить маме").assertExists()
        composeRule.onNodeWithText("Сделать ДЗ по Android").assertExists()
    }

    // UI-тест 2: чекбокс переключает статус
    @Test
    fun checkboxTogglesStatus() {
        // задача 1 изначально не выполнена
        composeRule.onNodeWithTag("todo_checkbox_1").assertIsOff()
        composeRule.onNodeWithTag("todo_checkbox_1").performClick()
        waitForChecked("todo_checkbox_1", true)
        composeRule.onNodeWithTag("todo_checkbox_1").assertIsOn()

        // повторное нажатие возвращает статус обратно
        composeRule.onNodeWithTag("todo_checkbox_1").performClick()
        waitForChecked("todo_checkbox_1", false)
        composeRule.onNodeWithTag("todo_checkbox_1").assertIsOff()

        // задача 2 изначально выполнена
        composeRule.onNodeWithTag("todo_checkbox_2").assertIsOn()
        composeRule.onNodeWithTag("todo_checkbox_2").performClick()
        waitForChecked("todo_checkbox_2", false)
    }

    // UI-тест 3: навигация List -> Detail -> List
    @Test
    fun navigationListToDetailAndBack() {
        composeRule.onNodeWithText("TodoList").assertExists()

        composeRule.onNodeWithText("Купить молоко").performClick()
        composeRule.waitForIdle()
        composeRule.onNodeWithText("Детали задачи").assertExists()
        composeRule.onNodeWithText("2 литра, обезжиренное").assertExists()
        composeRule.onNodeWithText("Не выполнено").assertExists()

        composeRule.onNodeWithContentDescription("Назад").performClick()
        composeRule.waitForIdle()
        composeRule.onNodeWithText("TodoList").assertExists()
        composeRule.onNodeWithText("Позвонить маме").assertExists()
    }
}
