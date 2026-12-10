package com.cornucopiacruise.ccl.feature.auth.presentation.welcome

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import cclshift.shared.generated.resources.Res
import cclshift.shared.generated.resources.compose_multiplatform
import cclshift.shared.generated.resources.cornucopia_cruise_lines_shift
import cclshift.shared.generated.resources.create_account
import cclshift.shared.generated.resources.sign_in
import com.cornucopiacruise.ccl.feature.core.presentation.setup
import com.cornucopiacruise.ccl.feature.core.presentation.PreviewScaffold
import com.cornucopiacruise.ccl.ui.theme.dimens
import org.jetbrains.compose.resources.painterResource
import org.jetbrains.compose.resources.stringResource

@Composable
fun WelcomeUI(
    onEvent: (WelcomeEvent) -> Unit
) {
    Scaffold { paddingValues ->
        Box(
            modifier = Modifier.setup(paddingValues),
            contentAlignment = Alignment.Center
        ) {
            Column(
                verticalArrangement = Arrangement.spacedBy(MaterialTheme.dimens.spaceS),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Icon(
                    modifier = Modifier.size(50.dp),
                    painter = painterResource(Res.drawable.compose_multiplatform),
                    contentDescription = null
                )

                Text(
                    text = stringResource(Res.string.cornucopia_cruise_lines_shift)
                )

                FilledTonalButton(
                    modifier = Modifier.padding(top = MaterialTheme.dimens.spaceM),
                    onClick = { onEvent(WelcomeEvent.SignInClick) },
                    content = {
                        Text(
                            text = stringResource(Res.string.sign_in)
                        )
                    }
                )

                TextButton(
                    onClick = { onEvent(WelcomeEvent.CreateAccountClick) },
                    content = {
                        Text(
                            text = stringResource(Res.string.create_account)
                        )
                    }
                )
            }
        }
    }
}

@Preview
@Composable
private fun WelcomeUIPreview() {
    PreviewScaffold {
        WelcomeUI {  }
    }
}