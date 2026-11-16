package com.cornucopiacruise.ccl.feature.app.domain.usecase

import app.cash.turbine.test
import com.cornucopiacruise.ccl.feature.app.domain.user.AuthUser
import com.cornucopiacruise.ccl.feature.app.domain.repository.FakeAppRepository
import kotlinx.coroutines.test.runTest
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertNull

class ObserveAuthUserUseCaseTest {

    @Test
    fun `emits users from repository`() = runTest {
        val repository = FakeAppRepository()
        val useCase = ObserveAuthUserUseCase(repository)

        useCase().test {
            repository.emitUser(AuthUser("uid-1"))
            assertEquals(AuthUser("uid-1"), awaitItem())

            repository.emitUser(null)
            assertNull(awaitItem())
        }
    }
}