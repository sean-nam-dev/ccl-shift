package com.cornucopiacruise.ccl.feature.main.presentation.profileUnavailable

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import cclshift.shared.generated.resources.Res
import cclshift.shared.generated.resources.ic_outline_person_cancel_24
import cclshift.shared.generated.resources.ic_outlined_perm_identity_24
import cclshift.shared.generated.resources.profile_not_found
import cclshift.shared.generated.resources.profile_unavailable
import cclshift.shared.generated.resources.we_couldnt_find
import cclshift.shared.generated.resources.your_account_is_authenticated
import com.cornucopiacruise.ccl.feature.core.presentation.setup
import com.cornucopiacruise.ccl.feature.main.presentation.component.AccountStatusContent

@Composable
fun ProfileUnavailableScreen() {
    Scaffold { paddingValues ->
        AccountStatusContent(
            modifier = Modifier.setup(paddingValues),
            iconRes = Res.drawable.ic_outline_person_cancel_24,
            titleRes = Res.string.profile_unavailable,
            shortDescriptionRes = Res.string.we_couldnt_find,
            descriptionRes = Res.string.your_account_is_authenticated,
            statusRes = Res.string.profile_not_found,
            warningColor = Color.Black
        )
    }
}

@Preview
@Composable
private fun ProfileUnavailableScreenPreview() {
    MaterialTheme {
        ProfileUnavailableScreen()
    }
}