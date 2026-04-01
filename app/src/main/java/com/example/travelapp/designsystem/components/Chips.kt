package com.example.travelapp.designsystem.components

import androidx.annotation.DrawableRes
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.Immutable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.example.travelapp.R
import com.example.travelapp.designsystem.theme.TravelAppTheme

@Immutable
data class ChipValues(
    val horizontalPadding: Dp,
    val verticalPadding: Dp,
    val itemSpacer: Dp,
    val iconSize: Dp
)

private object ChipColorDefaults {
    @Composable
    fun containerColor(toggled: Boolean) =
        if (toggled) MaterialTheme.colorScheme.surfaceContainerHighest else MaterialTheme.colorScheme.surfaceDim

    @Composable
    fun contentColor(toggled: Boolean) =
        if (toggled) MaterialTheme.colorScheme.onSurface else MaterialTheme.colorScheme.onSurfaceVariant

    @Composable
    fun borderColor(toggled: Boolean) =
        if (toggled) MaterialTheme.colorScheme.outline else MaterialTheme.colorScheme.outlineVariant
}

sealed interface ChipSizeValues {
    val values: ChipValues

    @Composable
    fun textStyle(): TextStyle

    object Small : ChipSizeValues {
        override val values = ChipValues(16.dp, 6.dp, 8.dp, 12.dp)

        @Composable
        override fun textStyle() = MaterialTheme.typography.labelSmall
    }

    object Medium : ChipSizeValues {
        override val values = ChipValues(20.dp, 8.dp, 8.dp, 16.dp)

        @Composable
        override fun textStyle() = MaterialTheme.typography.labelMedium
    }

    object Large : ChipSizeValues {
        override val values = ChipValues(24.dp, 10.dp, 8.dp, 20.dp)

        @Composable
        override fun textStyle() = MaterialTheme.typography.labelLarge
    }
}

@Composable
fun Chip(
    toggled: Boolean,
    onClick: () -> Unit,
    text: String,
    modifier: Modifier = Modifier,
    chipSize: ChipSizeValues = ChipSizeValues.Medium,
    @DrawableRes leadingIconResId: Int? = null,
    @DrawableRes trailingIconResId: Int? = null,
) {
    Box(
        modifier = modifier
            .clip(CircleShape) // Placed clip before clickable to bound the ripple effect nicely
            .clickable(role = Role.Button, onClick = onClick)
            .background(ChipColorDefaults.containerColor(toggled))
            .border(1.dp, ChipColorDefaults.borderColor(toggled), CircleShape),
        contentAlignment = Alignment.Center
    ) {
        Row(
            modifier = Modifier.padding(
                horizontal = chipSize.values.horizontalPadding,
                vertical = chipSize.values.verticalPadding
            ),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.Center
        ) {
            leadingIconResId?.let { id ->
                Icon(
                    modifier = Modifier.size(chipSize.values.iconSize),
                    painter = painterResource(id),
                    contentDescription = null,
                    tint = ChipColorDefaults.contentColor(toggled = toggled)
                )
                Spacer(modifier = Modifier.width(chipSize.values.itemSpacer))
            }
            Text(
                text = text,
                style = chipSize.textStyle(),
                color = ChipColorDefaults.contentColor(toggled = toggled)
            )
            trailingIconResId?.let { id ->
                Spacer(modifier = Modifier.width(chipSize.values.itemSpacer))
                Icon(
                    modifier = Modifier.size(chipSize.values.iconSize),
                    painter = painterResource(id),
                    contentDescription = null,
                    tint = ChipColorDefaults.contentColor(toggled = toggled)
                )
            }
        }
    }
}

@ThemePreviews
@Composable
private fun ChipPreview() {
    TravelAppTheme {
        BackgroundSurface {
            Column(
                modifier = Modifier.padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    Chip(toggled = false, onClick = {}, text = "Untoggled")
                    Chip(toggled = true, onClick = {}, text = "Toggled")
                }

                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    Chip(
                        toggled = false,
                        onClick = {},
                        text = "Leading Icon",
                        leadingIconResId = R.drawable.ic_hotel // Ensure you have this drawable
                    )
                    Chip(
                        toggled = true,
                        onClick = {},
                        text = "Trailing Icon",
                        trailingIconResId = R.drawable.ic_star // Ensure you have this drawable
                    )
                }

                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Chip(
                        toggled = false,
                        onClick = {},
                        text = "Small",
                        chipSize = ChipSizeValues.Small
                    )
                    Chip(
                        toggled = false,
                        onClick = {},
                        text = "Medium",
                        chipSize = ChipSizeValues.Medium
                    )
                    Chip(
                        toggled = false,
                        onClick = {},
                        text = "Large",
                        chipSize = ChipSizeValues.Large
                    )
                }
            }
        }
    }
}