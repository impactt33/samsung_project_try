package com.example.test.data.local.dao

import androidx.room.Dao
import androidx.room.Query
import com.example.test.data.local.entity.MessageEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface MessageDao {
    @Query("SELECT * FROM messages WHERE chatId = :chatId ORDER BY timestamp")
    fun observeMessages(chatId: String): Flow<List<MessageEntity>>

    
}