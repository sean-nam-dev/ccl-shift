package com.cornucopiacruise.ccl.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import com.cornucopiacruise.ccl.feature.app.domain.AppState
import com.cornucopiacruise.ccl.feature.app.presentation.AppViewModel
import com.cornucopiacruise.ccl.navigation.auth.AuthNavHost
import com.cornucopiacruise.ccl.navigation.auth.AuthRoute
import com.cornucopiacruise.ccl.navigation.main.MainNavHost
import com.cornucopiacruise.ccl.navigation.util.LoadingScreen
import org.koin.compose.viewmodel.koinViewModel

@Composable
fun NavGraph(appViewModel: AppViewModel = koinViewModel()) {
    val state by appViewModel.state.collectAsState()

    when (state) {
        is AppState.Auth -> AuthNavHost(state as AppState.Auth)
        is AppState.Main -> MainNavHost(state as AppState.Main)
        else -> LoadingScreen()
    }
}