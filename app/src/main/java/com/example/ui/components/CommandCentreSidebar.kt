package com.example.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ui.theme.*
import com.example.viewmodel.CommandModule

data class ModuleItem(
    val module: CommandModule,
    val title: String,
    val icon: ImageVector
)

@Composable
fun CommandCentreSidebar(
    currentModule: CommandModule,
    onSelectModule: (CommandModule) -> Unit,
    onClose: () -> Unit
) {
    val modules = listOf(
        ModuleItem(CommandModule.HOME, "HOME DASHBOARD", Icons.Default.Dashboard),
        ModuleItem(CommandModule.LEGAL, "LEGAL ASSISTANT", Icons.Default.Gavel),
        ModuleItem(CommandModule.FILES, "FILE MANAGER", Icons.Default.Folder),
        ModuleItem(CommandModule.CONTROL, "COMPUTER CONTROL", Icons.Default.Computer),
        ModuleItem(CommandModule.RESEARCH, "RESEARCH INTEL", Icons.Default.Search),
        ModuleItem(CommandModule.MEMORY, "NEURAL MEMORY", Icons.Default.Memory),
        ModuleItem(CommandModule.SETTINGS, "SYSTEM SETTINGS", Icons.Default.Settings)
    )

    Surface(
        modifier = Modifier
            .fillMaxHeight()
            .width(280.dp),
        color = JarvisBackground,
        border = BorderStroke(1.dp, JarvisBorder)
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp)
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 24.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column {
                    Text(
                        text = "COMMAND CENTRE",
                        color = JarvisPrimary,
                        fontSize = 15.sp,
                        fontWeight = FontWeight.Bold,
                        letterSpacing = 2.sp
                    )
                    Text(
                        text = "J.A.R.V.I.S. MODULES",
                        color = JarvisMuted,
                        fontSize = 9.sp,
                        letterSpacing = 1.sp
                    )
                }
                IconButton(onClick = onClose, modifier = Modifier.size(48.dp)) {
                    Icon(imageVector = Icons.Default.Close, contentDescription = "Close Sidebar", tint = JarvisText)
                }
            }

            LazyColumn(
                verticalArrangement = Arrangement.spacedBy(8.dp),
                modifier = Modifier.weight(1f)
            ) {
                items(modules) { item ->
                    val isSelected = currentModule == item.module
                    val bg = if (isSelected) JarvisPrimary.copy(alpha = 0.15f) else JarvisSurface
                    val borderCol = if (isSelected) JarvisPrimary else JarvisBorder

                    Surface(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(48.dp)
                            .clickable {
                                onSelectModule(item.module)
                                onClose()
                            },
                        shape = RoundedCornerShape(10.dp),
                        color = bg,
                        border = BorderStroke(1.dp, borderCol)
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxSize()
                                .padding(horizontal = 12.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            Icon(
                                imageVector = item.icon,
                                contentDescription = item.title,
                                tint = if (isSelected) JarvisPrimary else JarvisMuted
                            )
                            Text(
                                text = item.title,
                                color = if (isSelected) JarvisPrimary else JarvisText,
                                fontSize = 12.sp,
                                fontWeight = FontWeight.Bold,
                                letterSpacing = 1.sp
                            )
                        }
                    }
                }
            }

            Text(
                text = "SECURE KERNEL v4.8.2",
                color = JarvisMuted,
                fontSize = 10.sp,
                modifier = Modifier.align(Alignment.CenterHorizontally).padding(top = 12.dp)
            )
        }
    }
}
