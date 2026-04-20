package com.example.e_commerce

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.ShoppingCart
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.navigation.NavDestination.Companion.hierarchy
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.NavType
import androidx.navigation.compose.*
import androidx.navigation.navArgument
import com.example.e_commerce.ui.CartScreen
import com.example.e_commerce.ui.CheckoutSuccessScreen
import com.example.e_commerce.ui.ProductDetailScreen
import com.example.e_commerce.ui.ProductListScreen
import com.example.e_commerce.ui.theme.EcommerceTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            EcommerceTheme {
                EcommerceApp()
            }
        }
    }
}

@Composable
fun EcommerceApp() {
    val navController = rememberNavController()
    val items = listOf(
        Screen.ProductList,
        Screen.Cart
    )

    Scaffold(
        bottomBar = {
            val navBackStackEntry by navController.currentBackStackEntryAsState()
            val currentDestination = navBackStackEntry?.destination
            // Hide bottom bar on success screen
            if (currentDestination?.route != Screen.CheckoutSuccess.route) {
                NavigationBar {
                    items.forEach { screen ->
                        val isSelected = currentDestination?.hierarchy?.any { it.route == screen.route } == true
                        NavigationBarItem(
                            icon = { Icon(if (screen == Screen.ProductList) Icons.Default.Home else Icons.Default.ShoppingCart, contentDescription = null) },
                            label = { Text(screen.title) },
                            selected = isSelected,
                            onClick = {
                                navController.navigate(screen.route) {
                                    popUpTo(navController.graph.findStartDestination().id) {
                                        saveState = true
                                    }
                                    launchSingleTop = true
                                    restoreState = true
                                }
                            }
                        )
                    }
                }
            }
        }
    ) { innerPadding ->
        NavHost(
            navController = navController,
            startDestination = Screen.ProductList.route,
            modifier = Modifier.padding(innerPadding)
        ) {
            composable(Screen.ProductList.route) {
                ProductListScreen(
                    onProductClick = { productId ->
                        navController.navigate("product_detail/$productId")
                    }
                )
            }
            composable(Screen.Cart.route) {
                CartScreen(
                    onCheckout = {
                        navController.navigate(Screen.CheckoutSuccess.route)
                    }
                )
            }
            composable(Screen.CheckoutSuccess.route) {
                CheckoutSuccessScreen(
                    onReturnHome = {
                        navController.navigate(Screen.ProductList.route) {
                            popUpTo(Screen.ProductList.route) { inclusive = true }
                        }
                    }
                )
            }
            composable(
                route = "product_detail/{productId}",
                arguments = listOf(navArgument("productId") { type = NavType.IntType })
            ) { backStackEntry ->
                val productId = backStackEntry.arguments?.getInt("productId") ?: return@composable
                ProductDetailScreen(
                    productId = productId,
                    onBack = { navController.popBackStack() }
                )
            }
        }
    }
}

sealed class Screen(val route: String, val title: String) {
    object ProductList : Screen("product_list", "Shop")
    object Cart : Screen("cart", "Cart")
    object CheckoutSuccess : Screen("checkout_success", "Success")
}
