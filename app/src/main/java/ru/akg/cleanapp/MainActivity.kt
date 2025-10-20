package ru.akg.cleanapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import org.koin.androidx.compose.koinViewModel
import ru.akg.cleanapp.details.DetailsScreen
import ru.akg.cleanapp.details.DetailsScreenRoute
import ru.akg.cleanapp.main.MainScreen
import ru.akg.cleanapp.main.MainScreenRoute
import ru.akg.cleanapp.main.vm.MainViewModel
import ru.akg.cleanapp.ui.theme.CleanAppTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            CleanAppTheme {
                Surface(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(start = 16.dp, end = 16.dp),
                    color = MaterialTheme.colorScheme.background
                ) {
                    val navController = rememberNavController()

                    // Настраиваем NavHost с двумя экранами
                    NavHost(navController = navController, startDestination = MainScreenRoute) {
                        composable<MainScreenRoute> {
                            val viewModel: MainViewModel = koinViewModel()
                            val state by viewModel.state.collectAsState()

                            // Слушаем навигационные события от ViewModel
                            LaunchedEffect(Unit) {
                                viewModel.navigationEvent.collect { elementId ->
                                    navController.navigate(DetailsScreenRoute(id = elementId))
                                }
                            }

                            // Передаем состояние и лямбду, а не NavController
                            MainScreen(
                                state = state,
                                onElementClick = { elementId ->
                                    viewModel.onElementClick(elementId)
                                }
                            )
                        }

                        composable<DetailsScreenRoute> {
                            DetailsScreen() // Вызываем экран деталей
                        }
                    }
                }
            }
        }
    }
}
