package com.example.ui.modules

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ui.components.*
import com.example.ui.theme.*
import com.example.viewmodel.JarvisState
import com.example.viewmodel.SystemMetrics

@Composable
fun HomeModule(
    jarvisState: JarvisState,
    statusText: String,
    selectedLanguage: String,
    onLanguageChange: (String) -> Unit,
    onMicToggle: (Boolean) -> Unit,
    systemMetrics: SystemMetrics,
    onExecuteCommand: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        item {
            AiVisualizer(state = jarvisState, statusText = statusText)
        }

        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                QuickProtocolButton("DIAGNOSTICS", modifier = Modifier.weight(1f)) {
                    onExecuteCommand("Run full system diagnostics")
                }
                QuickProtocolButton("DEFENSE PROTOCOL", modifier = Modifier.weight(1f)) {
                    onExecuteCommand("Activate quantum perimeter defense")
                }
                QuickProtocolButton("MARK IV SCAN", modifier = Modifier.weight(1f)) {
                    onExecuteCommand("Initiate Mark IV biometric scan")
                }
            }
        }

        item {
            SystemMonitorPanel(metrics = systemMetrics)
        }

        item {
            VoicePanel(
                currentState = jarvisState,
                selectedLanguage = selectedLanguage,
                onLanguageChange = onLanguageChange,
                onMicToggle = onMicToggle
            )
        }
    }
}

@Composable
fun QuickProtocolButton(
    title: String,
    modifier: Modifier = Modifier,
    onClick: () -> Unit
) {
    Surface(
        modifier = modifier.height(44.dp),
        shape = RoundedCornerShape(10.dp),
        color = JarvisSurface,
        border = BorderStroke(1.dp, JarvisPrimary.copy(alpha = 0.5f)),
        onClick = onClick
    ) {
        Box(
            modifier = Modifier.fillMaxSize(),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = title,
                color = JarvisPrimary,
                fontSize = 10.sp,
                fontWeight = FontWeight.Bold,
                letterSpacing = 1.sp,
                maxLines = 1
            )
        }
    }
}
