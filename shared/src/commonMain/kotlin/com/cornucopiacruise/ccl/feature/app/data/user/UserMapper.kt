package com.cornucopiacruise.ccl.feature.app.data.user

import com.cornucopiacruise.ccl.feature.app.domain.user.User
import com.cornucopiacruise.ccl.feature.app.domain.user.UserPermission
import com.cornucopiacruise.ccl.feature.app.domain.user.UserRole
import com.cornucopiacruise.ccl.feature.app.domain.user.UserStatus
import dev.gitlive.firebase.firestore.Timestamp
import kotlin.time.Instant

fun User.toData(): UserDTO = UserDTO(
    fullName = this.fullName,
    status = this.status.toData(),
    titleId = this.titleId,
    roles = this.roles.map { it.toData() }.toSet(),
    permissions = this.permissions.map { it.toData() }.toSet(),
    isHeadManager = this.isHeadManager,
    createdAt = this.createdAt?.toTimeStamp(),
    approvedAt = this.approvedAt?.toTimeStamp(),
    approvedBy = this.approvedBy
)

fun UserDTO.toDomain(): User = User(
    fullName = this.fullName,
    status = this.status.toDomain(),
    titleId = this.titleId,
    roles = this.roles.map { it.toDomain() }.toSet(),
    permissions = this.permissions.map { it.toDomain() }.toSet(),
    isHeadManager = this.isHeadManager,
    createdAt = this.createdAt?.toInstant(),
    approvedAt = this.approvedAt?.toInstant(),
    approvedBy = this.approvedBy
)

fun UserPermission.toData(): UserPermissionDTO =
    UserPermissionDTO.valueOf(name)

fun UserPermissionDTO.toDomain(): UserPermission =
    UserPermission.valueOf(name)

fun UserRole.toData(): UserRoleDTO =
    UserRoleDTO.valueOf(name)

fun UserRoleDTO.toDomain(): UserRole =
    UserRole.valueOf(name)

fun UserStatus.toData(): UserStatusDTO =
    UserStatusDTO.valueOf(name)

fun UserStatusDTO.toDomain(): UserStatus =
    UserStatus.valueOf(name)

fun Instant.toTimeStamp(): Timestamp =
    Timestamp(
        seconds = this.epochSeconds,
        nanoseconds = this.nanosecondsOfSecond
    )

fun Timestamp.toInstant(): Instant =
    Instant.fromEpochSeconds(
        epochSeconds = this.seconds,
        nanosecondAdjustment = this.nanoseconds
    )