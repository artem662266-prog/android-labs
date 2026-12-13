package com.example.techstore.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.techstore.ui.screens.HomeScreen
import com.example.techstore.ui.screens.FavoritesScreen
import com.example.techstore.ui.screens.product.ProductRoute

@Composable
fun AppNavigation() {
    val nav = rememberNavController()
    NavHost(navController = nav, startDestination = Home) {
        composable<Home> {
            HomeScreen(
                onSelect = { id -> nav.navigate(ProductDetails(id)) },
                onFavorites = { nav.navigate(Favorites) }
            )
        }
        composable<Favorites> {
            FavoritesScreen(onBack = { nav.popBackStack() })
        }
        composable<ProductDetails> {
            ProductRoute(onBack = { nav.popBackStack() })
        }
    }
}
