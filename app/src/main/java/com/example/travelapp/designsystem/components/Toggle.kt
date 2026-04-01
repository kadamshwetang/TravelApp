package com.example.travelapp.designsystem.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Switch
import androidx.compose.material3.SwitchDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.travelapp.designsystem.theme.TravelAppTheme

private object ToggleDefaults {
    @Composable
    fun checkedThumbColor() = MaterialTheme.colorScheme.surface

    @Composable
    fun checkedTrackColor() = MaterialTheme.colorScheme.primary
    @Composable
    fun uncheckedThumbColor() = MaterialTheme.colorScheme.outline
    @Composable
    fun uncheckedTrackColor() =
        MaterialTheme.colorScheme.surfaceContainerHighest
}

@Composable
fun Toggle(
    checked: Boolean,
    onCheckedChange: (Boolean) -> Unit,
    modifier: Modifier = Modifier
) {
    val colors = SwitchDefaults.colors(
        checkedIconColor = Color.Transparent,
        checkedThumbColor = ToggleDefaults.checkedThumbColor(),
        uncheckedThumbColor = ToggleDefaults.uncheckedThumbColor(),
        checkedTrackColor = ToggleDefaults.checkedTrackColor(),
        uncheckedTrackColor = ToggleDefaults.uncheckedTrackColor(),
        uncheckedBorderColor = ToggleDefaults.uncheckedTrackColor()
    )
    Switch(
        modifier = modifier,
        checked = checked,
        onCheckedChange = onCheckedChange,
        colors = colors,
        thumbContent = { Box(modifier = Modifier) }
    )
}

@ThemePreviews
@Composable
private fun TogglePreview() {
    TravelAppTheme {
        BackgroundSurface {
            Column(
                modifier = Modifier.padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                Toggle(checked = true, onCheckedChange = {})
                Toggle(checked = false, onCheckedChange = {})
            }
        }
    }
}
