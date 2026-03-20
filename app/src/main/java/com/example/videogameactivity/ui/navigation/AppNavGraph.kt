package com.example.videogameactivity.ui.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.videogameactivity.ui.screens.GameScreen
import com.example.videogameactivity.ui.screens.HomeScreen
import com.example.videogameactivity.ui.screens.ResultScreen
import com.example.videogameactivity.ui.viewmodel.MemoryGameViewModel

object Routes {
    const val HOME = "home"
    const val GAME = "game"
    const val RESULT = "result"
}

@Composable
fun AppNavGraph(
    viewModel: MemoryGameViewModel = viewModel()
) {
    val navController = rememberNavController()
    val state by viewModel.uiState.collectAsState()

    NavHost(
        navController = navController,
        startDestination = Routes.HOME
    ) {
        composable(Routes.HOME) {
            HomeScreen(
                onStartGame = { name ->
                    viewModel.setPlayerName(name)
                    viewModel.resetGame()
                    navController.navigate(Routes.GAME)
                }
            )
        }

        composable(Routes.GAME) {
            GameScreen(
                viewModel = viewModel,
                onGameFinished = {
                    navController.navigate(Routes.RESULT)
                }
            )
        }

        composable(Routes.RESULT) {
            ResultScreen(
                playerName = state.playerName,
                attempts = state.attempts,
                onPlayAgain = {
                    viewModel.resetGame()
                    navController.navigate(Routes.GAME) {
                        popUpTo(Routes.HOME)
                    }
                },
                onGoHome = {
                    navController.navigate(Routes.HOME) {
                        popUpTo(Routes.HOME) { inclusive = true }
                    }
                }
            )
        }
    }
}