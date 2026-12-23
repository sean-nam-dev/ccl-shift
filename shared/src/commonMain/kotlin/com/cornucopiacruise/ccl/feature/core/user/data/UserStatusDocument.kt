package com.cornucopiacruise.ccl.feature.core.user.data

import com.cornucopiacruise.ccl.feature.core.user.UserFields
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
internal data class UserStatusDocument(
    @SerialName(UserFields.STATUS) val status: UserStatusDto
)