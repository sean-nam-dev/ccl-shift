package com.cornucopiacruise.ccl.feature.core.user.data

import kotlinx.serialization.Serializable

@Serializable
enum class RoleDto {
    HEAD_MANAGE,
    MANAGER,
    BARTENDER,
    WAITER,
}