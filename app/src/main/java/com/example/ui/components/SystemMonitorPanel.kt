package com.example.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ui.theme.*
import com.example.viewmodel.SystemMetrics

@Composable
fun SystemMonitorPanel(
    metrics: SystemMetrics,
    modifier: Modifier = Modifier
) {
    Surface(
        modifier = modifier
            .fillMaxWidth()
            .border(1.dp, JarvisBorder, RoundedCornerShape(16.dp)),
        color = JarvisSurface.copy(alpha = 0.9f),
        shape = RoundedCornerShape(16.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(14.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Text(
                text = "SYSTEM TELEMETRY",
                color = JarvisPrimary,
                fontSize = 12.sp,
                fontWeight = FontWeight.Bold,
                letterSpacing = 1.5.sp
            )

            // CPU Gauge
            MetricBar(label = "CPU LOAD", value = metrics.cpuUsage, color = JarvisPrimary)
            // RAM Gauge
            MetricBar(label = "QUANTUM RAM", value = metrics.ramUsage, color = JarvisSecondary)
            // GPU Gauge
            MetricBar(label = "NEURAL GPU", value = metrics.gpuUsage, color = JarvisSuccess)

            HorizontalDivider(color = JarvisBorder)

            Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                Text(text = "NETWORK: ${metrics.internetStatus}", color = JarvisText, fontSize = 10.sp)
                Text(text = "ACTIVE MODEL: ${metrics.activeModel}", color = JarvisPrimary, fontSize = 10.sp)
                Text(text = "CURRENT TASK: ${metrics.currentTask}", color = JarvisMuted, fontSize = 10.sp)
            }
        }
    }
}

@Composable
fun MetricBar(label: String, value: Int, color: androidx.compose.ui.graphics.Color) {
    Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text(text = label, color = JarvisMuted, fontSize = 10.sp, fontWeight = FontWeight.Bold)
            Text(text = "$value%", color = color, fontSize = 10.sp, fontWeight = FontWeight.Bold)
        }
        LinearProgressIndicator(
            progress = { value / 100f },
            modifier = Modifier
                .fillMaxWidth()
                .height(6.dp),
            color = color,
            trackColor = JarvisSurfaceVariant
        )
    }
}
