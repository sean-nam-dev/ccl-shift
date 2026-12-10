package com.cornucopiacruise.ccl.feature.auth.presentation.component.mapper

import cclshift.shared.generated.resources.Res
import cclshift.shared.generated.resources.email_is_not_verified
import cclshift.shared.generated.resources.network_error
import cclshift.shared.generated.resources.too_many_attempts
import cclshift.shared.generated.resources.unknown_error
import com.cornucopiacruise.ccl.feature.auth.domain.model.VerifyError
import org.jetbrains.compose.resources.getString

suspend fun VerifyError.messageRes(): String {
    return when (this) {
        VerifyError.TOO_MANY_ATTEMPTS -> getString(Res.string.too_many_attempts)
        VerifyError.NETWORK -> getString(Res.string.network_error)
        VerifyError.UNKNOWN -> getString(Res.string.unknown_error)
        VerifyError.EMAIL_NOT_VERIFIED -> getString(Res.string.email_is_not_verified)
    }
}