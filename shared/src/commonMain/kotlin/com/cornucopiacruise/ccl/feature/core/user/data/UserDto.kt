package com.cornucopiacruise.ccl.feature.core.user.data

import com.cornucopiacruise.ccl.feature.core.user.UserFields
import dev.gitlive.firebase.firestore.Timestamp
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class UserDto(
    @SerialName(UserFields.UID)
    val uid: String,

    @SerialName(UserFields.FULL_NAME)
    val fullName: String,

    @SerialName(UserFields.EMAIL)
    val email: String,

    @SerialName(UserFields.PHONE)
    val phone: String? = null,

    @SerialName(UserFields.STATUS)
    val status: UserStatusDto,

    @SerialName(UserFields.IS_HEAD_MANAGER)
    val isHeadManager: Boolean = false,

    @SerialName(UserFields.ROLES)
    val roles: Set<RoleDto> = emptySet(),

    @SerialName(UserFields.PERMISSIONS)
    val permissions: Set<PermissionDto> = emptySet(),

    @SerialName(UserFields.CREATED_AT)
    val createdAt: Timestamp? = null,

    @SerialName(UserFields.APPROVED_AT)
    val approvedAt: Timestamp? = null,

    @SerialName(UserFields.APPROVED_BY)
    val approvedBy: String? = null
)