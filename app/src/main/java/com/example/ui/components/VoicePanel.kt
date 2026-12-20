package com.example.ui.components

import androidx.compose.animation.core.*
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Mic
import androidx.compose.material.icons.filled.MicOff
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ui.theme.*
import com.example.viewmodel.JarvisState

@Composable
fun VoicePanel(
    currentState: JarvisState,
    selectedLanguage: String,
    onLanguageChange: (String) -> Unit,
    onMicToggle: (Boolean) -> Unit,
    modifier: Modifier = Modifier
) {
    var isListening by remember { mutableStateOf(false) }
    var expandedLangMenu by remember { mutableStateOf(false) }

    val languages = listOf("English", "Hindi", "Marathi")

    val infiniteTransition = rememberInfiniteTransition(label = "micPulse")
    val scaleAnim by infiniteTransition.animateFloat(
        initialValue = 1f,
        targetValue = 1.15f,
        animationSpec = infiniteRepeatable(
            animation = tween(600, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "micScale"
    )

    Surface(
        modifier = modifier
            .fillMaxWidth()
            .border(width = 1.dp, color = JarvisBorder, shape = RoundedCornerShape(topStart = 20.dp, topEnd = 20.dp)),
        color = JarvisSurface.copy(alpha = 0.95f),
        tonalElevation = 8.dp
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                // Wake-word Badge
                Surface(
                    shape = RoundedCornerShape(8.dp),
                    color = JarvisSurfaceVariant,
                    border = BorderStroke(1.dp, JarvisPrimary.copy(alpha = 0.4f))
                ) {
                    Text(
                        text = "WAKE WORD: \"HEY JARVIS\"",
                        color = JarvisPrimary,
                        fontSize = 10.sp,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
                        letterSpacing = 1.sp
                    )
                }

                // Language Selector Dropdown
                Box {
                    OutlinedButton(
                        onClick = { expandedLangMenu = true },
                        colors = ButtonDefaults.outlinedButtonColors(contentColor = JarvisText),
                        border = BorderStroke(1.dp, JarvisBorder),
                        modifier = Modifier.height(36.dp)
                    ) {
                        Text(text = "LANG: $selectedLanguage", fontSize = 11.sp, fontWeight = FontWeight.Bold)
                    }

                    DropdownMenu(
                        expanded = expandedLangMenu,
                        onDismissRequest = { expandedLangMenu = false },
                        modifier = Modifier.background(JarvisSurface)
                    ) {
                        languages.forEach { lang ->
                            DropdownMenuItem(
                                text = { Text(lang, color = JarvisText) },
                                onClick = {
                                    onLanguageChange(lang)
                                    expandedLangMenu = false
                                }
                            )
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            // Large Push-to-Talk Microphone Button
            val micButtonColor = if (isListening) JarvisSuccess else JarvisPrimary
            val micContainerColor = if (isListening) JarvisSuccess.copy(alpha = 0.2f) else JarvisPrimary.copy(alpha = 0.15f)

            Box(
                modifier = Modifier
                    .size(72.dp)
                    .clip(CircleShape)
                    .background(micContainerColor)
                    .border(2.dp, micButtonColor, CircleShape),
                contentAlignment = Alignment.Center
            ) {
                IconButton(
                    onClick = {
                        isListening = !isListening
                        onMicToggle(isListening)
                    },
                    modifier = Modifier.fillMaxSize()
                ) {
                    Icon(
                        imageVector = if (isListening) Icons.Default.Mic else Icons.Default.MicOff,
                        contentDescription = "Microphone Push-to-Talk",
                        tint = micButtonColor,
                        modifier = Modifier.size(32.dp)
                    )
                }
            }

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = if (isListening) "LISTENING TO SIR..." else "TAP TO SPEAK COMMAND",
                color = if (isListening) JarvisSuccess else JarvisMuted,
                fontSize = 11.sp,
                fontWeight = FontWeight.Bold,
                letterSpacing = 1.sp
            )
        }
    }
}
