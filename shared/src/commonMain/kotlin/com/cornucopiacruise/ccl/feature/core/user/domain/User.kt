package com.cornucopiacruise.ccl.feature.core.user.domain

import kotlin.time.Instant

data class User(
    val fullName: String,
    val status: UserStatus,
    val titleId: String?,
    val roles: Set<UserRole>,
    val permissions: Set<UserPermission>,
    val isHeadManager: Boolean,
    val createdAt: Instant?,
    val approvedAt: Instant?,
    val approvedBy: String?
)