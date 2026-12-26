package com.cornucopiacruise.ccl.navigation.main

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.cornucopiacruise.ccl.feature.app.domain.AppState
import com.cornucopiacruise.ccl.feature.main.presentation.disabled.DisabledScreen
import com.cornucopiacruise.ccl.feature.main.presentation.pending.PendingScreen
import com.cornucopiacruise.ccl.feature.main.presentation.profileUnavailable.ProfileUnavailableScreen

@Composable
fun MainNavHost(state: AppState.Main) {
    val navController = rememberNavController()
    val startDestination = when (state) {
        is AppState.Main.Active -> MainRoute.Home
        is AppState.Main.Disabled -> MainRoute.Disabled
        is AppState.Main.Pending -> MainRoute.Pending
        is AppState.Main.ProfileUnavailable -> MainRoute.ProfileUnavailable
    }

    NavHost(
        navController = navController,
        startDestination = startDestination
    ) {
        composable<MainRoute.Home> {

        }

        composable<MainRoute.Pending> {
            PendingScreen()
        }

        composable<MainRoute.Disabled> {
            DisabledScreen()
        }

        composable<MainRoute.ProfileUnavailable> {
            ProfileUnavailableScreen()
        }
    }
}