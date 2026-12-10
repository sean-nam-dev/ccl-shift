package com.cornucopiacruise.ccl.feature.auth.presentation.verify

import com.cornucopiacruise.ccl.feature.auth.domain.model.VerifyError

sealed interface VerifyEffect {
    data object ShowEmailSent : VerifyEffect
    data class ShowError(val error: VerifyError) : VerifyEffect
}