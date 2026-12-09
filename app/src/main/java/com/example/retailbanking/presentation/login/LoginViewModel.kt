package com.example.retailbanking.presentation.login

import androidx.lifecycle.ViewModel
import com.example.retailbanking.domain.model.LoginResult
import com.example.retailbanking.domain.usecase.LoginUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import javax.inject.Inject

@HiltViewModel
class LoginViewModel @Inject constructor(
    private val loginUseCase: LoginUseCase
) : ViewModel() {

    private val _uiState = MutableStateFlow(LoginUiState())
    val uiState = _uiState.asStateFlow()

    fun onUsernameChange(value: String) {
        _uiState.value = _uiState.value.copy(username = value, error = null)
    }

    fun onPasswordChange(value: String) {
        _uiState.value = _uiState.value.copy(password = value, error = null)
    }

    fun login() {
        when (val result = loginUseCase(_uiState.value.username, _uiState.value.password)) {
            LoginResult.Success -> _uiState.value = _uiState.value.copy(error = null, isLoggedIn = true)
            is LoginResult.ValidationError -> _uiState.value = _uiState.value.copy(error = result.message)
        }
    }
}
