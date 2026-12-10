package com.cornucopiacruise.ccl.feature.auth.presentation.register

import com.cornucopiacruise.ccl.feature.auth.domain.model.RegisterError

sealed interface RegisterEffect {
    data object Back : RegisterEffect
    data class ShowError(val error: RegisterError) : RegisterEffect
}