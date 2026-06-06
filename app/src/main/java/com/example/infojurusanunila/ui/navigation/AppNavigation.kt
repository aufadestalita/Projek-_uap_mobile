package com.example.infojurusanunila.ui.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.infojurusanunila.ui.screen.DetailScreen
import com.example.infojurusanunila.ui.screen.HomeScreen
import com.example.infojurusanunila.ui.viewmodel.FakultasViewModel

// Route constants — hindari typo dengan konstanta
object Routes {
    const val HOME = "home"
    const val DETAIL = "detail/{fakultasId}"
    fun detailRoute(id: Int) = "detail/$id"
}

@Composable
fun AppNavigation(viewModel: FakultasViewModel) {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = Routes.HOME
    ) {
        composable(Routes.HOME) {
            HomeScreen(
                viewModel = viewModel,
                onFakultasClick = { fakultasId ->
                    navController.navigate(Routes.detailRoute(fakultasId))
                }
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