package org.sopt.play.presentation.login

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.navigation.toRoute
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharedFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import org.sopt.play.core.session.UserSession
import org.sopt.play.data.remote.ServicePool
import org.sopt.play.data.remote.dto.AuthorizationCodeRequest
import org.sopt.play.navigation.Route

class LoginViewModel(
    savedStateHandle: SavedStateHandle,
) : ViewModel() {
    private val registered = savedStateHandle.toRoute<Route.Login>()
    private val memberService = ServicePool.memberService

    private val _uiState = MutableStateFlow(LoginUiState())
    val uiState: StateFlow<LoginUiState> = _uiState.asStateFlow()

    private val _sideEffect = MutableSharedFlow<LoginSideEffect>()
    val sideEffect: SharedFlow<LoginSideEffect> = _sideEffect.asSharedFlow()

    fun onEmailChange(email: String) {
        _uiState.update { it.copy(email = email) }
    }

    fun onPasswordChange(password: String) {
        _uiState.update { it.copy(password = password) }
    }

    fun onLoginClick() {
        val state = _uiState.value
        if (!state.isButtonEnabled) return
        val isSuccess = state.email == registered.email && state.password == registered.password

        viewModelScope.launch {
            if (!isSuccess) {
                _sideEffect.emit(LoginSideEffect.ShowLoginFailToast)
                return@launch
            }

            // 인증 코드 발급에 실패하면 홈으로 넘어가지 않고 로그인 화면에 머물러요
            val isIssued = issueAuthorizationCode()
            if (isIssued) {
                UserSession.name = registered.name
                _sideEffect.emit(LoginSideEffect.NavigateToHome)
            } else {
                _sideEffect.emit(LoginSideEffect.ShowAuthorizationFailToast)
            }
        }
    }

    // 발급에 성공하면 true, 실패하면 false
    private suspend fun issueAuthorizationCode(): Boolean {
        val authorizationCode = runCatching {
            memberService.issueAuthorizationCode(
                AuthorizationCodeRequest(part = ANDROID_PART),
            ).data?.authorizationCode
        }.getOrNull() ?: return false

        UserSession.authorizationCode = authorizationCode
        return true
    }

    companion object {
        private const val ANDROID_PART = "ANDROID"
    }
}
