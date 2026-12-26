package com.cornucopiacruise.ccl.feature.app.domain

import com.cornucopiacruise.ccl.feature.core.user.domain.UserAccess

sealed interface AppState {

    data object Loading : AppState

    sealed interface Auth : AppState {
        data object Verified : Auth
        data object Unverified : Auth
        data object SignedOut : Auth
    }

    sealed interface Main : AppState {
        data class Active(val access: UserAccess) : Main
        data object Pending : Main
        data object Disabled : Main
        data object ProfileUnavailable : Main
    }
}