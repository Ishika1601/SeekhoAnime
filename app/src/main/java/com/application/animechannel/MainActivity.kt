package com.application.animechannel

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.ui.Modifier
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.application.animechannel.presentation.screen.AnimeDetailsScreen
import com.application.animechannel.presentation.screen.MainScreen
import com.application.animechannel.ui.theme.SeekhoAnimeTheme
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge() // For that modern full-screen look
        setContent {
            SeekhoAnimeTheme {
                val navController = rememberNavController()
                NavHost(
                    navController = navController,
                    startDestination = Screen.Main.route,
                    modifier = Modifier.fillMaxSize()
                ) {
                    // 1. MAIN SCREEN
                    composable(route = Screen.Main.route) {
                        MainScreen(
                            onAnimeClick = { animeId ->
                                navController.navigate(Screen.Detail.createRoute(animeId))
                            }
                        )
                    }

                    // 2. DETAIL SCREEN
                    composable(
                        route = Screen.Detail.route,
                        arguments = listOf(navArgument("animeId") { type = NavType.IntType })
                    ) { backStackEntry ->
                        val animeId = backStackEntry.arguments?.getInt("animeId") ?: 0
                        AnimeDetailsScreen(
                            animeId = animeId,
                            onClickBack
                            = { navController.popBackStack() }
                        )
                    }
                }
            }
        }
    }
}

sealed class Screen(val route: String) {
    object Main : Screen("main_screen")
    object Detail : Screen("detail_screen/{animeId}") {
        fun createRoute(animeId: Int) = "detail_screen/$animeId"
    }
}