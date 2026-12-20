package com.example.ui.components

import androidx.compose.animation.core.*
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ui.theme.*
import com.example.viewmodel.JarvisState

@Composable
fun AiVisualizer(
    state: JarvisState,
    statusText: String,
    modifier: Modifier = Modifier
) {
    val infiniteTransition = rememberInfiniteTransition(label = "hologram")

    val rotationAngle by infiniteTransition.animateFloat(
        initialValue = 0f,
        targetValue = 360f,
        animationSpec = infiniteRepeatable(
            animation = tween(
                durationMillis = when (state) {
                    JarvisState.PROCESSING -> 1500
                    JarvisState.LISTENING -> 3000
                    JarvisState.SPEAKING -> 2000
                    else -> 6000
                },
                easing = LinearEasing
            )
        ),
        label = "rotation"
    )

    val pulseScale by infiniteTransition.animateFloat(
        initialValue = 0.9f,
        targetValue = 1.15f,
        animationSpec = infiniteRepeatable(
            animation = tween(800, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "pulse"
    )

    val primaryColor = when (state) {
        JarvisState.ERROR -> JarvisError
        JarvisState.LISTENING -> JarvisSuccess
        JarvisState.SPEAKING -> JarvisSecondary
        JarvisState.PROCESSING -> JarvisWarning
        else -> JarvisPrimary
    }

    Box(
        modifier = modifier
            .fillMaxWidth()
            .height(280.dp),
        contentAlignment = Alignment.Center
    ) {
        // Holographic Canvas Visualizer
        Canvas(
            modifier = Modifier
                .size(220.dp)
        ) {
            val center = Offset(size.width / 2f, size.height / 2f)
            val radius = size.minDimension / 2f * 0.85f

            // Outer ring
            drawCircle(
                color = primaryColor.copy(alpha = 0.2f),
                radius = radius * pulseScale,
                center = center,
                style = Stroke(width = 2.dp.toPx())
            )

            // Rotating segmented ring
            drawArc(
                color = primaryColor,
                startAngle = rotationAngle,
                sweepAngle = 220f,
                useCenter = false,
                topLeft = Offset(center.x - radius * 0.75f, center.y - radius * 0.75f),
                size = androidx.compose.ui.geometry.Size(radius * 1.5f, radius * 1.5f),
                style = Stroke(width = 4.dp.toPx())
            )

            // Inner counter-rotating ring
            drawArc(
                color = primaryColor.copy(alpha = 0.7f),
                startAngle = -rotationAngle * 1.5f,
                sweepAngle = 140f,
                useCenter = false,
                topLeft = Offset(center.x - radius * 0.5f, center.y - radius * 0.5f),
                size = androidx.compose.ui.geometry.Size(radius * 1.0f, radius * 1.0f),
                style = Stroke(width = 3.dp.toPx(), pathEffect = androidx.compose.ui.graphics.PathEffect.dashPathEffect(floatArrayOf(15f, 15f)))
            )

            // Core nucleus circle
            drawCircle(
                color = primaryColor.copy(alpha = 0.3f),
                radius = radius * 0.3f,
                center = center
            )
        }

        // Status Text beneath visualizer
        Column(
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .padding(bottom = 8.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = state.name,
                color = primaryColor,
                fontSize = 11.sp,
                fontWeight = FontWeight.Bold,
                letterSpacing = 2.sp
            )
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = statusText,
                color = JarvisText,
                fontSize = 12.sp,
                fontWeight = FontWeight.Medium,
                letterSpacing = 1.sp,
                maxLines = 1
            )
        }
    }
}
