package com.example.test.ui.chat

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.test.data.model.Message
import com.example.test.ui.chat.components.MessageItem

@Composable
fun ChatScreen() {
    var message by rememberSaveable { mutableStateOf("") }

    val messages = remember {
        mutableListOf(
            Message("1", "Hello!", false),
            Message("2", "Hi!", true),
            Message("3", "Go s`ebemysa?", false)
        )
    }

    Column(
        modifier = Modifier.fillMaxSize()
    ) {
        LazyColumn(
            modifier = Modifier
                .weight(1f)
                .padding(8.dp)
        ) {
            items(messages) { msg ->
                MessageItem(msg)
            }
        }

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(8.dp)
        ) {
            OutlinedTextField(
                value = message,
                onValueChange = { message = it },
                modifier = Modifier.weight(1f),
                placeholder = { Text("Messages") }
            )

            Spacer(modifier = Modifier.width(8.dp))

            Button(
                onClick = {
                    messages.add(
                        Message(
                            id = System.currentTimeMillis().toString(),
                            text = message,
                            isMine = true
                        )
                    )
                },
                enabled = message.isNotBlank()
            ) {
                Text("Sent")
            }
        }
    }
}