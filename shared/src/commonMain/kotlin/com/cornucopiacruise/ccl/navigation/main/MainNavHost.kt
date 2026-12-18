package com.cornucopiacruise.ccl.navigation.main

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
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
        AppState.Main.Active -> MainRoute.Home
        AppState.Main.Disabled -> MainRoute.Disabled
        AppState.Main.Pending -> MainRoute.Pending
        AppState.Main.ProfileUnavailable -> MainRoute.ProfileUnavailable
    }

    NavHost(
        navController = navController,
        startDestination = startDestination
    ) {
        composable<MainRoute.Home> {
            Box(modifier = Modifier.fillMaxSize().background(Color.Cyan))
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