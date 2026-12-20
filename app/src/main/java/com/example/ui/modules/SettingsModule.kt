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
fun SettingsModule(
    selectedLanguage: String,
    onLanguageChange: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    var voiceSpeed by remember { mutableStateOf(1.0f) }

    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        item {
            Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                Text(
                    text = "SYSTEM SETTINGS",
                    color = JarvisPrimary,
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold,
                    letterSpacing = 1.5.sp
                )
                Text(
                    text = "Configure AI model parameters, ElevenLabs voice cadence, and system permissions.",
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
                    verticalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    Text(text = "AI MODEL CONFIGURATION", color = JarvisPrimary, fontSize = 11.sp, fontWeight = FontWeight.Bold)
                    Text(text = "Primary Model: gemini-4-hydrogen (Thinking: LOW)", color = JarvisText, fontSize = 12.sp)
                    Text(text = "Fallback Model: gemini-3.5-flash-lite", color = JarvisMuted, fontSize = 12.sp)

                    HorizontalDivider(color = JarvisBorder)

                    Text(text = "VOICE CADENCE SPEED: ${String.format("%.1fx", voiceSpeed)}", color = JarvisPrimary, fontSize = 11.sp, fontWeight = FontWeight.Bold)
                    Slider(
                        value = voiceSpeed,
                        onValueChange = { voiceSpeed = it },
                        valueRange = 0.5f..2.0f,
                        colors = SliderDefaults.colors(
                            thumbColor = JarvisPrimary,
                            activeTrackColor = JarvisPrimary,
                            inactiveTrackColor = JarvisSurfaceVariant
                        )
                    )

                    HorizontalDivider(color = JarvisBorder)

                    Text(text = "PRIMARY LANGUAGE", color = JarvisPrimary, fontSize = 11.sp, fontWeight = FontWeight.Bold)
                    Row(
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        listOf("English", "Hindi", "Marathi").forEach { lang ->
                            FilterChip(
                                selected = selectedLanguage == lang,
                                onClick = { onLanguageChange(lang) },
                                label = { Text(lang, fontSize = 11.sp) },
                                colors = FilterChipDefaults.filterChipColors(
                                    selectedContainerColor = JarvisPrimary.copy(alpha = 0.2f),
                                    selectedLabelColor = JarvisPrimary
                                )
                            )
                        }
                    }
                }
            }
        }
    }
}
