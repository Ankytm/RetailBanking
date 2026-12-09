package com.example.retailbanking.domain.usecase

import com.example.retailbanking.domain.model.LoginResult
import com.example.retailbanking.domain.repository.AuthRepository
import javax.inject.Inject



class LoginUseCase @Inject constructor(
    private val repository: AuthRepository
) {

    operator fun invoke(username: String, password: String): LoginResult {
        if (username.isBlank()) return LoginResult.ValidationError("Username is required")
        if (password.isBlank()) return LoginResult.ValidationError("Password is required")
        return if (repository.authenticate(username.trim(), password)) LoginResult.Success
        else LoginResult.ValidationError("Invalid username or password")
    }

}