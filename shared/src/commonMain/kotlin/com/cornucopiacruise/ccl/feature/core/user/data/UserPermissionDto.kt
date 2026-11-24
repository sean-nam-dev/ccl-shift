package com.cornucopiacruise.ccl.feature.core.user.data

import kotlinx.serialization.Serializable

@Serializable
enum class UserPermissionDto {
    VIEW_ALL_SCHEDULES,
    VIEW_STAFF_CONTACTS,
    MANAGE_SHIFTS
}