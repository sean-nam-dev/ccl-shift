package com.cornucopiacruise.ccl.navigation

import androidx.navigation.NavController

class NavigationManager(
    private val navController: NavController
) {
    fun navigateToSignIn() {
        navController.navigate(AuthRoute.SignIn) { launchSingleTop = true }
    }

    fun navigateToRegister() {
        navController.navigate(AuthRoute.Register) { launchSingleTop = true }
    }

    fun popBackStack() {
        navController.popBackStack()
    }
}