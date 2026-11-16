package com.cornucopiacruise.ccl.feature.app.data.user

import kotlinx.serialization.Serializable

@Serializable
enum class UserPermissionDTO {
    VIEW_ALL_SCHEDULES,
    VIEW_STAFF_CONTACTS,
    MANAGE_SHIFTS
}