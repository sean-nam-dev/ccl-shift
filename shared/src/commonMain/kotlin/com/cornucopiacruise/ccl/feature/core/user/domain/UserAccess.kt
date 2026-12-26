package com.cornucopiacruise.ccl.feature.core.user.domain

data class UserAccess(
    val isHeadManager: Boolean,
    val roles: Set<Role>
) {
    fun isManager(): Boolean = roles.contains(Role.MANAGER)
}