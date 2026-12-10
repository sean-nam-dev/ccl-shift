package com.cornucopiacruise.ccl.navigation

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.navigation.NavController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.cornucopiacruise.ccl.feature.app.domain.AppState
import com.cornucopiacruise.ccl.feature.app.presentation.AppViewModel
import com.cornucopiacruise.ccl.feature.auth.presentation.register.RegisterScreen
import com.cornucopiacruise.ccl.feature.auth.presentation.signIn.SignInScreen
import com.cornucopiacruise.ccl.feature.auth.presentation.verify.VerifyScreen
import com.cornucopiacruise.ccl.feature.auth.presentation.welcome.WelcomeScreen
import org.koin.compose.viewmodel.koinViewModel

@Composable
fun NavGraph(appViewModel: AppViewModel = koinViewModel()) {
    val state by appViewModel.state.collectAsState()
    val navController = rememberNavController()
    val navigationManager = remember(navController) { NavigationManager(navController) }

    val startDestination = when (state) {
        AppState.Loading -> AuthRoute.Loading
        AppState.Welcome -> AuthRoute.Welcome
        AppState.Verification -> AuthRoute.Verify
        AppState.Home -> MainRoute.Home
    }

    NavHost(
        navController = navController,
        startDestination = startDestination
    ) {
        composable<AuthRoute.Welcome> {
            WelcomeScreen(
                onNavigateToSignIn = navigationManager::navigateToSignIn,
                onNavigateToRegister = navigationManager::navigateToRegister
            )
        }

        composable<AuthRoute.Register> {
            RegisterScreen(
                onNavigateBack = navigationManager::popBackStack
            )
        }

        composable<AuthRoute.SignIn> {
            SignInScreen(
                onNavigateBack = navigationManager::popBackStack
            )
        }

        composable<AuthRoute.Verify> {
            VerifyScreen()
        }

        composable<AuthRoute.Loading> {
            Box(modifier = Modifier.fillMaxSize().background(Color.Black))
        }

        composable<MainRoute.Home> {
            Box(modifier = Modifier.fillMaxSize().background(Color.Cyan))
        }
    }
}