package com.cornucopiacruise.ccl.feature.core.user.domain

import kotlin.time.Instant

data class User(
    val uid: String,
    val fullName: String,
    val email: String,
    val phone: String?,
    val status: Status,
    val isHeadManager: Boolean,
    val roles: Set<Role>,
    val permissions: Set<Permission>,
    val createdAt: Instant?,
    val approvedAt: Instant?,
    val approvedBy: String?
)