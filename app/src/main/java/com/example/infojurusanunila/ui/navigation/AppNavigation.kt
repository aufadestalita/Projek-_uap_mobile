package com.example.infojurusanunila.ui.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.infojurusanunila.ui.screen.DetailScreen
import com.example.infojurusanunila.ui.screen.FavoriteScreen
import com.example.infojurusanunila.ui.screen.HomeScreen
import com.example.infojurusanunila.ui.screen.SplashScreen
import com.example.infojurusanunila.ui.viewmodel.FakultasViewModel

// Route constants
object Routes {
    const val SPLASH = "splash"
    const val HOME = "home"
    const val FAVORITE = "favorite"
    const val DETAIL = "detail/{fakultasId}"
    fun detailRoute(id: Int) = "detail/$id"
}

@Composable
fun AppNavigation(viewModel: FakultasViewModel) {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = Routes.SPLASH
    ) {
        composable(Routes.SPLASH) {
            SplashScreen(onNavigateToHome = {
                navController.navigate(Routes.HOME) {
                    popUpTo(Routes.SPLASH) { inclusive = true }
                }
            })
        }

        composable(Routes.HOME) {
            HomeScreen(
                viewModel = viewModel,
                onFakultasClick = { fakultasId ->
                    navController.navigate(Routes.detailRoute(fakultasId))
                },
                onNavigateToFavorites = {
                    navController.navigate(Routes.FAVORITE)
                }
            )
        }

        composable(Routes.FAVORITE) {
            FavoriteScreen(
                viewModel = viewModel,
                onFakultasClick = { fakultasId ->
                    navController.navigate(Routes.detailRoute(fakultasId))
                },
                onBack = { navController.popBackStack() }
            )
        }

        composable(
            route = Routes.DETAIL,
            arguments = listOf(navArgument("fakultasId") { type = NavType.IntType })
        ) { backStackEntry ->
            val id = backStackEntry.arguments?.getInt("fakultasId") ?: return@composable
            DetailScreen(
                viewModel = viewModel,
                fakultasId = id,
                onBack = { navController.popBackStack() }
            )
        }
    }
}
