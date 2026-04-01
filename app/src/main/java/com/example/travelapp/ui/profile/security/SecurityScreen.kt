package com.example.travelapp.ui.profile.security

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.wrapContentWidth
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.travelapp.R
import com.example.travelapp.designsystem.components.Dialog
import com.example.travelapp.designsystem.components.LoadingDialog
import com.example.travelapp.designsystem.components.Navbar
import com.example.travelapp.designsystem.components.PrimaryButton
import com.example.travelapp.designsystem.components.SecondaryButton
import com.example.travelapp.designsystem.components.Toggle

@Composable
fun SecurityScreen(
    onNavigateClick: () -> Unit,
    onChangePasswordClick: () -> Unit,
    viewModel: SecurityScreenViewModel = hiltViewModel()
) {

    val state by viewModel.state.collectAsStateWithLifecycle()

    SecurityScreenContent(
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = 16.dp),
        state = state,
        onNavigateClick = onNavigateClick,
        onChangePasswordClick = onChangePasswordClick,
        onRememberMeChanged = { viewModel.ToggleRememberMe(it) },
        onDeleteProfileClick = { viewModel.DeleteProfile() },
        onSignOut = { viewModel.SignOut() },
        onRecentLoginRequiredDialogDismissed = { viewModel.DismissRecentLoginRequiredDialog() }
    )
}

@Composable
private fun SecurityScreenContent(
    state: SecurityUiState,
    onNavigateClick: () -> Unit,
    onChangePasswordClick: () -> Unit,
    onRememberMeChanged: (Boolean) -> Unit,
    onDeleteProfileClick: () -> Unit,
    onSignOut: () -> Unit,
    onRecentLoginRequiredDialogDismissed: () -> Unit,
    modifier: Modifier = Modifier
) {

    var isDeleteProfileDialogOpen by rememberSaveable {
        mutableStateOf(false)
    }

    LoadingDialog(open = state.isLoading)
    Column(modifier = modifier) {
        Navbar(
            modifier = Modifier
                .statusBarsPadding()
                .padding(vertical = 16.dp),
            title = stringResource(R.string.security),
            onNavigateClick = onNavigateClick,
            actions = {}
        )
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .verticalScroll(rememberScrollState())
        ) {
            RememberMeToggle(
                modifier = Modifier.fillMaxWidth(),
                checked = state.rememberMe,
                onCheckedChanged = onRememberMeChanged
            )
            if (state.isChangePasswordAvailable) {
                Spacer(modifier = Modifier.height(24.dp))
                SecondaryButton(
                    modifier = Modifier.fillMaxWidth(),
                    text = stringResource(R.string.change_password),
                    onClick = onChangePasswordClick
                )
            }
            Spacer(modifier = Modifier.height(24.dp))
            SecondaryButton(
                modifier = Modifier.fillMaxWidth(),
                text = stringResource(R.string.delete_profile),
                onClick = { isDeleteProfileDialogOpen = true }
            )
        }
    }

    DeleteProfileDialog(
        open = isDeleteProfileDialogOpen,
        onDelete = {
            onDeleteProfileClick()
            isDeleteProfileDialogOpen = false
        },
        onDismiss = { isDeleteProfileDialogOpen = false }
    )
    RecentLoginRequiredDialog(
        open = state.isRecentLoginRequiredDialogOpen,
        title = stringResource(R.string.sign_in_again),
        body = stringResource(R.string.to_delete_your_profile_recent_sign_in_is_required),
        positiveButtonText = stringResource(R.string.logout),
        negativeButtonText = stringResource(R.string.cancel),
        onPositiveButtonClick = onSignOut,
        onDismiss = onRecentLoginRequiredDialogDismissed
    )
}


@Composable
private fun DeleteProfileDialog(
    open: Boolean,
    onDelete: () -> Unit,
    onDismiss: () -> Unit
) {
    if (open) {
        Dialog(onDismissRequest = onDismiss) {
            Column(
                modifier = Modifier
                    .wrapContentWidth()
                    .padding(24.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text = stringResource(R.string.delete_profile),
                    color = MaterialTheme.colorScheme.onError,
                    style = MaterialTheme.typography.headlineSmall
                )

                HorizontalDivider(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 24.dp)
                )

                Text(
                    text = stringResource(R.string.are_you_sure_you_want_to_delete_profile),
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onPrimaryContainer,
                    textAlign = TextAlign.Center
                )

                Spacer(modifier = Modifier.height(24.dp))
                PrimaryButton(
                    modifier = Modifier.fillMaxWidth(),
                    text = stringResource(R.string.yes_delete),
                    onClick = onDelete
                )
                Spacer(modifier = Modifier.height(16.dp))
                SecondaryButton(
                    modifier = Modifier.fillMaxWidth(),
                    text = stringResource(R.string.cancel),
                    onClick = onDismiss
                )

            }
        }
    }
}

@Composable
private fun RememberMeToggle(
    checked: Boolean,
    onCheckedChanged: (Boolean) -> Unit,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier,
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(
            text = stringResource(R.string.remember_me),
            style = MaterialTheme.typography.headlineSmall,
            color = MaterialTheme.colorScheme.onPrimary
        )
        Toggle(checked = checked, onCheckedChange = onCheckedChanged)
    }
}
