package com.manuel.autenticapp.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.manuel.autenticapp.ui.ForgotPasswordScreen
import com.manuel.autenticapp.ui.LoginScreen
import com.manuel.autenticapp.ui.RegisterScreen
import com.manuel.autenticapp.ui.WelcomeScreen
import com.manuel.autenticapp.viewmodel.AuthViewModel

sealed class Screen(val route: String) {
    object Login          : Screen("login")
    object Register       : Screen("register")
    object ForgotPassword : Screen("forgot_password")
    object Welcome        : Screen("welcome")
}

@Composable
fun NavGraph(viewModel: AuthViewModel) {
    val navController = rememberNavController()
    val startDest = if (viewModel.currentUser != null)
        Screen.Welcome.route else Screen.Login.route

    NavHost(navController = navController, startDestination = startDest) {
        composable(Screen.Login.route) {
            LoginScreen(
                viewModel = viewModel,
                onNavigateToRegister = { navController.navigate(Screen.Register.route) },
                onNavigateToForgot   = { navController.navigate(Screen.ForgotPassword.route) },
                onLoginSuccess       = {
                    navController.navigate(Screen.Welcome.route) {
                        popUpTo(Screen.Login.route) { inclusive = true }
                    }
                }
            )
        }
        composable(Screen.Register.route) {
            RegisterScreen(
                viewModel = viewModel,
                onBack = { navController.popBackStack() },
                onRegisterSuccess = {
                    navController.navigate(Screen.Welcome.route) {
                        popUpTo(Screen.Login.route) { inclusive = true }
                    }
                }
            )
        }
        composable(Screen.ForgotPassword.route) {
            ForgotPasswordScreen(
                viewModel = viewModel,
                onBack = { navController.popBackStack() }
            )
        }
        composable(Screen.Welcome.route) {
            WelcomeScreen(
                viewModel = viewModel,
                onSignOut = {
                    navController.navigate(Screen.Login.route) {
                        popUpTo(Screen.Welcome.route) { inclusive = true }
                    }
                }
            )
        }
    }
}