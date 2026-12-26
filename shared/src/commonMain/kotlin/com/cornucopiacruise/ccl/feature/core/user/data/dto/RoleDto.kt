package com.cornucopiacruise.ccl.feature.core.user.data.dto

import kotlinx.serialization.Serializable

@Serializable
enum class RoleDto {
    MANAGER,
    BARTENDER,
    WAITER,
}