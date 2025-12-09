package com.example.ecommerce.navigation
import ProfileViewModel
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.ecommerce.model.ProductModel
import com.example.ecommerce.screens.DetailsScreen
import com.example.ecommerce.screens.LoginScreen
import com.example.ecommerce.screens.MainScreen
import com.example.ecommerce.screens.SignUpScreen
import com.example.ecommerce.viewmodel.CartViewModel
import com.example.ecommerce.viewmodel.ProductViewModel
import com.example.ecommerce.viewmodel.ThemeViewModel
import com.google.firebase.Firebase
import com.google.firebase.auth.auth

@Composable
fun Navigation(){
    val navController = rememberNavController()
    val isLoggedIn = Firebase.auth.currentUser != null
    val firstPage = if (isLoggedIn) "main" else "auth"

    val productViewModel: ProductViewModel = viewModel()
    val cartViewModel: CartViewModel = viewModel()
    val themeViewModel: ThemeViewModel = viewModel()
    val profileViewModel: ProfileViewModel = viewModel()

    productViewModel.loadProducts()

    NavHost(navController = navController, startDestination = firstPage) {
        composable("auth") {
            SignUpScreen(navController)
        }
        composable("login") {
            LoginScreen(navController)
        }
        composable("main") {
            MainScreen(navController,cartViewModel,themeViewModel, profileViewModel = profileViewModel)
        }
        composable("details/{id}") { backStackEntry ->
            val id = backStackEntry.arguments?.getString("id")?.toIntOrNull()
//            val productViewModel: ProductViewModel = viewModel()
            val product = productViewModel.products.find { it.id == id }
            DetailsScreen(product = product,navController,cartViewModel,themeViewModel)

        }
    }

}