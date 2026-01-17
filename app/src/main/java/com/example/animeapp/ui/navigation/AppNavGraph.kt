package com.example.animeapp.ui.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.animeapp.ui.screen.AnimeListScreen
import com.example.animeapp.ui.screen.FavoritesScreen

@Composable
fun AppNavGraph() {
    val nav = rememberNavController()

    NavHost(navController = nav, startDestination = Routes.TOP) {
        composable(Routes.TOP) {
            AnimeListScreen(
                onOpenFavorites = { nav.navigate(Routes.FAVORITES) }
            )
        }
        composable(Routes.FAVORITES) {
            FavoritesScreen(onBack = { nav.popBackStack() })
        }
    }
}
