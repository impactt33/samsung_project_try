package com.example.test.ui.chat

import androidx.compose.runtime.mutableStateListOf
import androidx.lifecycle.ViewModel
import com.example.test.data.model.Message
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

data class ChatState(
    val userName: String = "",
    val messages: List<Message> = emptyList()
)

class ChatViewModel(
    private val chatId: String
): ViewModel() {
    private val _state = MutableStateFlow( // <------
        ChatState(userName = "Oleg")
    )
    val state = _state.asStateFlow() // <------

    init {
        loadChat()
    }
    private fun loadChat() {
        _state.value = ChatState(
            userName = "Kamilla",
            messages = listOf(
                Message("1", "Hello!", false),
                Message("2", "Hi!", true)
            )
        )
    }

    fun sendMessage(text: String) {
        val newMessage = Message(
            id = System.currentTimeMillis().toString(),
            text = text,
            isMine = true
        )

        _state.update {
            it.copy(
                messages = it.messages + newMessage
            )
        }
    }
}