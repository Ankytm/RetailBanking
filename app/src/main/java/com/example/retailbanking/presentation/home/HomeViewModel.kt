package com.example.retailbanking.presentation.home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.retailbanking.domain.usecase.GetCustomerUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

@HiltViewModel
class HomeViewModel @Inject constructor(
    private val getCustomer: GetCustomerUseCase
) : ViewModel() {
    private val _uiState = MutableStateFlow(HomeUiState())
    val uiState = _uiState.asStateFlow()

    init {
        loadCustomer()
    }

    fun loadCustomer() {
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(isLoading = true, error = null)
            getCustomer().fold(
                onSuccess = { _uiState.value = HomeUiState(isLoading = false, customer = it) },
                onFailure = {
                    _uiState.value = HomeUiState(
                        isLoading = false,
                        error = it.localizedMessage ?: "Unable to load customer information."
                    )
                }
            )
        }
    }
}
