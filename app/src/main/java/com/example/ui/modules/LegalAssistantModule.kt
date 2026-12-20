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
fun LegalAssistantModule(
    onSendMessage: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    var documentTopic by remember { mutableStateOf("") }
    var selectedTemplate by remember { mutableStateOf("Contract Agreement") }

    val templates = listOf("Contract Agreement", "Legal Petition", "Case Brief Analysis", "NDA Agreement", "Court Motion")

    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        item {
            Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                Text(
                    text = "LEGAL ASSISTANT MODULE",
                    color = JarvisPrimary,
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold,
                    letterSpacing = 1.5.sp
                )
                Text(
                    text = "Draft case documents, analyze petitions, and perform legal research in English, Hindi, and Marathi.",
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
                    Text(text = "SELECT LEGAL TEMPLATE", color = JarvisPrimary, fontSize = 11.sp, fontWeight = FontWeight.Bold)

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        templates.take(3).forEach { template ->
                            FilterChip(
                                selected = selectedTemplate == template,
                                onClick = { selectedTemplate = template },
                                label = { Text(template, fontSize = 10.sp) },
                                colors = FilterChipDefaults.filterChipColors(
                                    selectedContainerColor = JarvisPrimary.copy(alpha = 0.2f),
                                    selectedLabelColor = JarvisPrimary
                                )
                            )
                        }
                    }

                    OutlinedTextField(
                        value = documentTopic,
                        onValueChange = { documentTopic = it },
                        placeholder = { Text("Enter case details, parties, or jurisdiction...", color = JarvisMuted, fontSize = 12.sp) },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(120.dp),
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
                            if (documentTopic.isNotBlank()) {
                                onSendMessage("Draft legal document of type '$selectedTemplate' for: $documentTopic")
                                documentTopic = ""
                            }
                        },
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(10.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = JarvisPrimary)
                    ) {
                        Text(text = "GENERATE LEGAL DRAFT VIA J.A.R.V.I.S.", color = JarvisBackground, fontWeight = FontWeight.Bold)
                    }
                }
            }
        }
    }
}
