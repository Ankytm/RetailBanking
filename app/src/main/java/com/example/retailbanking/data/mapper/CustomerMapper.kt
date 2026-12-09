package com.example.retailbanking.data.mapper

import com.example.retailbanking.data.dto.UserDto
import com.example.retailbanking.domain.model.Customer

fun UserDto.toDomain() = Customer(
    id = id,
    name = name,
    username = username,
    email = email
)