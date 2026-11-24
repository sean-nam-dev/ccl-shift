package com.cornucopiacruise.ccl.navigation.auth

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.navigation.NavController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute
import com.cornucopiacruise.ccl.feature.auth.presentation.login.LoginScreen
import com.cornucopiacruise.ccl.feature.auth.presentation.register.RegisterScreen
import com.cornucopiacruise.ccl.feature.auth.presentation.verification.VerificationScreen

@Composable
fun AuthNavHost(startDestination: Any) {
    val navController = rememberNavController()
    val navigation = remember(navController) { AuthNavigation(navController) }

    NavHost(
        navController = navController,
        startDestination = startDestination
    ) {
        composable<AuthRoute.Register> {
            RegisterScreen(onNavigateToLogin = navigation::toLogin)
        }

        composable<AuthRoute.Login> {
            LoginScreen(onNavigateToRegister = navigation::toRegister)
        }

        composable<AuthRoute.Verification> { entry ->
            VerificationScreen(email = entry.toRoute<AuthRoute.Verification>().email)
        }
    }
}

private class AuthNavigation(
    private val navController: NavController
) {
    fun toLogin() {
        navController.navigate(AuthRoute.Login) { launchSingleTop = true }
    }

    fun toRegister() {
        navController.navigate(AuthRoute.Register) {
            popUpTo<AuthRoute.Register> { inclusive = true }
        }
    }
}