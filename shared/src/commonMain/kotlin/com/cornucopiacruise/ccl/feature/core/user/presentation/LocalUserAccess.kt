package com.cornucopiacruise.ccl.feature.core.user.presentation

import androidx.compose.runtime.staticCompositionLocalOf
import com.cornucopiacruise.ccl.feature.core.user.domain.UserAccess

val LocalUserAccess = staticCompositionLocalOf<UserAccess> {
    error("UserAccess not provided")
}