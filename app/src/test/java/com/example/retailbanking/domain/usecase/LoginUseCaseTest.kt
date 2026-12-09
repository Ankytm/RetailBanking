package com.example.retailbanking.domain.usecase

import com.example.retailbanking.domain.model.LoginResult
import com.example.retailbanking.domain.repository.AuthRepository
import io.mockk.every
import io.mockk.mockk
import org.junit.Assert.assertEquals
import org.junit.Test

class LoginUseCaseTest {
    private val authRepository = mockk<AuthRepository>()
    private val useCase = LoginUseCase(authRepository)

    @Test fun `valid credentials succeed`() {
        every { authRepository.authenticate("testuser", "Password123") } returns true
        assertEquals(LoginResult.Success, useCase("testuser", "Password123"))
    }

    @Test fun `blank username returns validation error`() {
        assertEquals(
            LoginResult.ValidationError("Username is required"),
            useCase("", "Password123")
        )
    }

    @Test fun `invalid credentials return error`() {
        every { authRepository.authenticate("wrong", "bad") } returns false
        assertEquals(
            LoginResult.ValidationError("Invalid username or password"),
            useCase("wrong", "bad")
        )
    }
}
