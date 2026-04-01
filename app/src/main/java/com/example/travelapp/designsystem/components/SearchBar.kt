package com.example.travelapp.designsystem.components

import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.unit.dp
import com.example.travelapp.R
import com.example.travelapp.designsystem.theme.TravelAppTheme

@Composable
fun SearchBar(
    value: String,
    onValueChanged: (String) -> Unit,
    onSearchKeyboardAction: () -> Unit,
    modifier: Modifier = Modifier,
    onClick: (() -> Unit)? = null,
    onFilterClick: (() -> Unit)? = null,
    interactionSource: MutableInteractionSource = remember { MutableInteractionSource() }
) {
    val unfocusedLeadingIconColor = MaterialTheme.colorScheme.onSurface
    val unfocusedTrailingIconColor = MaterialTheme.colorScheme.onSurface

    InputField(
        modifier = modifier.then(
            if (onClick != null)
                Modifier
                    .clip(InputFieldDefaults.shape)
                    .clickable(onClick = onClick)
                    .border(
                        color = MaterialTheme.colorScheme.onSurface,
                        width = 2.dp,
                        shape = RoundedCornerShape(10.dp)
                    )
            else Modifier
                .border(
                    color = MaterialTheme.colorScheme.onSurface,
                    width = 2.dp,
                    shape = RoundedCornerShape(10.dp)
                )
        ),
        enabled = onClick == null,
        value = value,
        onValueChange = onValueChanged,
        placeholderText = "Search",
        textStyle = TextStyle(color = MaterialTheme.colorScheme.onSurface),
        unfocusedLeadingIconColor = unfocusedLeadingIconColor,
        unfocusedTrailingIconColor = unfocusedTrailingIconColor,
        leadingIcon = {
            Icon(
                modifier = Modifier.size(InputFieldDefaults.iconSize),
                painter = painterResource(id = R.drawable.ic_search_border),
                contentDescription = null,
                tint = MaterialTheme.colorScheme.onSurface
            )
        },
        trailingIcon = {
            Icon(
                modifier = Modifier
                    .size(InputFieldDefaults.iconSize)
                    .then(
                        if (onFilterClick != null)
                            Modifier
                                .clip(MaterialTheme.shapes.small)
                                .clickable(onClick = onFilterClick)
                        else
                            Modifier
                    ),
                painter = painterResource(id = R.drawable.ic_filter_border),
                contentDescription = "filters",
                tint = MaterialTheme.colorScheme.onSurface
            )
        },
        keyboardOptions = KeyboardOptions(imeAction = ImeAction.Search),
        keyboardActions = KeyboardActions(onSearch = { onSearchKeyboardAction() }),
        interactionSource = interactionSource
    )
}

@ThemePreviews
@Composable
fun SearchBarPreview() {
    TravelAppTheme {
        BackgroundSurface() {
            SearchBar(
                value = "",
                onValueChanged = {},
                onSearchKeyboardAction = {},
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp)
            )
        }
    }
}

@ThemePreviews
@Composable
fun SearchBarWithValuePreview() {
    TravelAppTheme {
        BackgroundSurface {
            SearchBar(
                value = "Hotel in Paris",
                onValueChanged = {},
                onSearchKeyboardAction = {},
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp)
            )
        }
    }
}
