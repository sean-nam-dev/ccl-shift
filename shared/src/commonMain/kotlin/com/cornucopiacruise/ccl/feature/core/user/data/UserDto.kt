package com.cornucopiacruise.ccl.feature.core.user.data

import dev.gitlive.firebase.firestore.Timestamp
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class UserDto(
    @SerialName("fullName")
    val fullName: String,

    @SerialName("status")
    val status: UserStatusDto,

    @SerialName("titleId")
    val titleId: String? = null,

    @SerialName("roles")
    val roles: Set<UserRoleDto> = emptySet(),

    @SerialName("permissions")
    val permissions: Set<UserPermissionDto> = emptySet(),

    @SerialName("isHeadManager")
    val isHeadManager: Boolean = false,

    @SerialName("createdAt")
    val createdAt: Timestamp? = null,

    @SerialName("approvedAt")
    val approvedAt: Timestamp? = null,

    @SerialName("approvedBy")
    val approvedBy: String? = null
)