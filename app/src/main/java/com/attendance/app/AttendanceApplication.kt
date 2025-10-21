package com.attendance.app

import android.app.Application
import com.attendance.app.utils.AuthTokenManager

class AttendanceApplication : Application() {
    
    override fun onCreate() {
        super.onCreate()
        
        // Initialize AuthTokenManager
        AuthTokenManager.init(this)
    }
}