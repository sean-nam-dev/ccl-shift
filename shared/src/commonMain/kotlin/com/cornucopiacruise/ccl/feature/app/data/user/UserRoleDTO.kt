package com.cornucopiacruise.ccl.feature.app.data.user

import kotlinx.serialization.Serializable

@Serializable
enum class UserRoleDTO {
    HEAD_MANAGE,
    MANAGER,
    BARTENDER,
    WAITER,
}