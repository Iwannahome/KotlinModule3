package com.example.lifecycleapp

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel

/**
 * Хранит значение счётчика. ViewModel переживает пересоздание Activity
 * (например, при повороте экрана), поэтому значение не сбрасывается.
 */
class CounterViewModel : ViewModel() {

    var count by mutableIntStateOf(0)
        private set

    fun increment() {
        count++
    }
}
