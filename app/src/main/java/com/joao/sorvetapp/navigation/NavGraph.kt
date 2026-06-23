package com.joao.sorvetapp.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import com.joao.sorvetapp.ui.screens.AddProductScreen
import com.joao.sorvetapp.ui.screens.CommunityScreen
import com.joao.sorvetapp.ui.screens.EditProductScreen
import com.joao.sorvetapp.ui.screens.HomeScreen
import com.joao.sorvetapp.ui.screens.ProductListScreen
import com.joao.sorvetapp.viewmodel.ProductViewModel

sealed class Screen(val route: String) {
    data object Home : Screen("home")
    data object Products : Screen("products")
    data object AddProduct : Screen("products/add")
    data object EditProduct : Screen("products/edit/{productId}") {
        fun createRoute(productId: Int) = "products/edit/$productId"
    }
    data object Community : Screen("community")
}

@Composable
fun NavGraph(
    navController: NavHostController,
    viewModel: ProductViewModel
) {
    NavHost(
        navController = navController,
        startDestination = Screen.Home.route
    ) {
        composable(Screen.Home.route) {
            HomeScreen(
                onNavigateToProducts = {
                    navController.navigate(Screen.Products.route)
                },
                onNavigateToCommunity = {
                    navController.navigate(Screen.Community.route)
                }
            )
        }

        composable(Screen.Products.route) {
            ProductListScreen(
                viewModel = viewModel,
                onNavigateBack = { navController.popBackStack() },
                onNavigateToAdd = {
                    navController.navigate(Screen.AddProduct.route)
                },
                onNavigateToEdit = { productId ->
                    navController.navigate(Screen.EditProduct.createRoute(productId))
                }
            )
        }

        composable(Screen.AddProduct.route) {
            AddProductScreen(
                viewModel = viewModel,
                onNavigateBack = { navController.popBackStack() }
            )
        }

        composable(
            route = Screen.EditProduct.route,
            arguments = listOf(
                navArgument("productId") { type = NavType.IntType }
            )
        ) { backStackEntry ->
            val productId = backStackEntry.arguments?.getInt("productId") ?: return@composable
            EditProductScreen(
                productId = productId,
                viewModel = viewModel,
                onNavigateBack = { navController.popBackStack() }
            )
        }

        composable(Screen.Community.route) {
            CommunityScreen(
                viewModel = viewModel,
                onNavigateBack = { navController.popBackStack() }
            )
        }
    }
}
