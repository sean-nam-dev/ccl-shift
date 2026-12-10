package com.cornucopiacruise.ccl.feature.auth.presentation.signIn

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
import com.cornucopiacruise.ccl.feature.auth.presentation.component.PasswordOutlinedTextField
import com.cornucopiacruise.ccl.feature.core.presentation.setup
import com.cornucopiacruise.ccl.feature.core.presentation.PreviewScaffold
import com.cornucopiacruise.ccl.ui.theme.dimens
import org.jetbrains.compose.resources.stringResource

@Composable
fun SignInUI(
    state: SignInState,
    onEvent: (SignInEvent) -> Unit,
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
            EmailOutlinedTextField(
                value = state.email,
                onValueChange = { onEvent(SignInEvent.EmailChange(it)) },
                onClear = { onEvent(SignInEvent.EmailClear) },
                isError = state.emailError != null
            )

            PasswordOutlinedTextField(
                value = state.password,
                onValueChange = { onEvent(SignInEvent.PasswordChange(it)) },
                isPasswordVisible = state.isPasswordVisible,
                togglePasswordVisibility = { onEvent(SignInEvent.TogglePasswordVisibility) },
                isError = false
            )

            Spacer(modifier = Modifier.weight(1F))

            AuthNavigation(
                next = AuthNavigationItem(
                    text = stringResource(Res.string.next),
                    action = { onEvent(SignInEvent.SignInClick) }
                ),
                back = AuthNavigationItem(
                    text = stringResource(Res.string.back),
                    action = { onEvent(SignInEvent.BackClick) }
                )
            )
        }
    }
}

@Preview
@Composable
private fun SignInUIPreview() {
    PreviewScaffold {
        SignInUI(
            state = SignInState(),
            snackbarHostState = SnackbarHostState(),
            onEvent = {}
        )
    }
}