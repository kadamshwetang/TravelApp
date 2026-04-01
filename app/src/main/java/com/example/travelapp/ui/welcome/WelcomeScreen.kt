package com.example.travelapp.ui.welcome

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowRight
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonColors
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.example.travelapp.R
import com.example.travelapp.designsystem.components.BackgroundSurface
import com.example.travelapp.designsystem.components.ThemePreviews
import com.example.travelapp.designsystem.theme.TravelAppTheme
import com.example.travelapp.designsystem.theme.circular

@Composable
fun WelcomeScreen(
    onNavigateFurther: () -> Unit
){
    Box(modifier = Modifier.fillMaxSize()){
        Image(
            modifier = Modifier.fillMaxSize(),
            painter = painterResource(R.drawable.img_welcome),
            contentDescription = stringResource(R.string.welcome_image),
            contentScale = ContentScale.Crop
        )

        Box(
            modifier = Modifier
                .fillMaxHeight(0.5f)
                .fillMaxWidth()
                .align(Alignment.BottomStart)
                .background(
                    Brush.verticalGradient(
                        colors = listOf(
                            MaterialTheme.colorScheme.inversePrimary,
                            MaterialTheme.colorScheme.primary
                        )
                    )
                )
        ){
            Column(
                modifier = Modifier
                    .align(Alignment.BottomStart)
                    .padding(horizontal = 12.dp, vertical = 48.dp)
            ) {
                Text(
                    text = "Welcome to",
                    style = MaterialTheme.typography.displaySmall,
                    color = MaterialTheme.colorScheme.onPrimary
                )

                Spacer(modifier = Modifier.height(12.dp))

                Text(
                    text = "Travel App",
                    style = MaterialTheme.typography.displayLarge,
                    color = MaterialTheme.colorScheme.surface
                )

                Spacer(modifier = Modifier.height(48.dp))

                Row {
                    Spacer(modifier = Modifier.weight(1F))

                    Button(
                        onClick = { onNavigateFurther() },
                        shape = MaterialTheme.shapes.circular,
                        colors = ButtonColors(
                            MaterialTheme.colorScheme.primaryContainer,
                            MaterialTheme.colorScheme.onPrimaryContainer,
                            MaterialTheme.colorScheme.primaryContainer,
                            MaterialTheme.colorScheme.onPrimaryContainer,
                        ),
                        modifier = Modifier
                            .padding(horizontal = 40.dp),
                        elevation = ButtonDefaults.buttonElevation(
                            8.dp,
                            -1.dp,
                            2.dp,
                            2.dp,
                            0.dp
                        ),
                        contentPadding = PaddingValues(8.dp),
                        content = {
                            Icon(
                                imageVector = Icons.AutoMirrored.Filled.KeyboardArrowRight,
                                contentDescription = "Continue"
                            )
                        }
                    )
                }
            }
        }
    }
}

@ThemePreviews
@Composable
fun WelcomeScreenPreview(){
    TravelAppTheme() {
        BackgroundSurface(){
            WelcomeScreen {}
        }
    }
}