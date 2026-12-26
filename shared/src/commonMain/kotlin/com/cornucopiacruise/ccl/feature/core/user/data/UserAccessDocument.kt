package com.cornucopiacruise.ccl.feature.core.user.data

import com.cornucopiacruise.ccl.feature.core.user.UserFields
import com.cornucopiacruise.ccl.feature.core.user.data.dto.UserStatusDto
import com.cornucopiacruise.ccl.feature.core.user.domain.Role
import com.cornucopiacruise.ccl.feature.core.user.domain.UserAccess
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class UserAccessDocument(
    @SerialName(UserFields.STATUS) val status: UserStatusDto,
    @SerialName(UserFields.IS_HEAD_MANAGER) val isHeadManager: Boolean = false,
    @SerialName(UserFields.ROLES) val roles: List<String> = emptyList()
)

fun UserAccessDocument.toAccess() = UserAccess(
    isHeadManager = isHeadManager,
    roles = roles.mapNotNull { name ->
        Role.entries.firstOrNull { it.name == name }
    }.toSet()
)