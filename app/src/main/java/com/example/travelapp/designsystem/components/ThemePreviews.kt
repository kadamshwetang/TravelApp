package com.example.travelapp.designsystem.components

import android.content.res.Configuration
import androidx.compose.ui.tooling.preview.Devices
import androidx.compose.ui.tooling.preview.Preview

@Preview(name = "Light Mode", showBackground = true)
@Preview(name = "Dark Mode", uiMode = Configuration.UI_MODE_NIGHT_YES, showBackground = true)
annotation class ThemePreviews

@Preview(name = "Phone", device = Devices.PIXEL_9, showSystemUi = true)
@Preview(name = "Phone Dark", device = Devices.PIXEL_9, showSystemUi = true, uiMode = Configuration.UI_MODE_NIGHT_YES)
@Preview(name = "Foldable", device = Devices.FOLDABLE, showSystemUi = true)
@Preview(name = "Foldable", device = Devices.FOLDABLE, showSystemUi = true, uiMode = Configuration.UI_MODE_NIGHT_YES)
@Preview(name = "Tablet", device = Devices.TABLET, showSystemUi = true)
@Preview(name = "Tablet", device = Devices.TABLET, showSystemUi = true, uiMode = Configuration.UI_MODE_NIGHT_YES)
annotation class DevicePreviews
