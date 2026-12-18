package com.cornucopiacruise.ccl.feature.main.presentation.disabled

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import cclshift.shared.generated.resources.Res
import cclshift.shared.generated.resources.access_restricted
import cclshift.shared.generated.resources.account_disabled
import cclshift.shared.generated.resources.ic_outline_gpp_maybe_24
import cclshift.shared.generated.resources.your_account_access
import cclshift.shared.generated.resources.your_currently_dont_have
import com.cornucopiacruise.ccl.feature.core.presentation.setup
import com.cornucopiacruise.ccl.feature.main.presentation.component.AccountStatusContent

@Composable
fun DisabledScreen() {
    Scaffold { paddingValues ->
        AccountStatusContent(
            modifier = Modifier.setup(paddingValues),
            iconRes = Res.drawable.ic_outline_gpp_maybe_24,
            titleRes = Res.string.account_disabled,
            shortDescriptionRes = Res.string.your_account_access,
            descriptionRes = Res.string.your_currently_dont_have,
            statusRes = Res.string.access_restricted,
            warningColor = Color.Red
        )
    }
}

@Preview
@Composable
private fun DisabledScreenPreview() {
    MaterialTheme {
        DisabledScreen()
    }
}