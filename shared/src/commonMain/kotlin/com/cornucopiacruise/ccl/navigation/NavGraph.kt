package com.cornucopiacruise.ccl.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import com.cornucopiacruise.ccl.feature.core.session.domain.AppSessionState
import com.cornucopiacruise.ccl.feature.app.AppViewModel
import com.cornucopiacruise.ccl.navigation.auth.AuthNavHost
import com.cornucopiacruise.ccl.navigation.auth.AuthRoute
import com.cornucopiacruise.ccl.navigation.main.MainNavHost
import com.cornucopiacruise.ccl.navigation.main.MainRoute
import org.koin.compose.viewmodel.koinViewModel

@Composable
fun NavGraph(
    appViewModel: AppViewModel = koinViewModel()
) {
    val session by appViewModel.sessionState.collectAsState()

    when (val state = session) {
        is AppSessionState.SignedOut ->
            AuthNavHost(startDestination = AuthRoute.Register)
        is AppSessionState.EmailNotVerified ->
            AuthNavHost(startDestination = AuthRoute.Verification(state.email))
        is AppSessionState.Loading ->
            MainNavHost(startDestination = MainRoute.Loading)
        is AppSessionState.Pending ->
            MainNavHost(startDestination = MainRoute.Pending)
        is AppSessionState.Active ->
            MainNavHost(startDestination = MainRoute.Home)
        is AppSessionState.Disabled ->
            MainNavHost(startDestination = MainRoute.Disabled)
        is AppSessionState.ProfileUnavailable ->
            MainNavHost(startDestination = MainRoute.ProfileUnavailable)
    }
}