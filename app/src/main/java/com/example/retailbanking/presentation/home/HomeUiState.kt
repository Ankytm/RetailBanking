package com.example.retailbanking.presentation.home

import com.example.retailbanking.domain.model.Customer

data class HomeUiState(
    val isLoading: Boolean = true,
    val customer: Customer? = null,
    val error: String? = null
)