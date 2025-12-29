package com.example.test

import android.annotation.SuppressLint
import android.os.Bundle
import android.util.Log
import android.webkit.ServiceWorkerClient
import android.widget.Switch
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.test.ui.chat.ChatScreen
import com.example.test.ui.chatlist.ChatListScreen
import com.example.test.ui.login.LoginScreen
import com.example.test.ui.theme.TestTheme

class MainActivity : ComponentActivity() {
    @SuppressLint("UnusedMaterial3ScaffoldPaddingParameter")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            TestTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) {
                    ChatScreen()
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun SwitchPreview() {
    TestTheme {
        ChatScreen()
    }
}