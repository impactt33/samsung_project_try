package com.example.test.ui.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.BlendMode.Companion.Screen
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.rememberNavController
import com.example.test.ui.login.LoginScreen

sealed class Screen(val route: String) {
    object Login: Screen("login")
    object ChatList: Screen("chat_list")
    object Chat: Screen("chat/{chatId}") {
        fun createRoute(chatId: String) = "chat/$chatId"
    }
}