package com.cornucopiacruise.ccl.feature.app.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import co.touchlab.kermit.Logger
import com.cornucopiacruise.ccl.feature.app.domain.AppState
import com.cornucopiacruise.ccl.feature.app.domain.usecase.ObserveAppStateUseCase
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn

class AppViewModel(
    logger: Logger,
    observeAppState: ObserveAppStateUseCase
) : ViewModel() {
    val state: StateFlow<AppState> = observeAppState()
        .stateIn(viewModelScope, SharingStarted.Eagerly, AppState.Loading)
}