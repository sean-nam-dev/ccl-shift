package com.cornucopiacruise.ccl.feature.core.user.data

import com.cornucopiacruise.ccl.feature.core.user.domain.User
import com.cornucopiacruise.ccl.feature.core.user.domain.UserPermission
import com.cornucopiacruise.ccl.feature.core.user.domain.UserRole
import com.cornucopiacruise.ccl.feature.core.user.domain.UserStatus
import dev.gitlive.firebase.firestore.Timestamp
import kotlin.time.Instant

fun User.toData(): UserDto = UserDto(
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

fun UserDto.toDomain(): User = User(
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

fun UserPermission.toData(): UserPermissionDto =
    UserPermissionDto.valueOf(name)

fun UserPermissionDto.toDomain(): UserPermission =
    UserPermission.valueOf(name)

fun UserRole.toData(): UserRoleDto =
    UserRoleDto.valueOf(name)

fun UserRoleDto.toDomain(): UserRole =
    UserRole.valueOf(name)

fun UserStatus.toData(): UserStatusDto = when (this) {
    UserStatus.PENDING -> UserStatusDto.PENDING
    UserStatus.ACTIVE -> UserStatusDto.ACTIVE
    UserStatus.DISABLED -> UserStatusDto.DISABLED
}

fun UserStatusDto.toDomain(): UserStatus = when (this) {
    UserStatusDto.PENDING -> UserStatus.PENDING
    UserStatusDto.ACTIVE -> UserStatus.ACTIVE
    UserStatusDto.DISABLED -> UserStatus.DISABLED
}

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