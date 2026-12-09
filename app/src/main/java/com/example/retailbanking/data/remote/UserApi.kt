package com.example.retailbanking.data.remote

import com.example.retailbanking.data.dto.UserDto
import retrofit2.http.GET

interface UserApi {
    @GET("users")
    suspend fun getUsers(): List<UserDto>
}
