package com.cornucopiacruise.ccl.feature.auth.presentation.component.mapper

import cclshift.shared.generated.resources.Res
import cclshift.shared.generated.resources.email_already_in_use
import cclshift.shared.generated.resources.network_error
import cclshift.shared.generated.resources.unknown_error
import com.cornucopiacruise.ccl.feature.auth.domain.model.RegisterError
import org.jetbrains.compose.resources.getString

suspend fun RegisterError.messageRes(): String {
    return when (this) {
        RegisterError.EMAIL_ALREADY_IN_USE -> getString(Res.string.email_already_in_use)
        RegisterError.NETWORK -> getString(Res.string.network_error)
        RegisterError.UNKNOWN -> getString(Res.string.unknown_error)
    }
}