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
fun ResearchModule(
    onSendMessage: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    var researchQuery by remember { mutableStateOf("") }

    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        item {
            Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                Text(
                    text = "RESEARCH INTEL & ANALYSIS",
                    color = JarvisPrimary,
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold,
                    letterSpacing = 1.5.sp
                )
                Text(
                    text = "Perform advanced web research, case-law analysis, and comprehensive research summaries.",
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
                    Text(text = "RESEARCH TOPIC / QUESTION", color = JarvisPrimary, fontSize = 11.sp, fontWeight = FontWeight.Bold)

                    OutlinedTextField(
                        value = researchQuery,
                        onValueChange = { researchQuery = it },
                        placeholder = { Text("Enter topic for deep AI research...", color = JarvisMuted, fontSize = 12.sp) },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(100.dp),
                        shape = RoundedCornerShape(10.dp),
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedBorderColor = JarvisPrimary,
                            unfocusedBorderColor = JarvisBorder,
                            focusedTextColor = JarvisText,
                            unfocusedTextColor = JarvisText,
                            focusedContainerColor = JarvisBackground,
                            unfocusedContainerColor = JarvisBackground
                        )
                    )

                    Button(
                        onClick = {
                            if (researchQuery.isNotBlank()) {
                                onSendMessage("Perform comprehensive research on: $researchQuery")
                                researchQuery = ""
                            }
                        },
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(10.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = JarvisPrimary)
                    ) {
                        Text(text = "INITIATE DEEP RESEARCH", color = JarvisBackground, fontWeight = FontWeight.Bold)
                    }
                }
            }
        }
    }
}
