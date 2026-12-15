package com.cornucopiacruise.ccl.feature.app.domain

sealed interface AppState {

    data object Loading : AppState

    sealed interface Auth : AppState {
        data object Verified : Auth
        data object Unverified : Auth
        data object SignedOut : Auth
    }

    sealed interface Main : AppState {
        data object Active : Main
        data object Pending : Main
        data object Disabled : Main
        data object ProfileUnavailable : Main
    }
}