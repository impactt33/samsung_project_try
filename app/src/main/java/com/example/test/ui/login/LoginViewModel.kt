package com.example.test.ui.login

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel

class LoginViewModel: ViewModel() {

    var uiState by mutableStateOf(LoginUIState())
        private set

    fun onUsernameChange(text: String) {
        uiState = uiState.copy(
            username = text,
            isLoginEnabled = text.isNotBlank()
        )
    }
}