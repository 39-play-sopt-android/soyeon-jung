package org.sopt.play.core.session

import android.content.Context
import android.content.SharedPreferences
import androidx.core.content.edit

// 로그인한 사용자 정보를 SharedPreferences에 저장해서
// 앱 프로세스가 종료됐다가 복원돼도 값이 남아 있음
object UserSession {
    private const val PREFS_NAME = "user_session"
    private const val KEY_NAME = "name"
    private const val KEY_AUTHORIZATION_CODE = "authorization_code"

    private lateinit var prefs: SharedPreferences

    // PlaySoptApplication.onCreate()에서 한 번 호출
    fun init(context: Context) {
        prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
    }

    // 회원가입 때 입력한 이름 → 게시글 author로 사용
    var name: String
        get() = prefs.getString(KEY_NAME, "").orEmpty()
        set(value) = prefs.edit { putString(KEY_NAME, value) }

    // 로그인 성공 시 발급받는 인증 코드 → Authorization 헤더로 사용
    var authorizationCode: String?
        get() = prefs.getString(KEY_AUTHORIZATION_CODE, null)
        set(value) = prefs.edit { putString(KEY_AUTHORIZATION_CODE, value) }
}
