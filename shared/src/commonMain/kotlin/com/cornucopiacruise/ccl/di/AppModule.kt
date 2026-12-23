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
import com.cornucopiacruise.ccl.feature.app.data.SessionRepositoryImpl
import com.cornucopiacruise.ccl.feature.app.domain.repository.SessionRepository
import com.cornucopiacruise.ccl.feature.app.domain.usecase.ObserveAppStateUseCase
import com.cornucopiacruise.ccl.feature.core.user.data.repository.UserRepositoryImpl
import com.cornucopiacruise.ccl.feature.core.user.domain.repository.UserRepository
import dev.gitlive.firebase.Firebase
import dev.gitlive.firebase.auth.FirebaseAuth
import dev.gitlive.firebase.auth.auth
import dev.gitlive.firebase.firestore.FirebaseFirestore
import dev.gitlive.firebase.firestore.firestore
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import org.koin.core.module.dsl.factoryOf
import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.module

val appModule = module {
    single<FirebaseAuth> { Firebase.auth }
    single<FirebaseFirestore> { Firebase.firestore }
    single<CoroutineScope> { CoroutineScope(SupervisorJob() + Dispatchers.Default) }

    single<AuthRepository> { AuthRepositoryImpl(get(), get()) }
    single<UserRepository> { UserRepositoryImpl(get(), get()) }
    single<SessionRepository> { SessionRepositoryImpl(get(), get(), get(), get()) }

    factoryOf(::RegisterUseCase)
    factoryOf(::ResendVerificationUseCase)
    factoryOf(::SignInUseCase)
    factoryOf(::VerifyUseCase)
    factoryOf(::ObserveAppStateUseCase)
    factoryOf(::DeleteUserUseCase)

    viewModelOf(::WelcomeViewModel)
    viewModelOf(::RegisterViewModel)
    viewModelOf(::SignInViewModel)
    viewModelOf(::VerifyViewModel)
    viewModelOf(::AppViewModel)
}