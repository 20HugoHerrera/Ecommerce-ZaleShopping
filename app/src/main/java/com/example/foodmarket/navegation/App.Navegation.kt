package com.example.foodmarket.navigation

import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.foodmarket.ui.auth.LoginScreen
import com.example.foodmarket.ui.auth.RegisterScreen
import com.example.foodmarket.ui.home.*
import com.google.firebase.auth.FirebaseAuth
import androidx.compose.runtime.collectAsState

@Composable
fun AppNavigation() {
    val navController = rememberNavController()
    val homeViewModel: HomeViewModel = viewModel()
    val cartViewModel: CartViewModel = viewModel()

    NavHost(
        navController = navController,
        startDestination = "login"
    ) {
        composable("login") {
            LoginScreen(
                onNavigateToRegister = { navController.navigate("register") },
                onNavigateToHome = { navController.navigate("home") }
            )
        }

        composable("register") {
            RegisterScreen(
                onNavigateToLogin = { navController.popBackStack("login", inclusive = false) }
            )
        }

        composable("home") {
            HomeScreen(
                viewModel = homeViewModel,
                onLogout = {
                    FirebaseAuth.getInstance().signOut()
                    navController.navigate("login") {
                        popUpTo("home") { inclusive = true }
                    }
                },
                onProductClick = { product ->
                    navController.navigate("detalle/${product.id}")
                },
                onGoToCart = {
                    navController.navigate("carrito")
                }
            )
        }

        composable("detalle/{id}") { backStackEntry ->
            val id = backStackEntry.arguments?.getString("id")
            val product = homeViewModel.products.collectAsState().value.find { it.id == id }

            product?.let {
                ProductDetailScreen(
                    product = it,
                    onBack = { navController.popBackStack() },
                    onAddToCart = { cartViewModel.addToCart(it) }
                )
            }
        }

        composable("carrito") {
            CartScreen(
                cartViewModel = cartViewModel,
                onBack = { navController.popBackStack() }
            )
        }
    }
}

