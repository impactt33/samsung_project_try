package com.example.test.ui.chatlist

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.Divider
import androidx.compose.material3.DividerDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.ListItem
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import com.example.test.data.model.Chat

@Composable
fun ChatListScreen(
    onChatClick: (String) -> Unit
) {
    val chats = remember {
        listOf(
            Chat("1", "Oleg", "Hi!", "10:45"),
            Chat("2", "Andrey", "Hi!", "12:34"),
            Chat("3", "Kamilla", "Hi!", "11:23")
        )
    }

    LazyColumn {
        items(chats) { chat ->
            ListItem(
                headlineContent = { Text(chat.title) },
                supportingContent = { Text(chat.lastMessage) },
                leadingContent = {
                    Icon(
                       imageVector = Icons.Default.Person,
                        contentDescription = "Person Icon"
                    )
                },
                trailingContent = { Text(chat.lastMessageTime) },
                modifier = Modifier.clickable{ onChatClick(chat.id) }
                    .fillMaxSize()
            )
            HorizontalDivider(
                Modifier,
                DividerDefaults.Thickness,
                DividerDefaults.color
            )
        }
    }
}