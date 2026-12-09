package com.example.retailbanking.presentation.login

data class LoginUiState(
    val username: String = "",
    val password: String = "",
    val error: String? = null,
    val isLoggedIn: Boolean = false
)