package com.example.lifecycleapp

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.windowsizeclass.WindowWidthSizeClass
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController

private const val ROUTE_HOME = "home"
private const val ROUTE_DETAILS = "details"

/** Задание 5: NavHost с двумя экранами "Home" и "Details". */
@Composable
fun AdaptiveApp(windowSize: WindowWidthSizeClass) {
    val navController = rememberNavController()

    NavHost(navController = navController, startDestination = ROUTE_HOME) {
        composable(ROUTE_HOME) {
            HomeScreen(
                windowSize = windowSize,
                onOpenDetails = { navController.navigate(ROUTE_DETAILS) }
            )
        }
        composable(ROUTE_DETAILS) {
            DetailsScreen(onBack = { navController.popBackStack() })
        }
    }
}

/**
 * Задание 6: макет зависит от класса ширины окна.
 * Compact — одна колонка, Medium и Expanded — две колонки.
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(
    windowSize: WindowWidthSizeClass,
    onOpenDetails: () -> Unit,
    viewModel: CounterViewModel = viewModel()
) {
    Scaffold(topBar = { TopAppBar(title = { Text("Home") }) }) { padding ->
        when (windowSize) {
            WindowWidthSizeClass.Compact -> CompactLayout(
                count = viewModel.count,
                onIncrement = viewModel::increment,
                onOpenDetails = onOpenDetails,
                padding = padding
            )

            WindowWidthSizeClass.Medium,
            WindowWidthSizeClass.Expanded -> TwoColumnLayout(
                widthName = if (windowSize == WindowWidthSizeClass.Medium) "Medium" else "Expanded",
                count = viewModel.count,
                onIncrement = viewModel::increment,
                onOpenDetails = onOpenDetails,
                padding = padding
            )

            else -> CompactLayout(
                count = viewModel.count,
                onIncrement = viewModel::increment,
                onOpenDetails = onOpenDetails,
                padding = padding
            )
        }
    }
}

/** Одна колонка для телефонов. */
@Composable
private fun CompactLayout(
    count: Int,
    onIncrement: () -> Unit,
    onOpenDetails: () -> Unit,
    padding: PaddingValues
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(padding)
            .padding(20.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Text("Макет: Compact (одна колонка)", style = MaterialTheme.typography.labelLarge)
        CounterPanel(count = count, onIncrement = onIncrement)
        Button(onClick = onOpenDetails) { Text("Открыть Details") }
    }
}

/** Две колонки для планшетов и широких окон: счётчик слева, навигация справа. */
@Composable
private fun TwoColumnLayout(
    widthName: String,
    count: Int,
    onIncrement: () -> Unit,
    onOpenDetails: () -> Unit,
    padding: PaddingValues
) {
    Row(
        modifier = Modifier
            .fillMaxSize()
            .padding(padding)
            .padding(20.dp),
        horizontalArrangement = Arrangement.spacedBy(20.dp)
    ) {
        Column(modifier = Modifier.weight(1f)) {
            CounterPanel(count = count, onIncrement = onIncrement)
        }
        Column(
            modifier = Modifier.weight(1f),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Text("Макет: $widthName (две колонки)", style = MaterialTheme.typography.labelLarge)
            Text("Правая колонка: описание и переход на второй экран.")
            Button(onClick = onOpenDetails) { Text("Открыть Details") }
        }
    }
}

@Composable
fun CounterPanel(count: Int, onIncrement: () -> Unit) {
    Card(modifier = Modifier.fillMaxWidth()) {
        Column(
            modifier = Modifier.padding(20.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Text("Счётчик", style = MaterialTheme.typography.titleLarge)
            Text("$count", style = MaterialTheme.typography.displayMedium)
            Button(onClick = onIncrement) { Text("Увеличить") }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DetailsScreen(onBack: () -> Unit) {
    Scaffold(topBar = { TopAppBar(title = { Text("Details") }) }) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(20.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Text("Экран подробной информации. Переход выполнен с помощью Navigation Compose.")
            Button(onClick = onBack) { Text("Назад") }
        }
    }
}
