package com.example.retailbanking.domain.repository

interface AuthRepository {

    fun authenticate(username: String, password: String): Boolean

    fun hasSession(): Boolean

    fun logout()

}