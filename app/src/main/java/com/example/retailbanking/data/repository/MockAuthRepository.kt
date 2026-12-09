package com.example.retailbanking.data.repository

import com.example.retailbanking.domain.repository.AuthRepository
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class MockAuthRepository @Inject constructor() : AuthRepository {

    private var loggedIn = false

    override fun authenticate(username: String, password: String): Boolean {
        val valid = username == "testuser" && password == "Password123"
        loggedIn = valid
        return valid
    }

    override fun hasSession(): Boolean = loggedIn

    override fun logout() { loggedIn = false }

}
