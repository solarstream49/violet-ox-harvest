package com.Qifrore4.Cinhul.presentation.dialog

import androidx.compose.material3.AlertDialog
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.res.stringResource
import com.Qifrore4.Cinhul.R
import com.Qifrore4.Cinhul.core.theme.BgRaised
import com.Qifrore4.Cinhul.core.theme.PrimaryLight
import com.Qifrore4.Cinhul.core.theme.TextPrimary
import com.Qifrore4.Cinhul.core.theme.TextSecondary

@Composable
fun PauseDialog(onResume: () -> Unit, onMenu: () -> Unit) {
    AlertDialog(
        onDismissRequest = onResume,
        containerColor = BgRaised,
        titleContentColor = TextPrimary,
        textContentColor = TextSecondary,
        title = {
            Text(
                text = stringResource(R.string.pause_title),
                style = MaterialTheme.typography.headlineMedium
            )
        },
        text = {
            Text(
                text = stringResource(R.string.pause_body),
                style = MaterialTheme.typography.bodyMedium
            )
        },
        confirmButton = {
            TextButton(onClick = onResume) {
                Text(
                    text = stringResource(R.string.resume),
                    style = MaterialTheme.typography.titleMedium,
                    color = PrimaryLight
                )
            }
        },
        dismissButton = {
            TextButton(onClick = onMenu) {
                Text(
                    text = stringResource(R.string.menu),
                    style = MaterialTheme.typography.titleMedium,
                    color = TextSecondary
                )
            }
        }
    )
}
