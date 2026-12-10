package com.cornucopiacruise.ccl.feature.core.session.domain.usecase

import com.cornucopiacruise.ccl.feature.core.session.domain.SessionRepository

class GetCurrentEmailUseCase(private val session: SessionRepository) {
    operator fun invoke(): String = session.currentEmail.orEmpty()
}