package com.cornucopiacruise.ccl.feature.auth.presentation.component

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import com.cornucopiacruise.ccl.ui.theme.dimens

@Composable
fun AuthNavigation(
    next: AuthNavigationItem,
    back: AuthNavigationItem
) {
    Box(
        modifier = Modifier.fillMaxWidth(),
        contentAlignment = Alignment.CenterEnd
    ) {
        Row(
            horizontalArrangement = Arrangement.spacedBy(MaterialTheme.dimens.spaceM),
            verticalAlignment = Alignment.CenterVertically
        ) {
            TextButton(
                onClick = back.action,
                content = {
                    Text(
                        text = back.text
                    )
                }
            )

            FilledTonalButton(
                onClick = next.action,
                content = {
                    Text(
                        text = next.text
                    )
                }
            )
        }
    }
}

data class AuthNavigationItem(
    val text: String,
    val action: () -> Unit
)