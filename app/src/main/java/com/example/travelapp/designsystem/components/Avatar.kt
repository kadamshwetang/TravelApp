package com.example.travelapp.designsystem.components

import android.net.Uri
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.unit.dp
import coil.compose.SubcomposeAsyncImage
import com.example.travelapp.R
import com.example.travelapp.designsystem.theme.TravelAppTheme

enum class AvatarType {
    EDIT
}

@Composable
fun Avatar(
    uri: Uri?,
    onEditClick: () -> Unit,
    onDeletePhoto: () -> Unit,
    modifier: Modifier = Modifier,
    type: AvatarType = AvatarType.EDIT,
    previewShowMenu: Boolean = false
) {
    Box(modifier = modifier) {
        SubcomposeAsyncImage(
            modifier = Modifier
                .fillMaxSize()
                .clip(CircleShape),
            model = uri,
            contentDescription = null,
            contentScale = ContentScale.Crop,
            loading = { AvatarPlaceholder() },
            error = { AvatarPlaceholder() }
        )

        when (type) {
            AvatarType.EDIT -> EditButton(
                modifier = Modifier.align(Alignment.BottomEnd),
                onChangeClick = onEditClick,
                onDeleteClick = onDeletePhoto,
                photoNotNull = uri != null,
                previewShowMenu = previewShowMenu
            )
        }
    }
}

@Composable
private fun AvatarPlaceholder() {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.surfaceVariant),
        contentAlignment = Alignment.Center
    ) {
        Icon(
            modifier = Modifier.fillMaxSize().padding(12.dp),
            painter = painterResource(R.drawable.ic_avatar),
            contentDescription = null,
            tint = MaterialTheme.colorScheme.onSurfaceVariant
        )
    }
}

@Composable
private fun EditButton(
    photoNotNull: Boolean,
    onChangeClick: () -> Unit,
    onDeleteClick: () -> Unit,
    modifier: Modifier = Modifier,
    previewShowMenu: Boolean = false
) {
    // Initializes with the preview flag so we can force it open in Android Studio
    var isContextMenuVisible by rememberSaveable { mutableStateOf(previewShowMenu) }

    Box(
        modifier = modifier // Applied modifier here to align the entire background container
            .background(MaterialTheme.colorScheme.secondaryContainer, shape = RoundedCornerShape(6.dp))
    ) {
        Icon(
            modifier = Modifier
                .size(25.dp)
                .clip(RoundedCornerShape(6.dp))
                .clickable(role = Role.Button) {
                    if (photoNotNull) {
                        isContextMenuVisible = true
                    } else {
                        onChangeClick()
                    }
                },
            painter = painterResource(R.drawable.ic_edit),
            contentDescription = "Change photo",
            tint = MaterialTheme.colorScheme.onSecondaryContainer
        )
    }

    DropdownMenu(
        expanded = isContextMenuVisible,
        onDismissRequest = { isContextMenuVisible = false },
        shape = MaterialTheme.shapes.extraSmall
    ) {
        DropdownMenuItem(
            text = {
                Text(
                    text = "Change photo",
                    color = MaterialTheme.colorScheme.onSurface
                )
            },
            onClick = {
                onChangeClick()
                isContextMenuVisible = false
            }
        )
        HorizontalDivider(
            Modifier
                .fillMaxWidth()
                .padding(horizontal = 8.dp)
        )
        DropdownMenuItem(
            text = {
                Text(
                    text = "Delete Photo",
                    color = MaterialTheme.colorScheme.error
                )
            },
            onClick = {
                onDeleteClick()
                isContextMenuVisible = false
            }
        )
    }
}

@ThemePreviews
@Composable
private fun AvatarPreview() {
    TravelAppTheme {
        BackgroundSurface {
            Column(modifier = Modifier.padding(16.dp)) {
                Avatar(
                    uri = null,
                    onEditClick = {},
                    onDeletePhoto = {},
                    modifier = Modifier.size(100.dp)
                )
            }
        }
    }
}

@ThemePreviews
@Composable
private fun AvatarPreview_DropdownExpanded() {
    TravelAppTheme {
        BackgroundSurface {
            Column(modifier = Modifier.padding(16.dp)) {
                Avatar(
                    uri = Uri.parse("content://fake/path"),
                    onEditClick = {},
                    onDeletePhoto = {},
                    modifier = Modifier.size(100.dp),
                    previewShowMenu = true
                )
            }
        }
    }
}