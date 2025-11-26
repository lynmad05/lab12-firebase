package com.tecsup.semana12medina.auth

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.tecsup.semana12medina.ui.screens.HomeScreen
import com.tecsup.semana12medina.ui.screens.LoginScreen
import com.tecsup.semana12medina.ui.screens.RegisterScreen

// Definiciones de las pantallas (Destinos)
object Destinations {
    const val LOGIN = "login"
    const val REGISTER = "register"
    const val HOME = "home"
}

// ------------------ FUNCIÓN PRINCIPAL DE LA APP ------------------
@Composable
fun AuthApp() {
    // Crea y recuerda el NavController, que gestiona el back stack y la navegación
    val navController = rememberNavController()

    // Llama al gráfico de navegación principal
    AuthNavGraph(navController)
}

// ------------------ GRAFO DE NAVEGACIÓN ------------------
@Composable
fun AuthNavGraph(navController: NavHostController) {
    NavHost(
        navController = navController,
        startDestination = Destinations.LOGIN
    ) {
        // ------------------ 1. Pantalla de LOGIN ------------------
        composable(Destinations.LOGIN) {
            LoginScreen(
                onNavigateToRegister = {
                    navController.navigate(Destinations.REGISTER)
                },
                onLoginSuccess = {
                    navController.navigate(Destinations.HOME) {
                        popUpTo(Destinations.LOGIN) { inclusive = true }
                    }
                }
            )
        }

        // ------------------ 2. Pantalla de REGISTRO ------------------
        composable(Destinations.REGISTER) {
            RegisterScreen(
                onRegisterSuccess = {
                    navController.navigate(Destinations.HOME) {
                        popUpTo(Destinations.LOGIN) { inclusive = true }
                    }
                },
                onNavigateBack = {
                    navController.popBackStack()
                }
            )
        }

        // ------------------ 3. Pantalla HOME (Principal) ------------------
        composable(Destinations.HOME) {
            HomeScreen(
                onLogout = {
                    navController.navigate(Destinations.LOGIN) {
                        popUpTo(Destinations.HOME) { inclusive = true }
                    }
                }
            )
        }
    }
}