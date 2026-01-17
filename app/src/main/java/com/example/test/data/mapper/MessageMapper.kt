package com.example.test.data.mapper

import com.example.test.data.local.entity.MessageEntity
import com.example.test.data.model.Message

fun MessageEntity.toModel(): Message =
    Message(id = id, text = text, isMine = isMine)

fun Message.toEntity(chatId: String, timestamp: Long = System.currentTimeMillis()): MessageEntity =
    MessageEntity(
        id = id,
        chatId = chatId,
        text = text,
        isMine = isMine,
        timestamp = timestamp
    )