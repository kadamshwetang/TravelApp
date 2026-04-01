package com.example.travelapp.ui.auth.authentication

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.travelapp.R
import com.example.travelapp.designsystem.components.AuthenticationHeading
import com.example.travelapp.designsystem.components.BackgroundSurface
import com.example.travelapp.designsystem.components.DevicePreviews
import com.example.travelapp.designsystem.components.ThemePreviews
import com.example.travelapp.designsystem.components.LoadingDialog
import com.example.travelapp.designsystem.components.PrimaryButton
import com.example.travelapp.designsystem.components.TextButton
import com.example.travelapp.designsystem.theme.TravelAppTheme

@Composable
fun AuthenticationScreen(
    onSignUp: () -> Unit,
    onSignInWithPassword: () -> Unit,
    onNavigateToFillProfile: () -> Unit,
    viewModel: AuthenticationScreenViewModel = hiltViewModel()
){
    val state by viewModel.state.collectAsStateWithLifecycle()
    LoadingDialog(open = state.loading)

    AuthenticationScreenContent(
        modifier = Modifier.navigationBarsPadding(),
        onSignUp = onSignUp,
        onSignInWithPasswordClick = onSignInWithPassword
    )

    if (state.signedUpNewUser) {
        LaunchedEffect(Unit) {
            onNavigateToFillProfile()
        }
    }
}

@Composable
fun AuthenticationScreenContent(
    modifier: Modifier = Modifier,
    onSignUp: () -> Unit,
    onSignInWithPasswordClick: () -> Unit,
) {
    Column(modifier.padding(24.dp)) {
        Column(
            modifier = Modifier.weight(1f),
            verticalArrangement = Arrangement.SpaceEvenly
        ) {
            AuthenticationHeading(
                modifier = Modifier.fillMaxWidth(),
                text = stringResource(R.string.let_s_sign_in),
                textAlign = TextAlign.Center
            )

            Row(modifier = Modifier
                .fillMaxWidth(),
                horizontalArrangement = Arrangement.Center
            ) {
                PrimaryButton(
                    text = "Sign in with password",
                    onClick = onSignInWithPasswordClick
                )
            }
        }

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 48.dp),
            horizontalArrangement = Arrangement.Center,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "Don't have an account?",
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurface
            )
            TextButton(
                text = "Sign up", onClick = onSignUp
            )
        }
    }
}


@Composable
@DevicePreviews
fun AuthScreenPreview(){
    TravelAppTheme(){
        BackgroundSurface() {
            AuthenticationScreen(
                onSignUp = {},
                onSignInWithPassword = {},
                onNavigateToFillProfile = {},
            )
        }
    }
}