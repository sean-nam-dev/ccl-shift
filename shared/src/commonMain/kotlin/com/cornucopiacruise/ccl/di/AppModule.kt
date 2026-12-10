package com.cornucopiacruise.ccl.di

import com.cornucopiacruise.ccl.feature.app.presentation.AppViewModel
import com.cornucopiacruise.ccl.feature.auth.data.AuthRepositoryImpl
import com.cornucopiacruise.ccl.feature.auth.domain.repository.AuthRepository
import com.cornucopiacruise.ccl.feature.auth.domain.usecase.DeleteUserUseCase
import com.cornucopiacruise.ccl.feature.auth.domain.usecase.RegisterUseCase
import com.cornucopiacruise.ccl.feature.auth.domain.usecase.ResendVerificationUseCase
import com.cornucopiacruise.ccl.feature.auth.domain.usecase.SignInUseCase
import com.cornucopiacruise.ccl.feature.auth.domain.usecase.VerifyUseCase
import com.cornucopiacruise.ccl.feature.auth.presentation.register.RegisterViewModel
import com.cornucopiacruise.ccl.feature.auth.presentation.signIn.SignInViewModel
import com.cornucopiacruise.ccl.feature.auth.presentation.verify.VerifyViewModel
import com.cornucopiacruise.ccl.feature.auth.presentation.welcome.WelcomeViewModel
import com.cornucopiacruise.ccl.feature.core.session.data.SessionRepositoryImpl
import com.cornucopiacruise.ccl.feature.core.session.domain.SessionRepository
import com.cornucopiacruise.ccl.feature.core.session.domain.usecase.GetCurrentEmailUseCase
import com.cornucopiacruise.ccl.feature.core.session.domain.usecase.ObserveAuthStateUseCase
import com.cornucopiacruise.ccl.feature.core.session.domain.usecase.SignOutUseCase
import dev.gitlive.firebase.Firebase
import dev.gitlive.firebase.auth.FirebaseAuth
import dev.gitlive.firebase.auth.auth
import org.koin.core.module.dsl.factoryOf
import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.module

val appModule = module {
    single<FirebaseAuth> { Firebase.auth }

    single<AuthRepository> { AuthRepositoryImpl(get(), get()) }
    single<SessionRepository> { SessionRepositoryImpl(get(), get()) }

    factoryOf(::RegisterUseCase)
    factoryOf(::ResendVerificationUseCase)
    factoryOf(::SignInUseCase)
    factoryOf(::VerifyUseCase)
    factoryOf(::GetCurrentEmailUseCase)
    factoryOf(::ObserveAuthStateUseCase)
    factoryOf(::SignOutUseCase)
    factoryOf(::DeleteUserUseCase)

    viewModelOf(::WelcomeViewModel)
    viewModelOf(::RegisterViewModel)
    viewModelOf(::SignInViewModel)
    viewModelOf(::VerifyViewModel)
    viewModelOf(::AppViewModel)
}