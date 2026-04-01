package com.example.travelapp.designsystem.components

import androidx.annotation.DrawableRes
import androidx.compose.animation.animateContentSize
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.spring
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsPressedAsState
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ElevatedButton
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Paint
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.graphics.drawscope.drawIntoCanvas
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.example.travelapp.R
import com.example.travelapp.designsystem.theme.TravelAppTheme
import com.example.travelapp.designsystem.theme.circular

private object PrimaryButtonDefaults {
    val MaxButtonWidth = 420.dp

    @Composable
    fun containerColor() = MaterialTheme.colorScheme.primary

    @Composable
    fun contentColor() = MaterialTheme.colorScheme.onPrimary

    @Composable
    fun disabledContainerColor() = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.12f)

    @Composable
    fun disabledContentColor() = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.38f)
}

private object SecondaryButtonDefaults {
    val MaxButtonWidth = 420.dp
    val IconSize = 20.dp

    @Composable
    fun containerColor() = MaterialTheme.colorScheme.secondaryContainer

    @Composable
    fun contentColor() = MaterialTheme.colorScheme.onSecondaryContainer
}

private fun Modifier.drawColoredShadow(
    color: Color = Color(0xFF1AB65C),
    alpha: Float = 0.25f,
    shadowRadius: Dp = 24.dp,
    offsetX: Dp = 4.dp,
    offsetY: Dp = 8.dp,
    borderRadius: Dp = 0.dp
) = this.drawBehind {
    val transparentColor = color.copy(alpha = 0.0f).toArgb()
    val shadowColor = color.copy(alpha = alpha).toArgb()
    this.drawIntoCanvas {
        val paint = Paint()
        val frameworkPaint = paint.asFrameworkPaint()
        frameworkPaint.color = transparentColor
        frameworkPaint.setShadowLayer(
            shadowRadius.toPx(),
            offsetX.toPx(),
            offsetY.toPx(),
            shadowColor
        )
        it.drawRoundRect(
            0f,
            0f,
            this.size.width,
            this.size.height,
            borderRadius.toPx(),
            borderRadius.toPx(),
            paint
        )
    }
}

@Composable
fun PrimaryButton(
    modifier: Modifier = Modifier,
    text: String = "Primary Button",
    onClick: () -> Unit = {},
    shape: Shape = MaterialTheme.shapes.circular,
    enabled: Boolean = true,
    contentPadding: PaddingValues = PaddingValues(horizontal = 16.dp, vertical = 18.dp)
) {
    val interactionSource = remember { MutableInteractionSource() }
    val isPressed by interactionSource.collectIsPressedAsState()

    // Smooth scale animation for press feedback
    val scale by animateFloatAsState(
        targetValue = if (isPressed) 0.95f else 1f,
        animationSpec = spring(dampingRatio = Spring.DampingRatioMediumBouncy),
        label = "Button Scale"
    )

    val colors = ButtonDefaults.elevatedButtonColors(
        containerColor = PrimaryButtonDefaults.containerColor(),
        contentColor = PrimaryButtonDefaults.contentColor(),
        disabledContainerColor = PrimaryButtonDefaults.disabledContainerColor(),
        disabledContentColor = PrimaryButtonDefaults.disabledContentColor(),
    )

    val elevation = ButtonDefaults.elevatedButtonElevation(
        defaultElevation = 4.dp,
        pressedElevation = 2.dp,
        disabledElevation = 0.dp
    )

    ElevatedButton(
        modifier = modifier
            .widthIn(max = PrimaryButtonDefaults.MaxButtonWidth)
            .graphicsLayer {
                scaleX = scale
                scaleY = scale
            }
            .then(if (enabled) Modifier.drawColoredShadow() else Modifier)
            .animateContentSize(), // Animates size changes if text changes dynamically
        shape = shape,
        colors = colors,
        enabled = enabled,
        onClick = onClick,
        elevation = elevation,
        contentPadding = contentPadding,
        interactionSource = interactionSource
    ) {
        Text(
            text = text,
            style = MaterialTheme.typography.bodyLarge,
            fontWeight = FontWeight.Bold,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis
        )
    }
}

@Composable
fun SecondaryButton(
    modifier: Modifier = Modifier,
    text: String = "Secondary Button",
    onClick: () -> Unit = {},
    @DrawableRes leadingIconResId: Int? = null,
    @DrawableRes trailingIconResId: Int? = null,
    shape: Shape = MaterialTheme.shapes.circular,
    enabled: Boolean = true,
    contentPadding: PaddingValues = PaddingValues(horizontal = 16.dp, vertical = 18.dp)
) {
    val interactionSource = remember { MutableInteractionSource() }
    val isPressed by interactionSource.collectIsPressedAsState()

    val scale by animateFloatAsState(
        targetValue = if (isPressed) 0.96f else 1f,
        animationSpec = spring(dampingRatio = Spring.DampingRatioNoBouncy),
        label = "Secondary Button Scale"
    )

    val colors = ButtonDefaults.filledTonalButtonColors(
        containerColor = SecondaryButtonDefaults.containerColor(),
        contentColor = SecondaryButtonDefaults.contentColor()
    )

    // Using FilledTonalButton as it's the M3 standard for secondary actions
    FilledTonalButton(
        modifier = modifier
            .widthIn(max = PrimaryButtonDefaults.MaxButtonWidth)
            .graphicsLayer {
                scaleX = scale
                scaleY = scale
            }
            .animateContentSize(), // Smoothly expands/collapses when icons are added/removed
        shape = shape,
        colors = colors,
        enabled = enabled,
        onClick = onClick,
        contentPadding = contentPadding,
        interactionSource = interactionSource
    ) {
        leadingIconResId?.let { id ->
            Icon(
                modifier = Modifier.size(SecondaryButtonDefaults.IconSize),
                painter = painterResource(id),
                contentDescription = null
            )
            Spacer(modifier = Modifier.width(ButtonDefaults.IconSpacing))
        }
        Text(
            text = text,
            style = MaterialTheme.typography.bodyLarge,
            fontWeight = FontWeight.Bold,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis
        )
        trailingIconResId?.let { id ->
            Spacer(modifier = Modifier.width(ButtonDefaults.IconSpacing))
            Icon(
                modifier = Modifier.size(SecondaryButtonDefaults.IconSize),
                painter = painterResource(id),
                contentDescription = null
            )
        }
    }
}

@Composable
fun TextButton(
    modifier: Modifier = Modifier,
    text: String = "Text Button",
    onClick: () -> Unit = {},
    enabled: Boolean = true,
    color: Color = MaterialTheme.colorScheme.onSurface
) {
    androidx.compose.material3.TextButton(
        onClick = onClick,
        modifier = modifier.animateContentSize(),
        enabled = enabled,
        colors = ButtonDefaults.textButtonColors(
            contentColor = color
        )
    ) {
        Text(
            text = text,
            style = MaterialTheme.typography.bodyMedium,
            fontWeight = FontWeight.SemiBold
        )
    }
}

@ThemePreviews
@Composable
private fun ButtonsPreview() {
    TravelAppTheme {
        BackgroundSurface {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(24.dp)
            ) {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text(text = "Primary Buttons", style = MaterialTheme.typography.titleMedium)
                    PrimaryButton(
                        modifier = Modifier.fillMaxWidth(),
                        text = "Primary Enabled"
                    )
                    PrimaryButton(
                        modifier = Modifier.fillMaxWidth(),
                        text = "Primary Disabled",
                        enabled = false
                    )
                }

                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text(text = "Secondary Buttons", style = MaterialTheme.typography.titleMedium)
                    SecondaryButton(
                        modifier = Modifier.fillMaxWidth(),
                        text = "Secondary Default"
                    )
                    SecondaryButton(
                        modifier = Modifier.fillMaxWidth(),
                        text = "With Leading Icon",
                        leadingIconResId = R.drawable.ic_hotel
                    )
                    SecondaryButton(
                        modifier = Modifier.fillMaxWidth(),
                        text = "With Trailing Icon",
                        trailingIconResId = R.drawable.ic_star
                    )
                    SecondaryButton(
                        modifier = Modifier.fillMaxWidth(),
                        text = "With Both Icons",
                        leadingIconResId = R.drawable.ic_hotel,
                        trailingIconResId = R.drawable.ic_star
                    )
                }

                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text(text = "Text Buttons", style = MaterialTheme.typography.titleMedium)
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(16.dp)
                    ) {
                        TextButton(text = "Default Text Button")
                        TextButton(
                            text = "Custom Color",
                            color = MaterialTheme.colorScheme.secondary
                        )
                    }
                }
            }
        }
    }
}