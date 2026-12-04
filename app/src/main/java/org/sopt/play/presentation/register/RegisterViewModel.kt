package org.sopt.play.presentation.register

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharedFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class RegisterViewModel : ViewModel() {
    private val _uiState = MutableStateFlow(RegisterUiState())
    val uiState: StateFlow<RegisterUiState> = _uiState.asStateFlow()

    private val _sideEffect = MutableSharedFlow<RegisterSideEffect>()
    val sideEffect: SharedFlow<RegisterSideEffect> = _sideEffect.asSharedFlow()

    fun onNameChange(name: String) {
        // 게시글 author가 1~20자라서 이름도 20자까지만 입력돼요
        if (name.length > MAX_NAME_LENGTH) return
        _uiState.update { it.copy(name = name) }
    }

    fun onEmailChange(email: String) {
        _uiState.update { it.copy(email = email) }
    }

    fun onPasswordChange(password: String) {
        _uiState.update { it.copy(password = password) }
    }

    fun onPasswordCheckChange(passwordCheck: String) {
        _uiState.update { it.copy(passwordCheck = passwordCheck) }
    }

    fun onRegisterClick() {
        val state = _uiState.value
        if (!state.isButtonEnabled) return
        viewModelScope.launch {
            _sideEffect.emit(
                RegisterSideEffect.NavigateToLogin(
                    name = state.name,
                    email = state.email,
                    password = state.password,
                ),
            )
        }
    }

    companion object {
        private const val MAX_NAME_LENGTH = 20
    }
}
