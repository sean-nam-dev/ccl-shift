package com.cornucopiacruise.ccl.feature.core.user.data

import com.cornucopiacruise.ccl.feature.core.user.domain.User
import com.cornucopiacruise.ccl.feature.core.user.domain.Permission
import com.cornucopiacruise.ccl.feature.core.user.domain.Role
import com.cornucopiacruise.ccl.feature.core.user.domain.Status
import dev.gitlive.firebase.firestore.Timestamp
import kotlin.time.Instant

fun User.toData(): UserDto = UserDto(
    uid = this.uid,
    fullName = this.fullName,
    email = this.email,
    phone = this.phone,
    status = this.status.toData(),
    roles = this.roles.map { it.toData() }.toSet(),
    permissions = this.permissions.map { it.toData() }.toSet(),
    isHeadManager = this.isHeadManager,
    createdAt = this.createdAt?.toTimeStamp(),
    approvedAt = this.approvedAt?.toTimeStamp(),
    approvedBy = this.approvedBy
)

fun UserDto.toDomain(): User = User(
    uid = this.uid,
    fullName = this.fullName,
    email = this.email,
    phone = this.phone,
    status = this.status.toDomain(),
    roles = this.roles.map { it.toDomain() }.toSet(),
    permissions = this.permissions.map { it.toDomain() }.toSet(),
    isHeadManager = this.isHeadManager,
    createdAt = this.createdAt?.toInstant(),
    approvedAt = this.approvedAt?.toInstant(),
    approvedBy = this.approvedBy
)

fun Permission.toData(): PermissionDto =
    PermissionDto.valueOf(name)

fun PermissionDto.toDomain(): Permission =
    Permission.valueOf(name)

fun Role.toData(): RoleDto =
    RoleDto.valueOf(name)

fun RoleDto.toDomain(): Role =
    Role.valueOf(name)

fun Status.toData(): UserStatusDto =
    UserStatusDto.valueOf(name)

fun UserStatusDto.toDomain(): Status =
    Status.valueOf(name)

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