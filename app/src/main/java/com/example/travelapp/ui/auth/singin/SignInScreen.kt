package com.example.travelapp.ui.auth.singin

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
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.travelapp.designsystem.components.AuthenticationHeading
import com.example.travelapp.designsystem.components.BackgroundSurface
import com.example.travelapp.designsystem.components.CheckBox
import com.example.travelapp.designsystem.components.DevicePreviews
import com.example.travelapp.designsystem.components.EmailInputField
import com.example.travelapp.designsystem.components.LoadingDialog
import com.example.travelapp.designsystem.components.Navbar
import com.example.travelapp.designsystem.components.PasswordInputField
import com.example.travelapp.designsystem.components.PrimaryButton
import com.example.travelapp.designsystem.components.TextButton
import com.example.travelapp.designsystem.theme.TravelAppTheme
import kotlinx.coroutines.flow.filter
import kotlinx.coroutines.flow.map

@Composable
fun SignInScreen(
    onNavigateClick: () -> Unit,
    onSignUp: () -> Unit,
    onForgotPassword: () -> Unit,
    onNavigateToHome: () -> Unit,
    viewModel: SignInViewModel = hiltViewModel()
) {
    val state by viewModel.state.collectAsStateWithLifecycle()
    val context = LocalContext.current

    LoadingDialog(open = state.isLoading)

    SignInScreenContent(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .navigationBarsPadding()
            .statusBarsPadding(),
        state = state,
        onNavigateClick = onNavigateClick,
        onSignUp = onSignUp,
        onForgotPassword = onForgotPassword,
        onSignIn = { viewModel.SignIn() },
        onEmailChanged = { viewModel.InputEmail(it) },
        onPasswordChanged = { viewModel.InputPassword(it) },
        onRememberMeChanged = { viewModel.CheckRememberMe() }
    )

    if (state.isSignInSuccessful) {
        LaunchedEffect(Unit) {
            onNavigateToHome()
        }
    }

    LaunchedEffect(state.signInError) {
        viewModel.state.map { it.signInError }
            .filter { it }
            .collect {
                Toast.makeText(
                    context,
                    "Couldn't sign in. Something went wrong!",
                    Toast.LENGTH_SHORT
                ).show()
                viewModel.SignInErrorShown()
            }
    }

    LaunchedEffect(state.wrongPassword) {
        viewModel.state.map { it.wrongPassword }
            .filter { it }
            .collect {
                Toast.makeText(
                    context,
                    "Wrong password",
                    Toast.LENGTH_SHORT
                ).show()
                viewModel.WrongPasswordErrorShown()
            }
    }

    LaunchedEffect(state.userNotFound) {
        viewModel.state.map { it.userNotFound }
            .filter { it }
            .collect {
                Toast.makeText(
                    context,
                    "User not found",
                    Toast.LENGTH_SHORT
                ).show()
                viewModel.UserNotFoundErrorShown()
            }
    }
}

@Composable
private fun SignInScreenContent(
    state: SignInUiState,
    onNavigateClick: () -> Unit,
    onSignUp: () -> Unit,
    onForgotPassword: () -> Unit,
    modifier: Modifier = Modifier,
    onEmailChanged: (String) -> Unit,
    onPasswordChanged: (String) -> Unit,
    onRememberMeChanged: (Boolean) -> Unit,
    onSignIn: () -> Unit
) {
    Column(
        modifier = modifier.fillMaxWidth()
            .padding(vertical = 24.dp)
    ) {
//        Navbar(
//            modifier = Modifier
//                .fillMaxWidth()
//                .padding(horizontal = 16.dp),
//            title = "",
//            onNavigateClick = onNavigateClick,
//            actions = {}
//        )
        AuthenticationHeading(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 24.dp),
            text = "Login to your account"
        )

        Spacer(modifier = Modifier.weight(1f))

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 24.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            EmailInputField(
                modifier = Modifier.fillMaxWidth(),
                value = state.email,
                onValueChange = onEmailChanged,
                isError = !state.isValidEmail,
                supportingText = if (!state.isValidEmail) "Invalid email" else null
            )
            Spacer(modifier = Modifier.height(24.dp))
            PasswordInputField(
                modifier = Modifier.fillMaxWidth(),
                value = state.password,
                onValueChange = onPasswordChanged,
                isError = false,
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
                text = "Sign In",
                onClick = onSignIn,
                enabled = state.isSignInButtonEnabled
            )
            Spacer(modifier = Modifier.height(24.dp))
            TextButton(
                text = "Forgot password",
                onClick = onForgotPassword
            )
        }

        Spacer(modifier = Modifier.weight(1f))

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 24.dp),
            horizontalArrangement = Arrangement.Center,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "Don't Have an account",
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurface
            )
            TextButton(
                text = "Sign Up", onClick = onSignUp
            )
        }
    }
}

//Preview

@DevicePreviews
@Composable
fun SignInScreenPreview(){
    TravelAppTheme() {
        BackgroundSurface() {
            SignInScreenContent(
                onNavigateClick = {},
                onSignUp = {},
                onForgotPassword = {},
                state = SignInUiState(
                    email = "abcd@testmail.com",
                    password = "123456"
                ),
                onEmailChanged = {},
                onPasswordChanged = {},
                onRememberMeChanged = {},
                onSignIn = {}
            )
        }
    }
}