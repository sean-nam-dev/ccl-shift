package com.cornucopiacruise.ccl.feature.core.session.domain.usecase

import com.cornucopiacruise.ccl.feature.core.session.domain.SessionRepository

class SignOutUseCase(private val session: SessionRepository) {
    suspend operator fun invoke() = session.signOut()
}