package com.example.test.ui.chat

import android.content.Context
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.test.data.local.AppDatabase
import com.example.test.data.repository.ChatRepository

class ChatViewModelFactory(
    private val context: Context,
    private val chatId: String
): ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(ChatViewModel::class.java)) {
            val db = AppDatabase.getInstance(context)
            val repo = ChatRepository(db.messagesDao())
            @Suppress("UNCHECKED_CAST")
            return ChatViewModel(chatId, repo) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}