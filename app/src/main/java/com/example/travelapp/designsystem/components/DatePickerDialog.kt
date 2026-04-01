package com.example.travelapp.designsystem.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Button
import androidx.compose.material3.DatePicker
import androidx.compose.material3.DatePickerDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.LocalContentColor
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.rememberDatePickerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.DialogProperties
import com.example.travelapp.R
import com.example.travelapp.designsystem.theme.TravelAppTheme
import com.example.travelapp.utils.toLocalDate
import com.example.travelapp.utils.toMillis
import java.time.LocalDate

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DatePickerDialog(
    open: Boolean,
    onDismiss: () -> Unit,
    onSelect: (date: LocalDate) -> Unit,
    initialSelectedDate: LocalDate? = null
) {
    if (open) {
        val datePickerState = rememberDatePickerState(
            initialSelectedDateMillis = initialSelectedDate?.toMillis(),
        )
        MaterialTheme(
            colorScheme = MaterialTheme.colorScheme.copy(
                onSurfaceVariant = MyDatePickerDefaults.contentColor
            )
        ) {
            CompositionLocalProvider(LocalContentColor provides MyDatePickerDefaults.contentColor) {
                Dialog(
                    onDismissRequest = onDismiss,
                    properties = DialogProperties(usePlatformDefaultWidth = false)
                ) {
                    Column(modifier = Modifier) {
                        DatePicker(
                            modifier = Modifier,
                            state = datePickerState,
                            colors = MyDatePickerDefaults.colors(),
                            title = null,
                            headline = null,
                            showModeToggle = false
                        )
                        Row(
                            modifier = Modifier
                                .fillMaxWidth(),
                            horizontalArrangement = Arrangement.Center
                        ) {
                            CancelButton(onClick = { onDismiss() })
                            Spacer(modifier = Modifier.width(32.dp))
                            ConfirmButton(
                                enabled = datePickerState.selectedDateMillis != null,
                                onClick = {
                                    datePickerState.selectedDateMillis?.let { millis ->
                                        onSelect(millis.toLocalDate())
                                    }
                                }
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun CancelButton(
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    TextButton(
        modifier = modifier,
        onClick = onClick,
    ) {
        Text(text = stringResource(R.string.cancel))
    }
}

@Composable
private fun ConfirmButton(
    enabled: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    TextButton(
        modifier = modifier,
        onClick = onClick,
        enabled = enabled
    ) {
        Text(text = stringResource(R.string.continueString))
    }
}

object MyDatePickerDefaults {
    val contentColor
        @Composable
        get() = MaterialTheme.colorScheme.onSurface

    @OptIn(ExperimentalMaterial3Api::class)
    @Composable
    fun colors() = DatePickerDefaults.colors(
        containerColor = MaterialTheme.colorScheme.surface,
        weekdayContentColor = contentColor,
        yearContentColor = contentColor,
        currentYearContentColor = MaterialTheme.colorScheme.primary,
        selectedYearContentColor = MaterialTheme.colorScheme.onPrimary,
        selectedYearContainerColor = MaterialTheme.colorScheme.primary,
        dayContentColor = contentColor,
        selectedDayContainerColor = MaterialTheme.colorScheme.primary,
        selectedDayContentColor = MaterialTheme.colorScheme.onPrimary
    )
}

@ThemePreviews
@Composable
fun DatePickerDialogThemePreview() {
    var showDialog by remember { mutableStateOf(true) }

    TravelAppTheme {
            Box(modifier = Modifier.fillMaxSize()) {
                if (!showDialog) {
                    Button(
                        onClick = { showDialog = true },
                        modifier = Modifier.padding(16.dp)
                    ) {
                        Text("Show Date Picker")
                    }
                }

                DatePickerDialog(
                    open = showDialog,
                    onDismiss = { showDialog = false },
                    onSelect = { /* Preview: do nothing */ },
                    initialSelectedDate = LocalDate.now()
                )
            }
    }
}