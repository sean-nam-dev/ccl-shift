package com.cornucopiacruise.ccl.feature.app.data.user

import dev.gitlive.firebase.firestore.Timestamp
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class UserDTO(
    @SerialName("fullName")
    val fullName: String,

    @SerialName("status")
    val status: UserStatusDTO,

    @SerialName("titleId")
    val titleId: String? = null,

    @SerialName("roles")
    val roles: Set<UserRoleDTO> = emptySet(),

    @SerialName("permissions")
    val permissions: Set<UserPermissionDTO> = emptySet(),

    @SerialName("isHeadManager")
    val isHeadManager: Boolean = false,

    @SerialName("createdAt")
    val createdAt: Timestamp? = null,

    @SerialName("approvedAt")
    val approvedAt: Timestamp? = null,

    @SerialName("approvedBy")
    val approvedBy: String? = null
)