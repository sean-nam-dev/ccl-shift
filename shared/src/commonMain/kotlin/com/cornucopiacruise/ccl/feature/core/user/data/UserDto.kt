package com.cornucopiacruise.ccl.feature.core.user.data

import com.cornucopiacruise.ccl.feature.core.FirestoreCollections
import dev.gitlive.firebase.firestore.Timestamp
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class UserDto(
    @SerialName(FirestoreCollections.FULL_NAME)
    val fullName: String,

    @SerialName(FirestoreCollections.EMAIL)
    val email: String,

    @SerialName(FirestoreCollections.PHONE)
    val phone: String? = null,

    @SerialName(FirestoreCollections.STATUS)
    val status: UserStatusDto,

    @SerialName(FirestoreCollections.IS_HEAD_MANAGER)
    val isHeadManager: Boolean = false,

    @SerialName(FirestoreCollections.ROLES)
    val roles: Set<RoleDto> = emptySet(),

    @SerialName(FirestoreCollections.PERMISSIONS)
    val permissions: Set<PermissionDto> = emptySet(),

    @SerialName(FirestoreCollections.CREATED_AT)
    val createdAt: Timestamp? = null,

    @SerialName(FirestoreCollections.APPROVED_AT)
    val approvedAt: Timestamp? = null,

    @SerialName(FirestoreCollections.APPROVED_BY)
    val approvedBy: String? = null
)