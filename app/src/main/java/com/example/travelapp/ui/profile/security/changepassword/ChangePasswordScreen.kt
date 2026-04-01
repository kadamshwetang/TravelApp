package com.example.travelapp.ui.profile.security.changepassword

import android.widget.Toast
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.travelapp.R
import com.example.travelapp.designsystem.components.LoadingDialog
import com.example.travelapp.designsystem.components.Navbar
import com.example.travelapp.designsystem.components.PasswordInputField
import com.example.travelapp.designsystem.components.PrimaryButton
import com.example.travelapp.ui.profile.security.RecentLoginRequiredDialog

@Composable
fun ChangePasswordScreen(
    onNavigateUp: () -> Unit,
    viewModel: ChangePasswordScreenViewModel = hiltViewModel()
) {

    val state by viewModel.state.collectAsStateWithLifecycle()
    val context = LocalContext.current

    ChangePasswordScreenContent(
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = 16.dp),
        state = state,
        onNavigateClick = onNavigateUp,
        onChangeClick = { viewModel.Change() },
        onCurrentPasswordChanged = {
            viewModel.InputCurrentPassword(it)
        },
        onNewPasswordChanged = {
            viewModel.InputNewPassword(it)
        }
    )

    RecentLoginRequiredDialog(
        open = state.isRecentLoginRequiredDialogOpen,
        title = stringResource(R.string.sign_in_again),
        body = stringResource(R.string.to_delete_your_profile_recent_sign_in_is_required),
        positiveButtonText = stringResource(R.string.logout),
        negativeButtonText = stringResource(R.string.cancel),
        onPositiveButtonClick = { viewModel.SignOut() },
        onDismiss = { viewModel.RecentLoginRequiredDialogDismissed() }
    )

    if (state.isError) {
        Toast.makeText(
            context,
            stringResource(R.string.error_happened_please_try_again),
            Toast.LENGTH_SHORT
        ).show()
        viewModel.ErrorShown()
    }

    if (state.isChanged) {
        LaunchedEffect(Unit) {
            onNavigateUp()
        }
    }
}

@Composable
private fun ChangePasswordScreenContent(
    state: ChangePasswordUiState,
    onNavigateClick: () -> Unit,
    onChangeClick: () -> Unit,
    onCurrentPasswordChanged: (String) -> Unit,
    onNewPasswordChanged: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    LoadingDialog(open = state.isLoading)

    Column(modifier = modifier) {
        Navbar(
            modifier = Modifier
                .statusBarsPadding()
                .padding(vertical = 16.dp),
            title = stringResource(R.string.change_password),
            onNavigateClick = onNavigateClick,
            actions = {}
        )
        Column(
            modifier = Modifier
                .weight(1f)
                .padding(bottom = 24.dp)
                .verticalScroll(rememberScrollState())
        ) {

            PasswordInputField(
                modifier = Modifier.fillMaxWidth(),
                value = state.currentPassword,
                onValueChange = onCurrentPasswordChanged,
                isError = state.isWrongPassword,
                placeholderText = stringResource(R.string.current_password),
                supportingText = if (state.isWrongPassword) {
                    stringResource(R.string.wrong_password)
                } else {
                    null
                },
                keyboardOptions = KeyboardOptions(imeAction = ImeAction.Next)
            )
            Spacer(modifier = Modifier.height(24.dp))
            PasswordInputField(
                modifier = Modifier.fillMaxWidth(),
                value = state.newPassword,
                onValueChange = onNewPasswordChanged,
                placeholderText = stringResource(R.string.new_password),
                isError = state.isWeakPassword,
                supportingText = if (state.isWeakPassword) {
                    stringResource(R.string.password_must_be_at_least_6_characters)
                } else {
                    null
                }
            )
            Spacer(modifier = Modifier.height(24.dp))
            PrimaryButton(
                modifier = Modifier.fillMaxWidth(),
                text = stringResource(R.string.change),
                onClick = onChangeClick,
                enabled = state.isChangeButtonEnabled
            )
        }
    }
}