package org.cat.eye.adroid.myapp

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.painter.ColorPainter
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import coil3.compose.AsyncImage

@Composable
fun WelcomeScreen(
    onNavigateToSecond: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        AsyncImage(
            model = "https://i.pinimg.com/736x/5e/11/5e/5e115ed0dd799a2f44f735af96ec225a.jpg",
            contentDescription = "Welcome Image",
            modifier = Modifier
                .size(200.dp)
                .padding(bottom = 24.dp),
            contentScale = ContentScale.Crop,

            placeholder = ColorPainter(Color.LightGray),
            error = ColorPainter(Color.Red)
        )

        Text(
            text = "Hello World",
            style = MaterialTheme.typography.headlineMedium,
            textAlign = TextAlign.Center,
            modifier = Modifier.padding(bottom = 32.dp)
        )

        Button(
            onClick = onNavigateToSecond,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Перейти дальше")
        }
    }
}