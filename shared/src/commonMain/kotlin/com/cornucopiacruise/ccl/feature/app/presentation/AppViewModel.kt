package com.cornucopiacruise.ccl.feature.app.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import co.touchlab.kermit.Logger
import com.cornucopiacruise.ccl.feature.app.domain.AppState
import com.cornucopiacruise.ccl.feature.app.domain.usecase.ObserveAppStateUseCase
import com.cornucopiacruise.ccl.feature.core.FirestoreCollections
import dev.gitlive.firebase.firestore.FirebaseFirestore
import dev.gitlive.firebase.firestore.Source
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class AppViewModel(
    logger: Logger,
    observeAppState: ObserveAppStateUseCase
) : ViewModel() {
    val state: StateFlow<AppState> = observeAppState()
        .stateIn(viewModelScope, SharingStarted.Eagerly, AppState.Loading)
}