package com.example.filmajanlo.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.LocalContext
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.filmajanlo.ui.screens.AddMovieScreen
import com.example.filmajanlo.ui.screens.HomeScreen
import com.example.filmajanlo.ui.screens.MovieDetailScreen


@Composable
fun NavGraph() {
    val navController = rememberNavController()
    val context = LocalContext.current

    NavHost(navController, startDestination = "home") {
        composable("home") {
            HomeScreen(navController, context)
        }
        composable("addMovie") {
            AddMovieScreen(navController, context)
        }

        composable("detail/{index}") { backStackEntry ->
            val index = backStackEntry.arguments?.getString("index")?.toIntOrNull() ?: -1
            MovieDetailScreen(navController, context, index)
        }
    }
}
