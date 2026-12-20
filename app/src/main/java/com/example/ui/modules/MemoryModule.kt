package com.example.ui.modules

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ui.theme.*

@Composable
fun MemoryModule(
    onClearChat: () -> Unit,
    modifier: Modifier = Modifier
) {
    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        item {
            Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                Text(
                    text = "NEURAL MEMORY & CONTEXT",
                    color = JarvisPrimary,
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold,
                    letterSpacing = 1.5.sp
                )
                Text(
                    text = "Manage saved preferences, previous conversation logs, and persistent contextual memory.",
                    color = JarvisMuted,
                    fontSize = 12.sp
                )
            }
        }

        item {
            Surface(
                shape = RoundedCornerShape(12.dp),
                color = JarvisSurface,
                border = BorderStroke(1.dp, JarvisBorder)
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Text(text = "MEMORY STATUS", color = JarvisPrimary, fontSize = 11.sp, fontWeight = FontWeight.Bold)
                    Text(text = "Active Context Window: 1,048,576 Tokens", color = JarvisText, fontSize = 13.sp)
                    Text(text = "Saved Preferences: Sir prefers concise, highly technical responses with British cadence.", color = JarvisMuted, fontSize = 12.sp)

                    Spacer(modifier = Modifier.height(8.dp))

                    Button(
                        onClick = onClearChat,
                        colors = ButtonDefaults.buttonColors(containerColor = JarvisError),
                        shape = RoundedCornerShape(10.dp)
                    ) {
                        Text(text = "PURGE NEURAL MEMORY REGISTERS", color = JarvisBackground, fontWeight = FontWeight.Bold, fontSize = 11.sp)
                    }
                }
            }
        }
    }
}
