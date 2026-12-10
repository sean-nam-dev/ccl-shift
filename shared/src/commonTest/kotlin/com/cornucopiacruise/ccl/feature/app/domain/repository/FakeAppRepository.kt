//package com.cornucopiacruise.ccl.feature.app.domain.repository
//
//import kotlinx.coroutines.flow.Flow
//import kotlinx.coroutines.flow.MutableSharedFlow
//
//class FakeAppRepository : AppRepository {
//
//    private val authUserFlow = MutableSharedFlow<AuthUser?>(replay = 1)
//
//    override fun observeSession(): Flow<AuthUser?> = authUserFlow
//
//    fun emitUser(authUser: AuthUser?) {
//        authUserFlow.tryEmit(authUser)
//    }
//}