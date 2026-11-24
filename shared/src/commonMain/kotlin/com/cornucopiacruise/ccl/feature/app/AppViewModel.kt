package com.cornucopiacruise.ccl.feature.app

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.cornucopiacruise.ccl.feature.core.session.domain.AppSessionState
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn

class AppViewModel(
    observeAppSessionStateUseCase: ObserveAppSessionStateUseCase
) : ViewModel() {
    val sessionState: StateFlow<AppSessionState> = observeAppSessionStateUseCase()
        .stateIn(viewModelScope, SharingStarted.Eagerly, AppSessionState.Loading)
}