package com.example.test.ui.chatlist

import androidx.compose.runtime.remember
import androidx.lifecycle.ViewModel
import com.example.test.data.model.Chat

class ChatListViewModel: ViewModel() {
    val chats =  listOf(
        Chat("1", "Oleg", "Hi!", "10:45"),
        Chat("2", "Andrey", "Hi!", "12:34"),
        Chat("3", "Kamilla", "Hi!", "11:23")
    )
}