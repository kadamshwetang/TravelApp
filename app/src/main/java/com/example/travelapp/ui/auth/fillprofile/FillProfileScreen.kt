package com.example.travelapp.ui.auth.fillprofile

import android.widget.Toast
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.PickVisualMediaRequest
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExposedDropdownMenuBox
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.travelapp.R
import com.example.travelapp.designsystem.components.Avatar
import com.example.travelapp.designsystem.components.AvatarType
import com.example.travelapp.designsystem.components.BackgroundSurface
import com.example.travelapp.designsystem.components.DatePickerDialog
import com.example.travelapp.designsystem.components.DevicePreviews
import com.example.travelapp.designsystem.components.InputField
import com.example.travelapp.designsystem.components.InputFieldDefaults
import com.example.travelapp.designsystem.components.LoadingDialog
import com.example.travelapp.designsystem.components.Navbar
import com.example.travelapp.designsystem.components.PrimaryButton
import com.example.travelapp.designsystem.theme.TravelAppTheme
import com.example.travelapp.domain.valueobjects.Gender
import com.example.travelapp.domain.valueobjects.nameStringResId
import com.example.travelapp.utils.toUiString
import java.time.LocalDate

@Composable
fun FillProfileScreen(
    onNavigateClick: () -> Unit,
    viewModel: FillProfileScreenViewModel = hiltViewModel()
) {

    val state by viewModel.state.collectAsStateWithLifecycle()
    val context = LocalContext.current
    val photoPickerLauncher =
        rememberLauncherForActivityResult(ActivityResultContracts.PickVisualMedia()) { uri ->
            uri?.let {
                viewModel.updatePhoto(uri)
            }
        }
    SignUpFillProfileContent(
        modifier = Modifier
            .fillMaxSize()
            .statusBarsPadding(),
        state = state,
        onNavigateClick = onNavigateClick,
        onEditPhotoClick = {
            photoPickerLauncher.launch(PickVisualMediaRequest((ActivityResultContracts.PickVisualMedia.ImageOnly)))
        },
        onDeletePhoto = { viewModel.updatePhoto(null) },
        onContinueClick = { viewModel.continueClicked() },
        onFullNameChanged = { viewModel.inputFullName(it) },
        onDateChanged = { viewModel.selectDateOfBirth(it) },
        onGenderChanged = { viewModel.selectGender(it) },
        onDateOfBirthClick = { viewModel.clickDateOfBirth() },
        onDatePickerDismiss = { viewModel.dismissDatePicker() },
    )

    if (state.profileUpdated) {
        LaunchedEffect(Unit) {
            onNavigateClick()
        }
    }

    if (state.isError) {
        Toast.makeText(
            context,
            "Please Try Again. There was an error",
            Toast.LENGTH_SHORT
        ).show()
        viewModel.errorShown()
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun SignUpFillProfileContent(
    state: FillProfileUiState,
    onNavigateClick: () -> Unit,
    onEditPhotoClick: () -> Unit,
    onDeletePhoto: () -> Unit,
    onContinueClick: () -> Unit,
    onFullNameChanged: (String) -> Unit,
    onDateOfBirthClick: () -> Unit,
    onGenderChanged: (gender: Gender) -> Unit,
    onDateChanged: (date: LocalDate?) -> Unit,
    onDatePickerDismiss: () -> Unit,
    modifier: Modifier = Modifier
) {
    LoadingDialog(open = state.isLoading)
    DatePickerDialog(open = state.isDatePickerOpen,
        onDismiss = onDatePickerDismiss,
        initialSelectedDate = state.dateOfBirth,
        onSelect = onDateChanged
    )
    Scaffold(
        modifier = modifier,
        containerColor = MaterialTheme.colorScheme.surface, // Updated to standard M3 surface
        topBar = {
            Navbar(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                title = "Fill your profile",
                onNavigateClick = onNavigateClick,
                actions = {}
            )
        },
        bottomBar = {
            SignUpFillProfileBottomBar(
                enabled = state.isContinueButtonEnabled,
                onClick = onContinueClick
            )
        },
        content = { scaffoldPadding ->
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp)
                    .padding(scaffoldPadding)
                    .verticalScroll(rememberScrollState()),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Avatar(
                    modifier = Modifier.size(100.dp),
                    uri = state.photoUri,
                    onEditClick = onEditPhotoClick,
                    onDeletePhoto = onDeletePhoto,
                    type = AvatarType.EDIT
                )
                Spacer(modifier = Modifier.height(24.dp))
                FullNameInput(
                    modifier = Modifier.fillMaxWidth(),
                    value = state.fullName,
                    onValueChange = onFullNameChanged
                )
                Spacer(modifier = Modifier.height(24.dp))
                DateOfBirth(
                    modifier = Modifier.fillMaxWidth(),
                    value = state.dateOfBirth.toUiString(),
                    onClick = onDateOfBirthClick
                )
                Spacer(modifier = Modifier.height(24.dp))
                GenderInput(
                    modifier = Modifier.fillMaxWidth(),
                    gender = state.gender,
                    onValueChanged = onGenderChanged
                )
            }
        }
    )
}

@Composable
private fun FullNameInput(
    value: String,
    onValueChange: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    InputField(
        modifier = modifier,
        value = value,
        onValueChange = onValueChange,
        placeholderText = stringResource(R.string.full_name)
    )
}

@Composable
private fun DateOfBirth(
    value: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    InputField(
        modifier = modifier
            .clip(InputFieldDefaults.shape)
            .clickable(onClick = onClick), // Removed background color hack
        value = value,
        enabled = false, // Keeps it read-only
        onValueChange = {},
        placeholderText = "Date of birth",
        trailingIcon = {
            Icon(
                modifier = Modifier.size(InputFieldDefaults.iconSize),
                painter = painterResource(R.drawable.ic_calendar),
                contentDescription = null
            )
        }
    )
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun GenderInput(
    gender: Gender?,
    onValueChanged: (gender: Gender) -> Unit,
    modifier: Modifier = Modifier
) {
    var expanded by remember { mutableStateOf(false) }

    ExposedDropdownMenuBox(
        modifier = modifier,
        expanded = expanded,
        onExpandedChange = { expanded = it }
    ) {
        Column {
            InputField(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(InputFieldDefaults.shape)
                    .clickable { expanded = true },
                value = gender?.let { stringResource(it.nameStringResId) } ?: "",
                enabled = false, // Keeps it read-only
                onValueChange = {},
                placeholderText = "Gender",
                trailingIcon = {
                    Icon(
                        modifier = Modifier.size(InputFieldDefaults.iconSize),
                        painter = painterResource(R.drawable.ic_arrow_down_2),
                        contentDescription = null
                    )
                }
            )
            Spacer(modifier = Modifier.height(4.dp))
        }

        ExposedDropdownMenu(
            modifier = Modifier,
            expanded = expanded,
            onDismissRequest = { expanded = false },
            // Removed explicit shape/colors to use M3 dropdown defaults
        ) {
            DropdownMenuItem(
                text = {
                    Text(
                        text = stringResource(Gender.MALE.nameStringResId),
                        color = MaterialTheme.colorScheme.onSurface // Updated to standard text color
                    )
                },
                onClick = {
                    onValueChanged(Gender.MALE)
                    expanded = false
                }
            )
            DropdownMenuItem(
                text = {
                    Text(
                        text = stringResource(Gender.FEMALE.nameStringResId),
                        color = MaterialTheme.colorScheme.onSurface // Updated to standard text color
                    )
                },
                onClick = {
                    onValueChanged(Gender.FEMALE)
                    expanded = false
                }
            )
        }
    }
}

@Composable
private fun SignUpFillProfileBottomBar(
    enabled: Boolean,
    onClick: () -> Unit
) {
    PrimaryButton(
        modifier = Modifier
            .fillMaxWidth()
            .padding(24.dp),
        text = "Continue",
        enabled = enabled,
        onClick = onClick
    )
}
// --- PREVIEWS ---

@DevicePreviews
@Composable
private fun ProfileScreenPreview_Empty() {
    TravelAppTheme {
        BackgroundSurface {
            // Using the stateless content directly to avoid Hilt ViewModel crashes in preview
            SignUpFillProfileContent(
                state = FillProfileUiState(
                    isLoading = false,
                    isDatePickerOpen = false,
                    dateOfBirth = null,
                    photoUri = null,
                    fullName = "",
                    gender = null,
//                    isContinueButtonEnabled = false,
                    profileUpdated = false,
                    isError = false
                ),
                onNavigateClick = {},
                onEditPhotoClick = {},
                onDeletePhoto = {},
                onContinueClick = {},
                onFullNameChanged = {},
                onDateOfBirthClick = {},
                onGenderChanged = {},
                onDateChanged = {},
                onDatePickerDismiss = {}
            )
        }
    }
}

@DevicePreviews
@Composable
private fun ProfileScreenPreview_Filled() {
    TravelAppTheme {
        BackgroundSurface {
            SignUpFillProfileContent(
                state = FillProfileUiState(
                    isLoading = false,
                    isDatePickerOpen = false,
                    dateOfBirth = LocalDate.of(1995, 8, 15),
                    photoUri = null,
                    fullName = "Jane Doe",
                    gender = Gender.FEMALE,
//                    isContinueButtonEnabled = true, // Enables the Continue button at bottom
                    profileUpdated = false,
                    isError = false
                ),
                onNavigateClick = {},
                onEditPhotoClick = {},
                onDeletePhoto = {},
                onContinueClick = {},
                onFullNameChanged = {},
                onDateOfBirthClick = {},
                onGenderChanged = {},
                onDateChanged = {},
                onDatePickerDismiss = {}
            )
        }
    }
}