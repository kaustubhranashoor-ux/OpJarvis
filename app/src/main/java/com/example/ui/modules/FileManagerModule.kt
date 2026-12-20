package com.example.ui.modules

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Description
import androidx.compose.material.icons.filled.FileUpload
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ui.theme.*

data class JarvisFile(val name: String, val size: String, val type: String)

@Composable
fun FileManagerModule(
    onSendMessage: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    val sampleFiles = listOf(
        JarvisFile("Quantum_Architecture_v4.pdf", "4.2 MB", "PDF"),
        JarvisFile("Neural_Interface_Specs.docx", "1.8 MB", "DOCX"),
        JarvisFile("Defense_Protocol_Alpha.txt", "45 KB", "TXT"),
        JarvisFile("Case_Brief_Supreme_Court.pdf", "3.1 MB", "PDF")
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
                    text = "QUANTUM FILE MANAGER",
                    color = JarvisPrimary,
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold,
                    letterSpacing = 1.5.sp
                )
                Text(
                    text = "Browse, organize, and analyze PDF, DOCX, and TXT documents securely.",
                    color = JarvisMuted,
                    fontSize = 12.sp
                )
            }
        }

        item {
            Button(
                onClick = { onSendMessage("Analyze all uploaded files in secure workspace storage.") },
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(10.dp),
                colors = ButtonDefaults.buttonColors(containerColor = JarvisSecondary)
            ) {
                Icon(imageVector = Icons.Default.FileUpload, contentDescription = "Upload", tint = JarvisText)
                Spacer(modifier = Modifier.width(8.dp))
                Text(text = "UPLOAD / INDEX NEW DOCUMENT (PDF, DOCX, TXT)", color = JarvisText, fontWeight = FontWeight.Bold, fontSize = 11.sp)
            }
        }

        items(sampleFiles) { file ->
            Surface(
                shape = RoundedCornerShape(12.dp),
                color = JarvisSurface,
                border = BorderStroke(1.dp, JarvisBorder)
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(14.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        Icon(imageVector = Icons.Default.Description, contentDescription = file.type, tint = JarvisPrimary)
                        Column {
                            Text(text = file.name, color = JarvisText, fontSize = 13.sp, fontWeight = FontWeight.Bold)
                            Text(text = "${file.type} • ${file.size}", color = JarvisMuted, fontSize = 10.sp)
                        }
                    }

                    TextButton(onClick = { onSendMessage("Summarize file: ${file.name}") }) {
                        Text(text = "ANALYZE", color = JarvisPrimary, fontSize = 11.sp, fontWeight = FontWeight.Bold)
                    }
                }
            }
        }
    }
}
