package com.cornucopiacruise.ccl.feature.auth.presentation.component.mapper

import cclshift.shared.generated.resources.Res
import cclshift.shared.generated.resources.invalid_credentials
import cclshift.shared.generated.resources.network_error
import cclshift.shared.generated.resources.unknown_error
import cclshift.shared.generated.resources.user_with_such_email
import com.cornucopiacruise.ccl.feature.auth.domain.model.SignInError
import org.jetbrains.compose.resources.getString

suspend fun SignInError.messageRes(): String {
    return when (this) {
        SignInError.INVALID_CREDENTIALS -> getString(Res.string.invalid_credentials)
        SignInError.NETWORK -> getString(Res.string.network_error)
        SignInError.UNKNOWN -> getString(Res.string.unknown_error)
    }
}