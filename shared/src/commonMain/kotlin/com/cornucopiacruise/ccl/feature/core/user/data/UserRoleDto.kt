package com.cornucopiacruise.ccl.feature.core.user.data

import kotlinx.serialization.Serializable

@Serializable
enum class UserRoleDto {
    HEAD_MANAGE,
    MANAGER,
    BARTENDER,
    WAITER,
}