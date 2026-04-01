package com.example.travelapp.designsystem.components

import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.text.selection.TextSelectionColors
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.composed
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.takeOrElse
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardCapitalization
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.unit.dp
import com.example.travelapp.R
import com.example.travelapp.designsystem.theme.TravelAppTheme

fun Modifier.clickableWithoutIndication(
    onClick: () -> Unit
): Modifier = composed {
    clickable(
        indication = null,
        onClick = onClick,
        interactionSource = remember { MutableInteractionSource() }
    )
}

object InputFieldDefaults {
    val iconSize = 20.dp

    val shape
        @Composable get() = MaterialTheme.shapes.small

    @Composable
    fun textColor() = MaterialTheme.colorScheme.onSurface

    @Composable
    fun placeholderColor() = MaterialTheme.colorScheme.onSurfaceVariant

    @Composable
    fun focusedBorderColor() = MaterialTheme.colorScheme.primary

    @Composable
    fun unfocusedBorderColor() = MaterialTheme.colorScheme.outline

    @Composable
    fun containerColor() = MaterialTheme.colorScheme.surface

    @Composable
    fun unfocusedIconColor(customColor: Color, isPlaceholder: Boolean) = customColor.takeOrElse {
        MaterialTheme.colorScheme.onSurfaceVariant
    }

    @Composable
    fun focusedIconColor() = MaterialTheme.colorScheme.onSurface

    @Composable
    fun cursorColor() = MaterialTheme.colorScheme.primary

    @Composable
    fun selectionColors() = TextSelectionColors(
        handleColor = MaterialTheme.colorScheme.primary,
        backgroundColor = MaterialTheme.colorScheme.primary.copy(alpha = 0.4f)
    )

    @Composable
    fun errorColor() = MaterialTheme.colorScheme.error

    @Composable
    fun disabledColor() = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.38f)

    @Composable
    fun disabledBorderColor() = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.12f)
}
@Composable
fun InputField(
    modifier: Modifier = Modifier,
    value: String = "Input Field",
    onValueChange: (String) -> Unit = {},
    placeholderText: String = "Input Field",
    leadingIcon: @Composable (() -> Unit)? = null,
    trailingIcon: @Composable (() -> Unit)? = null,
    enabled: Boolean = true,
    isError: Boolean = false,
    supportingText: String? = null,
    textStyle: TextStyle = MaterialTheme.typography.bodyMedium,
    unfocusedLeadingIconColor: Color = Color.Unspecified,
    unfocusedTrailingIconColor: Color = Color.Unspecified,
    keyboardActions: KeyboardActions = KeyboardActions.Default,
    keyboardOptions: KeyboardOptions = KeyboardOptions.Default,
    visualTransformation: VisualTransformation = VisualTransformation.None,
    interactionSource: MutableInteractionSource = remember { MutableInteractionSource() }
) {

    val isPlaceholder by remember(value.isEmpty()) { mutableStateOf(value.isEmpty()) }

    val colors = OutlinedTextFieldDefaults.colors(
        focusedTextColor = InputFieldDefaults.textColor(),
        unfocusedTextColor = InputFieldDefaults.textColor(),
        unfocusedPlaceholderColor = InputFieldDefaults.placeholderColor(),
        focusedPlaceholderColor = InputFieldDefaults.placeholderColor(),
        focusedBorderColor = InputFieldDefaults.focusedBorderColor(),
        unfocusedBorderColor = InputFieldDefaults.unfocusedBorderColor(),
        focusedContainerColor = InputFieldDefaults.containerColor(),
        unfocusedContainerColor = InputFieldDefaults.containerColor(),
        unfocusedLeadingIconColor = InputFieldDefaults.unfocusedIconColor(
            customColor = unfocusedLeadingIconColor,
            isPlaceholder = isPlaceholder
        ),
        focusedLeadingIconColor = InputFieldDefaults.focusedIconColor(),
        unfocusedTrailingIconColor = InputFieldDefaults.unfocusedIconColor(
            customColor = unfocusedTrailingIconColor,
            isPlaceholder = isPlaceholder
        ),
        focusedTrailingIconColor = InputFieldDefaults.focusedIconColor(),
        cursorColor = InputFieldDefaults.cursorColor(),
        selectionColors = InputFieldDefaults.selectionColors(),
        errorBorderColor = InputFieldDefaults.errorColor(),
        errorCursorColor = InputFieldDefaults.errorColor(),
        errorLeadingIconColor = InputFieldDefaults.errorColor(),
        errorTrailingIconColor = InputFieldDefaults.errorColor(),
        errorSupportingTextColor = InputFieldDefaults.errorColor(),

        // FIXED: Proper disabled state colors
        disabledBorderColor = InputFieldDefaults.disabledBorderColor(),
        disabledTrailingIconColor = InputFieldDefaults.disabledColor(),
        disabledLeadingIconColor = InputFieldDefaults.disabledColor(),
        disabledPlaceholderColor = InputFieldDefaults.disabledColor(),
        disabledTextColor = InputFieldDefaults.disabledColor()
    )

    OutlinedTextField(
        modifier = modifier, // Removed the background hack
        value = value,
        onValueChange = onValueChange,
        textStyle = textStyle,
        enabled = enabled,
        singleLine = true,
        shape = InputFieldDefaults.shape,
        colors = colors,
        placeholder = {
            Text(
                text = placeholderText,
                style = MaterialTheme.typography.bodyMedium
            )
        },
        leadingIcon = leadingIcon,
        trailingIcon = trailingIcon,
        isError = isError,
        supportingText = supportingText?.let { { Text(text = it) } },
        keyboardActions = keyboardActions,
        keyboardOptions = keyboardOptions,
        visualTransformation = visualTransformation,
        interactionSource = interactionSource,
    )
}

@Composable
fun UsernameInputField(
    modifier: Modifier = Modifier,
    value: String = "Username",
    onValueChange: (String) -> Unit = {},
    isError: Boolean = false,
    supportingText: String? = null
) {
    InputField(
        modifier = modifier,
        value = value,
        onValueChange = onValueChange,
        placeholderText = "Username",
        supportingText = supportingText,
        isError = isError,
        leadingIcon = {
            Icon(
                modifier = Modifier.size(InputFieldDefaults.iconSize),
                painter = painterResource(id = R.drawable.ic_profile),
                contentDescription = "Profile Icon"
            )
        },
        keyboardOptions = KeyboardOptions(capitalization = KeyboardCapitalization.Words)
    )
}

@Composable
fun PasswordInputField(
    modifier: Modifier = Modifier,
    value: String = "Password",
    onValueChange: (String) -> Unit = {},
    isError: Boolean = false,
    supportingText: String? = null,
    placeholderText: String = "Password",
    keyboardOptions: KeyboardOptions = KeyboardOptions(
        autoCorrect = false,
        keyboardType = KeyboardType.Password,
        imeAction = ImeAction.Done
    )
) {
    var passwordHidden by remember { mutableStateOf(true) }

    InputField(
        modifier = modifier,
        value = value,
        onValueChange = onValueChange,
        placeholderText = placeholderText,
        supportingText = supportingText,
        isError = isError,
        leadingIcon = {
            Icon(
                modifier = Modifier.size(InputFieldDefaults.iconSize),
                painter = painterResource(id = R.drawable.ic_lock),
                contentDescription = "Password Icon"
            )
        },
        trailingIcon = {
            Icon(
                modifier = Modifier
                    .size(InputFieldDefaults.iconSize)
                    .clickableWithoutIndication { passwordHidden = !passwordHidden },
                painter = painterResource(id = if (passwordHidden) R.drawable.ic_hide else R.drawable.ic_show),
                contentDescription = "Password Icon"
            )
        },
        visualTransformation = if (passwordHidden) PasswordVisualTransformation('º') else VisualTransformation.None,
        keyboardOptions = keyboardOptions
    )
}

@Composable
fun EmailInputField(
    modifier: Modifier = Modifier,
    value: String = "Email",
    onValueChange: (String) -> Unit = {},
    isError: Boolean = false,
    supportingText: String? = null,
    keyboardOptions: KeyboardOptions = KeyboardOptions.Default
) {
    InputField(
        modifier = modifier,
        value = value,
        onValueChange = onValueChange,
        placeholderText = "Email",
        supportingText = supportingText,
        isError = isError,
        leadingIcon = {
            Icon(
                modifier = Modifier.size(InputFieldDefaults.iconSize),
                painter = painterResource(id = R.drawable.ic_message),
                contentDescription = "Email Icon"
            )
        },
        keyboardOptions = keyboardOptions
    )
}

// --- PREVIEWS ---

@ThemePreviews
@Composable
private fun InputFieldPreviews() {
    TravelAppTheme {
        BackgroundSurface {
            Column(
                modifier = Modifier
                    .padding(16.dp)
                    .fillMaxWidth(),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                // 1. Empty / Default State
                UsernameInputField(
                    modifier = Modifier.fillMaxWidth(),
                    value = "",
                    onValueChange = {}
                )

                // 2. Filled State
                EmailInputField(
                    modifier = Modifier.fillMaxWidth(),
                    value = "user@example.com",
                    onValueChange = {}
                )

                // 3. Password Field (Hidden State)
                PasswordInputField(
                    modifier = Modifier.fillMaxWidth(),
                    value = "secretpassword",
                    onValueChange = {}
                )

                // 4. Error State with Supporting Text
                UsernameInputField(
                    modifier = Modifier.fillMaxWidth(),
                    value = "user123",
                    onValueChange = {},
                    isError = true,
                    supportingText = "Username is already taken"
                )

                // 5. Disabled State
                InputField(
                    modifier = Modifier.fillMaxWidth(),
                    value = "Disabled Input",
                    onValueChange = {},
                    enabled = false,
                    leadingIcon = {
                        Icon(
                            modifier = Modifier.size(InputFieldDefaults.iconSize),
                            painter = painterResource(id = R.drawable.ic_profile), // Fallback icon
                            contentDescription = null
                        )
                    }
                )
            }
        }
    }
}