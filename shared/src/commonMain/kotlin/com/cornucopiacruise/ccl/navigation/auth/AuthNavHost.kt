package com.cornucopiacruise.ccl.navigation.auth

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.cornucopiacruise.ccl.feature.app.domain.AppState
import com.cornucopiacruise.ccl.feature.auth.presentation.register.RegisterScreen
import com.cornucopiacruise.ccl.feature.auth.presentation.signIn.SignInScreen
import com.cornucopiacruise.ccl.feature.auth.presentation.verify.VerifyScreen
import com.cornucopiacruise.ccl.feature.auth.presentation.welcome.WelcomeScreen

@Composable
fun AuthNavHost(state: AppState.Auth) {
    val navController = rememberNavController()
    val startDestination = when (state) {
        AppState.Auth.Unverified -> AuthRoute.Verify
        else -> AuthRoute.Welcome
    }

    NavHost(
        navController = navController,
        startDestination = startDestination
    ) {
        composable<AuthRoute.Welcome> {
            WelcomeScreen(
                onNavigateToSignIn = {
                    navController.navigate(AuthRoute.SignIn) {
                        launchSingleTop = true
                    }
                },
                onNavigateToRegister = {
                    navController.navigate(AuthRoute.Register) {
                        launchSingleTop = true
                    }
                }
            )
        }

        composable<AuthRoute.Register> {
            RegisterScreen(
                onNavigateBack = {
                    navController.popBackStack()
                }
            )
        }

        composable<AuthRoute.SignIn> {
            SignInScreen(
                onNavigateBack = {
                    navController.popBackStack()
                }
            )
        }

        composable<AuthRoute.Verify> {
            VerifyScreen()
        }
    }
}