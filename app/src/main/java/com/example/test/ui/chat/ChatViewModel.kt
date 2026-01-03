package com.example.test.ui.chat

import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import com.example.test.data.model.Message

class ChatViewModel: ViewModel() {
    private val _messages = mutableListOf(
        Message("1", "Hello!", false),
        Message("2", "Hi!", true),
        Message("3", "Go s`ebemysa?", false)
    )

    val messages: List<Message> = _messages

    fun sendMessage(text: String) {
        _messages.add(
            Message(
                id = System.currentTimeMillis().toString(),
                text = text,
                isMine = true
            )
        )
    }
}