package com.cornucopiacruise.ccl.feature.app.domain

sealed interface AppState {
    data object Loading : AppState
    data object Welcome : AppState
    data object Verification : AppState
    data object Home : AppState
}