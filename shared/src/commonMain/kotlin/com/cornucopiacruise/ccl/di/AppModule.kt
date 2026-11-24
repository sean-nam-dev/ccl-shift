package com.cornucopiacruise.ccl.di

import com.cornucopiacruise.ccl.feature.app.ObserveAppSessionStateUseCase
import com.cornucopiacruise.ccl.feature.app.AppViewModel
import com.cornucopiacruise.ccl.feature.auth.data.AuthRepositoryImpl
import com.cornucopiacruise.ccl.feature.auth.domain.repository.AuthRepository
import com.cornucopiacruise.ccl.feature.auth.domain.usecase.LoginUseCase
import com.cornucopiacruise.ccl.feature.auth.domain.usecase.RegisterUseCase
import com.cornucopiacruise.ccl.feature.auth.domain.usecase.ResendVerificationUseCase
import com.cornucopiacruise.ccl.feature.auth.presentation.login.LoginViewModel
import com.cornucopiacruise.ccl.feature.auth.presentation.register.RegisterViewModel
import com.cornucopiacruise.ccl.feature.auth.presentation.verification.VerificationViewModel
import com.cornucopiacruise.ccl.feature.core.session.data.SessionRepositoryImpl
import com.cornucopiacruise.ccl.feature.core.session.domain.repository.SessionRepository
import com.cornucopiacruise.ccl.feature.core.user.data.repository.UserRepositoryImpl
import com.cornucopiacruise.ccl.feature.core.user.domain.repository.UserRepository
import dev.gitlive.firebase.Firebase
import dev.gitlive.firebase.auth.FirebaseAuth
import dev.gitlive.firebase.auth.auth
import dev.gitlive.firebase.firestore.FirebaseFirestore
import dev.gitlive.firebase.firestore.firestore
import org.koin.core.module.dsl.factoryOf
import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.module

val appModule = module {
    single<FirebaseAuth> { Firebase.auth }
    single<FirebaseFirestore> { Firebase.firestore }

    single<AuthRepository> { AuthRepositoryImpl(get(), get()) }
    single<SessionRepository> { SessionRepositoryImpl(get(), get()) }
    single<UserRepository> { UserRepositoryImpl(get(), get()) }

    factoryOf(::ObserveAppSessionStateUseCase)
    factoryOf(::RegisterUseCase)
    factoryOf(::LoginUseCase)
    factoryOf(::ResendVerificationUseCase)

    viewModelOf(::AppViewModel)
    viewModelOf(::RegisterViewModel)
    viewModelOf(::LoginViewModel)
    viewModelOf(::VerificationViewModel)
}