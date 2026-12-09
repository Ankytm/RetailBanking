package com.example.retailbanking.domain.model

sealed interface LoginResult {
    data object Success : LoginResult
    data class ValidationError(val message: String) : LoginResult
}