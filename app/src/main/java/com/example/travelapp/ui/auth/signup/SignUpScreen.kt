package com.example.travelapp.ui.auth.signup

import android.widget.Toast
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.travelapp.designsystem.components.AuthenticationHeading
import com.example.travelapp.designsystem.components.BackgroundSurface
import com.example.travelapp.designsystem.components.CheckBox
import com.example.travelapp.designsystem.components.DevicePreviews
import com.example.travelapp.designsystem.components.Dialog
import com.example.travelapp.designsystem.components.EmailInputField
import com.example.travelapp.designsystem.components.LoadingDialog
import com.example.travelapp.designsystem.components.Navbar
import com.example.travelapp.designsystem.components.PasswordInputField
import com.example.travelapp.designsystem.components.PrimaryButton
import com.example.travelapp.designsystem.components.SecondaryButton
import com.example.travelapp.designsystem.components.TextButton
import com.example.travelapp.designsystem.theme.TravelAppTheme
import kotlinx.coroutines.flow.filter
import kotlinx.coroutines.flow.map

@Composable
fun SignUpScreen(
    onNavigateClick: () -> Unit,
    onSignIn: () -> Unit,
    onFillProfile: () -> Unit,
    viewModel: SignUpScreenViewModel = hiltViewModel()
) {
    val context = LocalContext.current
    val state by viewModel.state.collectAsStateWithLifecycle()

    SignUpScreenContent(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .navigationBarsPadding()
            .statusBarsPadding(),
        state = state,
        onNavigateClick = onNavigateClick,
        onSignIn = onSignIn,
        onSignUp = { viewModel.SignUp() },
        onEmailChanged = { viewModel.InputEmail(it) },
        onPasswordChanged = { viewModel.InputPassword(it) },
        onRememberMeChanged = { viewModel.CheckRememberMe() },
        onAccountExistDialogCancel = { viewModel.CloseAccountAlreadyExistDialog() },
    )

    LaunchedEffect(state) {
        viewModel.state.map { it.signInError }
            .filter { it }
            .collect {
                Toast.makeText(
                    context,
                    "Please try again. Something went wrong!",
                    Toast.LENGTH_SHORT
                ).show()
                viewModel.SignInErrorShown()
            }
    }

    if (state.userCreated) {
        LaunchedEffect(Unit) {
            onFillProfile()
        }
    }

}

@Composable
private fun SignUpScreenContent(
    state: SignUpUiState,
    onNavigateClick: () -> Unit,
    onEmailChanged: (String) -> Unit,
    onPasswordChanged: (String) -> Unit,
    onRememberMeChanged: (Boolean) -> Unit,
    onSignUp: () -> Unit,
    onSignIn: () -> Unit,
    onAccountExistDialogCancel: () -> Unit,
    modifier: Modifier = Modifier
) {
    LoadingDialog(open = state.isLoading)
    AccountExistDialog(
        open = state.isEmailAlreadyInUseDialogOpen,
        onNavigateToSignIn = onSignIn,
        onCancel = onAccountExistDialogCancel
    )

    Column(
        modifier = modifier.padding(bottom = 24.dp),
        verticalArrangement = Arrangement.SpaceBetween
    ) {
        Navbar(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp),
            title = "",
            onNavigateClick = onNavigateClick,
            actions = {}
        )
        AuthenticationHeading(
            modifier = Modifier
                .padding(horizontal = 24.dp)
                .fillMaxWidth()
                .align(Alignment.CenterHorizontally),
            text = "Create your account"
        )

        Spacer(modifier = Modifier.weight(1f))
        Column(
            modifier = Modifier
                .padding(horizontal = 24.dp)
                .fillMaxWidth(),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            EmailInputField(
                modifier = Modifier.fillMaxWidth(),
                value = state.email,
                onValueChange = onEmailChanged,
                isError = !state.isValidEmail,
                supportingText = if (!state.isValidEmail) "Invalid email" else null,
                keyboardOptions = KeyboardOptions(imeAction = ImeAction.Next)
            )
            Spacer(modifier = Modifier.height(24.dp))
            PasswordInputField(
                modifier = Modifier.fillMaxWidth(),
                value = state.password,
                onValueChange = onPasswordChanged,
                isError = !state.isValidPassword,
                supportingText = if (!state.isValidPassword) "Invalid password" else null
            )
            Spacer(modifier = Modifier.height(24.dp))
            CheckBox(
                text = "Remember me",
                checked = state.rememberMe,
                onCheckedChange = onRememberMeChanged
            )
            Spacer(modifier = Modifier.height(24.dp))
            PrimaryButton(
                modifier = Modifier.fillMaxWidth(),
                text = "Sign up",
                onClick = onSignUp,
                enabled = state.isSignUpButtonEnabled
            )
        }

        Spacer(modifier = Modifier.weight(1f))

        Row(
            modifier = Modifier
                .padding(horizontal = 24.dp)
                .fillMaxWidth(),
            horizontalArrangement = Arrangement.Center,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "Already have an account?",
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurface
            )
            TextButton(
                text = "Sign in", onClick = onSignIn
            )
        }
    }
}

@Composable
private fun AccountExistDialog(
    open: Boolean,
    onNavigateToSignIn: () -> Unit,
    onCancel: () -> Unit
) {
    if (open) {
        Dialog(
            onDismissRequest = onCancel,
            shape = MaterialTheme.shapes.large
        ) {
            Column(
                modifier = Modifier.padding(32.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text = "Account Exists",
                    style = MaterialTheme.typography.headlineSmall,
                    color = MaterialTheme.colorScheme.onSurface,
                    textAlign = TextAlign.Center
                )
                Spacer(modifier = Modifier.height(16.dp))
                Text(
                    text = "This email is already in use with another account!",
                    style = MaterialTheme.typography.bodyLarge,
                    color = MaterialTheme.colorScheme.onSurface,
                    textAlign = TextAlign.Center
                )
                Spacer(modifier = Modifier.height(32.dp))
                PrimaryButton(
                    modifier = Modifier.fillMaxWidth(),
                    text = "Go to sign in",
                    onClick = onNavigateToSignIn
                )
                Spacer(modifier = Modifier.height(16.dp))
                SecondaryButton(
                    modifier = Modifier.fillMaxWidth(),
                    text = "Cancel",
                    onClick = onCancel
                )
            }
        }
    }
}

@DevicePreviews
@Composable
private fun SignUpScreenContentPreview() {
    TravelAppTheme {
        BackgroundSurface {
            SignUpScreenContent(
                state = SignUpUiState(
                    email = "example@mail.com",
                    password = "password123"
                ),
                onNavigateClick = {},
                onEmailChanged = {},
                onPasswordChanged = {},
                onRememberMeChanged = {},
                onSignUp = {},
                onSignIn = {},
                onAccountExistDialogCancel = {}
            )
        }
    }
}

@DevicePreviews
@Composable
private fun AccountExistDialogPreview() {
    TravelAppTheme {
        BackgroundSurface {
            AccountExistDialog(
                open = true,
                onNavigateToSignIn = {},
                onCancel = {}
            )
        }
    }
}
