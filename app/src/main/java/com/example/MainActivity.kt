package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Chat
import androidx.compose.material.icons.filled.Dashboard
import androidx.compose.material.icons.filled.Folder
import androidx.compose.material.icons.filled.Gavel
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.ui.components.*
import com.example.ui.modules.*
import com.example.ui.theme.*
import com.example.viewmodel.CommandModule
import com.example.viewmodel.JarvisViewModel
import kotlinx.coroutines.launch

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        // CRITICAL: Configure App Check before any UI or Firebase operations
        configureAppCheck(this, intent)

        enableEdgeToEdge()
        setContent {
            MyApplicationTheme {
                val jarvisViewModel: JarvisViewModel = viewModel()
                val jarvisState by jarvisViewModel.jarvisState.collectAsState()
                val currentModule by jarvisViewModel.currentModule.collectAsState()
                val statusText by jarvisViewModel.statusText.collectAsState()
                val chatMessages by jarvisViewModel.chatMessages.collectAsState()
                val systemMetrics by jarvisViewModel.systemMetrics.collectAsState()
                val selectedLanguage by jarvisViewModel.selectedLanguage.collectAsState()

                val drawerState = rememberDrawerState(initialValue = DrawerValue.Closed)
                val scope = rememberCoroutineScope()
                var showChatPanel by remember { mutableStateOf(false) }

                ModalNavigationDrawer(
                    drawerState = drawerState,
                    drawerContent = {
                        CommandCentreSidebar(
                            currentModule = currentModule,
                            onSelectModule = { module ->
                                jarvisViewModel.setModule(module)
                            },
                            onClose = {
                                scope.launch { drawerState.close() }
                            }
                        )
                    }
                ) {
                    Scaffold(
                        modifier = Modifier.fillMaxSize(),
                        containerColor = JarvisBackground,
                        topBar = {
                            TopNavBar(
                                onMenuClick = {
                                    scope.launch { drawerState.open() }
                                },
                                onSettingsClick = {
                                    jarvisViewModel.setModule(CommandModule.SETTINGS)
                                }
                            )
                        },
                        bottomBar = {
                            NavigationBar(
                                containerColor = JarvisSurface,
                                tonalElevation = 8.dp
                            ) {
                                NavigationBarItem(
                                    selected = currentModule == CommandModule.HOME,
                                    onClick = { jarvisViewModel.setModule(CommandModule.HOME) },
                                    icon = { Icon(Icons.Default.Dashboard, contentDescription = "Home") },
                                    label = { Text("Command") },
                                    colors = NavigationBarItemDefaults.colors(
                                        selectedIconColor = JarvisPrimary,
                                        selectedTextColor = JarvisPrimary,
                                        unselectedIconColor = JarvisMuted,
                                        unselectedTextColor = JarvisMuted,
                                        indicatorColor = JarvisPrimary.copy(alpha = 0.2f)
                                    )
                                )
                                NavigationBarItem(
                                    selected = showChatPanel,
                                    onClick = { showChatPanel = !showChatPanel },
                                    icon = { Icon(Icons.Default.Chat, contentDescription = "Neural Chat") },
                                    label = { Text("Neural Chat") },
                                    colors = NavigationBarItemDefaults.colors(
                                        selectedIconColor = JarvisPrimary,
                                        selectedTextColor = JarvisPrimary,
                                        unselectedIconColor = JarvisMuted,
                                        unselectedTextColor = JarvisMuted,
                                        indicatorColor = JarvisPrimary.copy(alpha = 0.2f)
                                    )
                                )
                                NavigationBarItem(
                                    selected = currentModule == CommandModule.LEGAL,
                                    onClick = { jarvisViewModel.setModule(CommandModule.LEGAL) },
                                    icon = { Icon(Icons.Default.Gavel, contentDescription = "Legal") },
                                    label = { Text("Legal") },
                                    colors = NavigationBarItemDefaults.colors(
                                        selectedIconColor = JarvisPrimary,
                                        selectedTextColor = JarvisPrimary,
                                        unselectedIconColor = JarvisMuted,
                                        unselectedTextColor = JarvisMuted,
                                        indicatorColor = JarvisPrimary.copy(alpha = 0.2f)
                                    )
                                )
                                NavigationBarItem(
                                    selected = currentModule == CommandModule.FILES,
                                    onClick = { jarvisViewModel.setModule(CommandModule.FILES) },
                                    icon = { Icon(Icons.Default.Folder, contentDescription = "Files") },
                                    label = { Text("Files") },
                                    colors = NavigationBarItemDefaults.colors(
                                        selectedIconColor = JarvisPrimary,
                                        selectedTextColor = JarvisPrimary,
                                        unselectedIconColor = JarvisMuted,
                                        unselectedTextColor = JarvisMuted,
                                        indicatorColor = JarvisPrimary.copy(alpha = 0.2f)
                                    )
                                )
                            }
                        }
                    ) { innerPadding ->
                        Box(
                            modifier = Modifier
                                .fillMaxSize()
                                .padding(innerPadding)
                        ) {
                            // Active Module Display
                            when (currentModule) {
                                CommandModule.HOME -> HomeModule(
                                    jarvisState = jarvisState,
                                    statusText = statusText,
                                    selectedLanguage = selectedLanguage,
                                    onLanguageChange = { jarvisViewModel.setLanguage(it) },
                                    onMicToggle = { listening ->
                                        if (listening) jarvisViewModel.triggerListening()
                                        else jarvisViewModel.stopListening()
                                    },
                                    systemMetrics = systemMetrics,
                                    onExecuteCommand = { jarvisViewModel.executeQuickCommand(it) }
                                )
                                CommandModule.LEGAL -> LegalAssistantModule(
                                    onSendMessage = { jarvisViewModel.sendUserMessage(it) }
                                )
                                CommandModule.FILES -> FileManagerModule(
                                    onSendMessage = { jarvisViewModel.sendUserMessage(it) }
                                )
                                CommandModule.CONTROL -> ComputerControlModule(
                                    onSendMessage = { jarvisViewModel.sendUserMessage(it) }
                                )
                                CommandModule.RESEARCH -> ResearchModule(
                                    onSendMessage = { jarvisViewModel.sendUserMessage(it) }
                                )
                                CommandModule.MEMORY -> MemoryModule(
                                    onClearChat = { jarvisViewModel.clearConversation() }
                                )
                                CommandModule.SETTINGS -> SettingsModule(
                                    selectedLanguage = selectedLanguage,
                                    onLanguageChange = { jarvisViewModel.setLanguage(it) }
                                )
                            }

                            // Sliding Neural Chat Panel Overlay
                            AnimatedVisibility(
                                visible = showChatPanel,
                                enter = slideInHorizontally(initialOffsetX = { it }),
                                exit = slideOutHorizontally(targetOffsetX = { it }),
                                modifier = Modifier
                                    .align(Alignment.CenterEnd)
                                    .fillMaxHeight()
                                    .width(360.dp)
                            ) {
                                Surface(
                                    modifier = Modifier.fillMaxSize(),
                                    color = JarvisBackground,
                                    tonalElevation = 16.dp
                                ) {
                                    Column(
                                        modifier = Modifier
                                            .fillMaxSize()
                                            .padding(8.dp)
                                    ) {
                                        Row(
                                            modifier = Modifier.fillMaxWidth(),
                                            horizontalArrangement = Arrangement.End
                                        ) {
                                            TextButton(onClick = { showChatPanel = false }) {
                                                Text("CLOSE CHAT", color = JarvisPrimary, fontWeight = FontWeight.Bold)
                                            }
                                        }
                                        ChatPanel(
                                            messages = chatMessages,
                                            onSendMessage = { jarvisViewModel.sendUserMessage(it) },
                                            onClearChat = { jarvisViewModel.clearConversation() },
                                            modifier = Modifier.weight(1f)
                                        )
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}
