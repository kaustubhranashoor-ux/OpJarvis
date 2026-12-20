package com.example.viewmodel

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.JarvisRepository
import com.google.firebase.ai.type.content
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

enum class JarvisState {
    STANDBY,
    LISTENING,
    PROCESSING,
    SPEAKING,
    EXECUTING,
    COMPLETED,
    ERROR
}

enum class CommandModule {
    HOME,
    LEGAL,
    FILES,
    CONTROL,
    RESEARCH,
    MEMORY,
    SETTINGS
}

data class ChatMessage(
    val id: String,
    val sender: MessageSender,
    val text: String,
    val timestamp: Long = System.currentTimeMillis()
) {
    enum class MessageSender { USER, JARVIS }
}

data class SystemMetrics(
    val cpuUsage: Int = 18,
    val ramUsage: Int = 42,
    val gpuUsage: Int = 12,
    val internetStatus: String = "SECURE 5G / QUANTUM LINK",
    val micActive: Boolean = true,
    val speakerActive: Boolean = true,
    val activeModel: String = "GEMINI-4-HYDROGEN",
    val currentTask: String = "AWAITING COMMAND, SIR",
    val taskProgress: Float = 0f
)

class JarvisViewModel : ViewModel() {
    private val repository = JarvisRepository()

    private val _jarvisState = MutableStateFlow(JarvisState.STANDBY)
    val jarvisState: StateFlow<JarvisState> = _jarvisState.asStateFlow()

    private val _currentModule = MutableStateFlow(CommandModule.HOME)
    val currentModule: StateFlow<CommandModule> = _currentModule.asStateFlow()

    private val _statusText = MutableStateFlow("J.A.R.V.I.S. SYSTEMS ONLINE. HOW MAY I ASSIST YOU TODAY, SIR?")
    val statusText: StateFlow<String> = _statusText.asStateFlow()

    private val _chatMessages = MutableStateFlow<List<ChatMessage>>(
        listOf(
            ChatMessage(
                id = "1",
                sender = ChatMessage.MessageSender.JARVIS,
                text = "Good evening, Sir. All holographic subroutines and neural processors are fully operational. What are your orders?"
            )
        )
    )
    val chatMessages: StateFlow<List<ChatMessage>> = _chatMessages.asStateFlow()

    private val _systemMetrics = MutableStateFlow(SystemMetrics())
    val systemMetrics: StateFlow<SystemMetrics> = _systemMetrics.asStateFlow()

    private val _selectedLanguage = MutableStateFlow("English")
    val selectedLanguage: StateFlow<String> = _selectedLanguage.asStateFlow()

    private val history = mutableListOf(
        content("model") { text("Good evening, Sir. All holographic subroutines and neural processors are fully operational.") }
    )

    init {
        startSystemMonitorSimulation()
    }

    fun setModule(module: CommandModule) {
        _currentModule.value = module
        updateTask("Switched to ${module.name} module.")
    }

    fun setLanguage(lang: String) {
        _selectedLanguage.value = lang
        updateTask("Language set to $lang.")
    }

    private fun updateTask(task: String, progress: Float = 0f) {
        _systemMetrics.value = _systemMetrics.value.copy(
            currentTask = task,
            taskProgress = progress
        )
    }

    fun sendUserMessage(userInput: String) {
        if (userInput.isBlank()) return

        val userMsgId = System.currentTimeMillis().toString()
        val jarvisMsgId = (System.currentTimeMillis() + 1).toString()

        val updatedList = _chatMessages.value.toMutableList()
        updatedList.add(ChatMessage(userMsgId, ChatMessage.MessageSender.USER, userInput))
        updatedList.add(ChatMessage(jarvisMsgId, ChatMessage.MessageSender.JARVIS, ""))
        _chatMessages.value = updatedList

        viewModelScope.launch {
            _jarvisState.value = JarvisState.PROCESSING
            _statusText.value = "PROCESSING REQUEST, SIR..."
            updateTask("Analyzing conversational parameters...", 0.3f)

            try {
                var streamedResponse = ""
                history.add(content("user") { text(userInput) })

                repository.sendChatMessage(history.toList(), userInput) { delta ->
                    streamedResponse = delta
                    _jarvisState.value = JarvisState.SPEAKING
                    _statusText.value = "DELIVERING RESPONSE, SIR..."
                    updateTask("Synthesizing neural response...", 0.8f)

                    val list = _chatMessages.value.toMutableList()
                    val index = list.indexOfFirst { it.id == jarvisMsgId }
                    if (index != -1) {
                        list[index] = ChatMessage(jarvisMsgId, ChatMessage.MessageSender.JARVIS, streamedResponse)
                        _chatMessages.value = list
                    }
                }

                if (streamedResponse.isNotBlank()) {
                    history.add(content("model") { text(streamedResponse) })
                }

                _jarvisState.value = JarvisState.STANDBY
                _statusText.value = "TASK COMPLETED, SIR. AWAITING FURTHER INSTRUCTIONS."
                updateTask("Idle - Standing by", 1.0f)
            } catch (e: Exception) {
                Log.e("JarvisVM", "AI processing error", e)
                _jarvisState.value = JarvisState.ERROR
                _statusText.value = "SYSTEM ANOMALY DETECTED. PLEASE CHECK NETWORK."
                updateTask("Error encountered", 0f)

                val list = _chatMessages.value.toMutableList()
                val index = list.indexOfFirst { it.id == jarvisMsgId }
                if (index != -1) {
                    list[index] = ChatMessage(
                        jarvisMsgId,
                        ChatMessage.MessageSender.JARVIS,
                        "Apologies, Sir. A minor quantum fluctuation disrupted neural inference: ${e.localizedMessage ?: "Unknown error"}"
                    )
                    _chatMessages.value = list
                }
            }
        }
    }

    fun triggerListening() {
        _jarvisState.value = JarvisState.LISTENING
        _statusText.value = "LISTENING FOR WAKE WORD OR COMMAND, SIR..."
        updateTask("Active audio capture", 0.5f)
    }

    fun stopListening() {
        if (_jarvisState.value == JarvisState.LISTENING) {
            _jarvisState.value = JarvisState.STANDBY
            _statusText.value = "STANDBY MODE ACTIVE."
            updateTask("Standing by", 0f)
        }
    }

    fun executeQuickCommand(commandName: String) {
        sendUserMessage("Execute protocol: $commandName")
    }

    fun clearConversation() {
        _chatMessages.value = listOf(
            ChatMessage(
                id = System.currentTimeMillis().toString(),
                sender = ChatMessage.MessageSender.JARVIS,
                text = "Memory registers cleared, Sir. Fresh slate prepared."
            )
        )
        history.clear()
        history.add(content("model") { text("Memory registers cleared, Sir.") })
    }

    private fun startSystemMonitorSimulation() {
        viewModelScope.launch {
            while (true) {
                delay(3000L)
                val cpu = (15..35).random()
                val ram = (40..55).random()
                val gpu = (10..25).random()
                _systemMetrics.value = _systemMetrics.value.copy(
                    cpuUsage = cpu,
                    ramUsage = ram,
                    gpuUsage = gpu
                )
            }
        }
    }
}
