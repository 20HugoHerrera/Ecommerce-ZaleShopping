package com.example.foodmarket

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import com.example.foodmarket.navigation.AppNavigation
import com.example.foodmarket.ui.home.HomeScreen
import com.example.foodmarket.ui.home.HomeViewModel
import com.example.foodmarket.ui.theme.FoodMarketTheme
import com.google.firebase.auth.FirebaseAuth

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            FoodMarketTheme {
                AppNavigation() // Inicia la app con la navegación (Login, Register, Home)
            }
        }
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun FoodMarketPreview() {
    FoodMarketTheme {
        AppNavigation()
    }
}


@Composable
fun MainScreen(
    navController: NavHostController,
    viewModel: HomeViewModel = viewModel()
) {
    HomeScreen(
        viewModel = viewModel,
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

