package com.cornucopiacruise.ccl.feature.auth.presentation.register

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.imePadding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import cclshift.shared.generated.resources.Res
import cclshift.shared.generated.resources.back
import cclshift.shared.generated.resources.next
import com.cornucopiacruise.ccl.feature.auth.presentation.component.AuthNavigation
import com.cornucopiacruise.ccl.feature.auth.presentation.component.AuthNavigationItem
import com.cornucopiacruise.ccl.feature.auth.presentation.component.EmailOutlinedTextField
import com.cornucopiacruise.ccl.feature.auth.presentation.component.FullNameOutlinedTextField
import com.cornucopiacruise.ccl.feature.auth.presentation.component.PasswordOutlinedTextField
import com.cornucopiacruise.ccl.feature.core.presentation.setup
import com.cornucopiacruise.ccl.feature.core.presentation.PreviewScaffold
import com.cornucopiacruise.ccl.ui.theme.dimens
import org.jetbrains.compose.resources.stringResource

@Composable
fun RegisterUI(
    state: RegisterState,
    onEvent: (RegisterEvent) -> Unit,
    snackbarHostState: SnackbarHostState
) {
    Scaffold(
        snackbarHost = {
            SnackbarHost(
                hostState = snackbarHostState,
                modifier = Modifier.imePadding()
            )
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier.setup(paddingValues),
            verticalArrangement = Arrangement.spacedBy(MaterialTheme.dimens.spaceXL)
        ) {
            FullNameOutlinedTextField(
                value = state.fullName,
                onValueChange = { onEvent(RegisterEvent.FullName(it)) },
                onClear = { onEvent(RegisterEvent.ClearFullName) },
                isError = state.fullNameError != null
            )

            EmailOutlinedTextField(
                value = state.email,
                onValueChange = { onEvent(RegisterEvent.EmailChange(it)) },
                onClear = { onEvent(RegisterEvent.ClearEmail) },
                isError = state.emailError != null
            )

            PasswordOutlinedTextField(
                value = state.password,
                onValueChange = { onEvent(RegisterEvent.PasswordChange(it)) },
                isPasswordVisible = state.isPasswordVisible,
                togglePasswordVisibility = { onEvent(RegisterEvent.TogglePasswordVisibility) },
                isError = state.passwordError != null
            )

            Spacer(modifier = Modifier.weight(1f))

            AuthNavigation(
                next = AuthNavigationItem(
                    text = stringResource(Res.string.next),
                    action = { onEvent(RegisterEvent.RegisterClick) }
                ),
                back = AuthNavigationItem(
                    text = stringResource(Res.string.back),
                    action = { onEvent(RegisterEvent.BackClick) }
                )
            )
        }
    }
}

@Preview
@Composable
private fun RegisterUIPreview() {
    PreviewScaffold {
        RegisterUI(
            state = RegisterState(),
            onEvent = {},
            snackbarHostState = SnackbarHostState()
        )
    }
}