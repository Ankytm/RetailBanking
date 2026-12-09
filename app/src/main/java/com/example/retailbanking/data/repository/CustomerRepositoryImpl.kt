package com.example.retailbanking.data.repository

import com.example.retailbanking.data.mapper.toDomain
import com.example.retailbanking.data.remote.UserApi
import com.example.retailbanking.domain.model.Customer
import com.example.retailbanking.domain.repository.CustomerRepository
import javax.inject.Inject

class CustomerRepositoryImpl @Inject constructor(
    private val api: UserApi
) : CustomerRepository {

    override suspend fun getCustomer(): Result<Customer> = runCatching {
        api.getUsers().firstOrNull()?.toDomain()
            ?: error("No customer information was returned by the server.")
    }

}