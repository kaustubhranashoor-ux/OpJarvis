package com.example.ui.modules

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ui.theme.*

@Composable
fun ComputerControlModule(
    onSendMessage: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    val operations = listOf(
        "Open Microsoft Word & Create Document",
        "Launch Holographic HUD Dashboard",
        "Optimize Quantum Memory Subroutines",
        "Execute Secure Perimeter Firewall Scan",
        "Export System Telemetry to Cloud"
    )

    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        item {
            Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                Text(
                    text = "COMPUTER CONTROL & AUTOMATION",
                    color = JarvisPrimary,
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold,
                    letterSpacing = 1.5.sp
                )
                Text(
                    text = "Execute approved desktop operations, automate Microsoft Word, and manage applications.",
                    color = JarvisMuted,
                    fontSize = 12.sp
                )
            }
        }

        items(operations) { op ->
            Surface(
                shape = RoundedCornerShape(12.dp),
                color = JarvisSurface,
                border = BorderStroke(1.dp, JarvisBorder)
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text(text = op, color = JarvisText, fontSize = 13.sp, fontWeight = FontWeight.Medium)

                    IconButton(
                        onClick = { onSendMessage("Execute computer operation: $op") },
                        modifier = Modifier.size(40.dp)
                    ) {
                        Icon(imageVector = Icons.Default.PlayArrow, contentDescription = "Run", tint = JarvisPrimary)
                    }
                }
            }
        }
    }
}
