package org.sopt.play

import android.app.Application
import org.sopt.play.core.session.UserSession

class PlaySoptApplication : Application() {
    override fun onCreate() {
        super.onCreate()
        UserSession.init(this)
    }
}
