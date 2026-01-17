package com.example.test.data.repository

import com.example.test.data.local.dao.MessageDao
import com.example.test.data.mapper.toEntity
import com.example.test.data.mapper.toModel
import com.example.test.data.model.Message
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class ChatRepository(
    private val messageDao: MessageDao
) {
    fun observeMessages(chatId: String): Flow<List<Message>> =
        messageDao.observeMessages(chatId).map { list -> list.map { it.toModel() } }

    suspend fun sendMessage(chatId: String, text: String) {
        val msg = Message(
            id = System.currentTimeMillis().toString(),
            text = text,
            isMine = true
        )
        messageDao.insertMessage(msg.toEntity(chatId))
    }

    suspend fun seedIfEmpty(chatId: String) {
        if (messageDao.countMessages(chatId) == 0) {
            messageDao.insertMessages(
                listOf(
                    Message(
                        id = "1", text = "Hello!", isMine = false
                    ).toEntity(
                        chatId,
                        timestamp = 1
                    ),
                    Message(
                        id = "1", text = "Hi!", isMine = true
                    ).toEntity(
                        chatId,
                        timestamp = 2
                    )
                )
            )
        }
    }
}