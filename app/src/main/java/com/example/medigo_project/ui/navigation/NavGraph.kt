package com.example.medigo_project.ui.navigation

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.*
import androidx.navigation.navArgument
import com.example.medigo_project.ui.screens.auth.ForgotPasswordScreen
import com.example.medigo_project.ui.screens.auth.LoginScreen
import com.example.medigo_project.ui.screens.auth.RegisterScreen
import com.example.medigo_project.ui.screens.cart.CartScreen
import com.example.medigo_project.ui.screens.cart.CheckoutScreen
import com.example.medigo_project.ui.screens.home.HomeScreen
import com.example.medigo_project.ui.screens.home.ProductDetailScreen
import com.example.medigo_project.ui.screens.orders.OrderHistoryScreen
import com.example.medigo_project.ui.screens.profile.ProfileScreen
import com.example.medigo_project.viewmodel.AuthViewModel
import com.example.medigo_project.viewmodel.CartViewModel
import com.example.medigo_project.viewmodel.OrderViewModel
import com.example.medigo_project.viewmodel.ProductViewModel

object Routes {
    const val LOGIN = "login"
    const val REGISTER = "register"
    const val FORGOT_PASSWORD = "forgot_password"
    const val HOME = "home"
    const val PRODUCT_DETAIL = "product_detail/{medicineId}"
    const val CART = "cart"
    const val CHECKOUT = "checkout"
    const val ORDERS = "orders"
    const val PROFILE = "profile"

    fun productDetailRoute(medicineId: String) = "product_detail/$medicineId"
}

@Composable
fun MainAppScreen(
    navController: NavHostController = rememberNavController(),
    authViewModel: AuthViewModel = viewModel(),
    productViewModel: ProductViewModel = viewModel(),
    cartViewModel: CartViewModel = viewModel(),
    orderViewModel: OrderViewModel = viewModel()
) {
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = navBackStackEntry?.destination?.route

    val currentUser by authViewModel.currentUser.collectAsState()
    val cartItems by cartViewModel.cartItems.collectAsState()
    val totalCartCount = cartItems.sumOf { it.quantity }

    val bottomBarRoutes = listOf(Routes.HOME, Routes.CART, Routes.ORDERS, Routes.PROFILE)
    val shouldShowBottomBar = currentRoute in bottomBarRoutes

    Scaffold(
        bottomBar = {
            if (shouldShowBottomBar) {
                BottomNavigationBar(
                    navController = navController,
                    cartItemCount = totalCartCount
                )
            }
        }
    ) { innerPadding ->
        NavHost(
            navController = navController,
            startDestination = if (currentUser != null) Routes.HOME else Routes.LOGIN,
            modifier = Modifier.padding(innerPadding)
        ) {
            // Auth Routes
            composable(Routes.LOGIN) {
                LoginScreen(
                    authViewModel = authViewModel,
                    onLoginSuccess = {
                        navController.navigate(Routes.HOME) {
                            popUpTo(Routes.LOGIN) { inclusive = true }
                        }
                    },
                    onNavigateToRegister = { navController.navigate(Routes.REGISTER) },
                    onNavigateToForgotPassword = { navController.navigate(Routes.FORGOT_PASSWORD) }
                )
            }

            composable(Routes.REGISTER) {
                RegisterScreen(
                    authViewModel = authViewModel,
                    onRegisterSuccess = {
                        navController.navigate(Routes.HOME) {
                            popUpTo(Routes.REGISTER) { inclusive = true }
                        }
                    },
                    onNavigateToLogin = { navController.navigate(Routes.LOGIN) }
                )
            }

            composable(Routes.FORGOT_PASSWORD) {
                ForgotPasswordScreen(
                    authViewModel = authViewModel,
                    onNavigateBack = { navController.popBackStack() }
                )
            }

            // Home & Catalog Routes
            composable(Routes.HOME) {
                HomeScreen(
                    productViewModel = productViewModel,
                    cartViewModel = cartViewModel,
                    authViewModel = authViewModel,
                    onMedicineClick = { medicine ->
                        navController.navigate(Routes.productDetailRoute(medicine.id))
                    },
                    onCartClick = { navController.navigate(Routes.CART) }
                )
            }

            composable(
                route = Routes.PRODUCT_DETAIL,
                arguments = listOf(navArgument("medicineId") { type = NavType.StringType })
            ) { backStackEntry ->
                val medicineId = backStackEntry.arguments?.getString("medicineId") ?: ""
                val medicine = productViewModel.getMedicineById(medicineId)

                if (medicine != null) {
                    ProductDetailScreen(
                        medicine = medicine,
                        cartViewModel = cartViewModel,
                        onNavigateBack = { navController.popBackStack() },
                        onNavigateToCart = { navController.navigate(Routes.CART) }
                    )
                }
            }

            // Cart & Checkout Routes
            composable(Routes.CART) {
                CartScreen(
                    cartViewModel = cartViewModel,
                    onNavigateToCheckout = { navController.navigate(Routes.CHECKOUT) },
                    onNavigateToHome = { navController.navigate(Routes.HOME) }
                )
            }

            composable(Routes.CHECKOUT) {
                CheckoutScreen(
                    cartViewModel = cartViewModel,
                    authViewModel = authViewModel,
                    orderViewModel = orderViewModel,
                    onNavigateBack = { navController.popBackStack() },
                    onOrderPlacedSuccess = {
                        navController.navigate(Routes.ORDERS) {
                            popUpTo(Routes.HOME)
                        }
                    }
                )
            }

            // Orders Route
            composable(Routes.ORDERS) {
                OrderHistoryScreen(
                    orderViewModel = orderViewModel,
                    authViewModel = authViewModel
                )
            }

            // Profile Route
            composable(Routes.PROFILE) {
                ProfileScreen(
                    authViewModel = authViewModel,
                    onNavigateToOrders = { navController.navigate(Routes.ORDERS) },
                    onLogoutSuccess = {
                        navController.navigate(Routes.LOGIN) {
                            popUpTo(0) { inclusive = true }
                        }
                    }
                )
            }
        }
    }
}
