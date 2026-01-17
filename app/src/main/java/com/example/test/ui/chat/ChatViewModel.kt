package com.example.test.ui.chat

import androidx.compose.runtime.mutableStateListOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.test.data.model.Message
import com.example.test.data.repository.ChatRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

data class ChatState(
    val userName: String = "",
    val messages: List<Message> = emptyList()
)

class ChatViewModel(
    private val chatId: String,
    private val repository: ChatRepository
): ViewModel() {
    private val _state = MutableStateFlow( // <------
        ChatState(userName = "Oleg")
    )
    val state: StateFlow<ChatState> = _state.asStateFlow() // <------

    init {
        viewModelScope.launch {
            repository.seedIfEmpty(chatId)

            repository.observeMessages(chatId)
                .collectLatest { msgs ->
                    _state.value = _state.value.copy(messages = msgs)
                }
        }
    }

    fun sendMessage(text: String) {
        viewModelScope.launch {
            repository.sendMessage(chatId, text)
        }
    }
}