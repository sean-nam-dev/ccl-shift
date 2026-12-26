package com.cornucopiacruise.ccl.feature.core.user.data

import com.cornucopiacruise.ccl.feature.core.user.UserFields
import com.cornucopiacruise.ccl.feature.core.user.data.dto.UserStatusDto
import dev.gitlive.firebase.firestore.BaseTimestamp
import dev.gitlive.firebase.firestore.Timestamp
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
internal data class NewUserDocument(
    @SerialName(UserFields.UID) val uid: String,
    @SerialName(UserFields.FULL_NAME) val fullName: String,
    @SerialName(UserFields.EMAIL) val email: String,
    @SerialName(UserFields.STATUS) val status: UserStatusDto = UserStatusDto.PENDING,
    @SerialName(UserFields.IS_HEAD_MANAGER) val isHeadManager: Boolean = false,
    @SerialName(UserFields.CREATED_AT) val createdAt: BaseTimestamp = Timestamp.ServerTimestamp
)