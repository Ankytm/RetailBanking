package com.example.retailbanking.data.repository

import com.example.retailbanking.data.remote.UserApi
import com.example.retailbanking.data.dto.UserDto
import io.mockk.coEvery
import io.mockk.mockk
import kotlinx.coroutines.runBlocking
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class CustomerRepositoryImplTest {
    private val api = mockk<UserApi>()
    private val repository = CustomerRepositoryImpl(api)

    @Test fun `maps first api user to customer`() = runBlocking {
        coEvery { api.getUsers() } returns listOf(
            UserDto(1, "Leanne Graham", "Bret", "Sincere@april.biz"),
            UserDto(2, "Ervin Howell", "Antonette", "Shanna@melissa.tv")
        )
        val result = repository.getCustomer()
        assertTrue(result.isSuccess)
        assertEquals("Leanne Graham", result.getOrNull()?.name)
        assertEquals("Bret", result.getOrNull()?.username)
    }

    @Test fun `api failure is returned as failure`() = runBlocking {
        coEvery { api.getUsers() } throws java.io.IOException("Network unavailable")
        val result = repository.getCustomer()
        assertTrue(result.isFailure)
    }
}
