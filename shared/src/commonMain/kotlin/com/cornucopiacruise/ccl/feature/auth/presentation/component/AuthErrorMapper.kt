package com.cornucopiacruise.ccl.feature.auth.presentation.component

import cclshift.shared.generated.resources.Res
import cclshift.shared.generated.resources.email_already_in_use
import cclshift.shared.generated.resources.email_is_not_verified
import cclshift.shared.generated.resources.invalid_credentials
import cclshift.shared.generated.resources.network_error
import cclshift.shared.generated.resources.unknown_error
import cclshift.shared.generated.resources.user_with_such_email
import com.cornucopiacruise.ccl.feature.auth.domain.model.AuthError
import org.jetbrains.compose.resources.StringResource

fun AuthError.messageRes(): StringResource {
    return when (this) {
        AuthError.EMAIL_ALREADY_IN_USE -> Res.string.email_already_in_use
        AuthError.INVALID_CREDENTIALS -> Res.string.invalid_credentials
        AuthError.NETWORK -> Res.string.network_error
        AuthError.UNKNOWN -> Res.string.unknown_error
        AuthError.USER_DOES_NOT_EXIST -> Res.string.user_with_such_email
        AuthError.EMAIL_IS_NOT_VERIFIED -> Res.string.email_is_not_verified
    }
}