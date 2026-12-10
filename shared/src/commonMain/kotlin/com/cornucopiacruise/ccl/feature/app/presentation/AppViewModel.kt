package com.cornucopiacruise.ccl.feature.app.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import co.touchlab.kermit.Logger
import com.cornucopiacruise.ccl.feature.app.domain.AppState
import com.cornucopiacruise.ccl.feature.core.session.domain.AuthState
import com.cornucopiacruise.ccl.feature.core.session.domain.usecase.ObserveAuthStateUseCase
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn

class AppViewModel(
    logger: Logger,
    observeAuthState: ObserveAuthStateUseCase
) : ViewModel() {
    val state: StateFlow<AppState> = observeAuthState().map { auth ->
        when (auth) {
            AuthState.SignedOut -> AppState.Welcome
            AuthState.Unverified -> AppState.Verification
            AuthState.Verified -> AppState.Home
        }
    }.stateIn(viewModelScope, SharingStarted.Eagerly, AppState.Loading)
}