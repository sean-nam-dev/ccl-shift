package com.cornucopiacruise.ccl.feature.app.data.user

import kotlinx.serialization.Serializable

@Serializable
enum class UserStatusDTO {
    PENDING,
    ACTIVE,
    DISABLED
}