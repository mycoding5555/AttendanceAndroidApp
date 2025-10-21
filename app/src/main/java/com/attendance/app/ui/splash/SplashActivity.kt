package com.attendance.app.ui.splash

import android.content.Intent
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import androidx.appcompat.app.AppCompatActivity
import com.attendance.app.ui.auth.LoginActivity
import com.attendance.app.ui.main.MainActivity
import com.attendance.app.utils.AuthTokenManager

class SplashActivity : AppCompatActivity() {
    
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        
        // Delay for splash screen
        Handler(Looper.getMainLooper()).postDelayed({
            if (AuthTokenManager.isLoggedIn()) {
                startActivity(Intent(this, MainActivity::class.java))
            } else {
                startActivity(Intent(this, LoginActivity::class.java))
            }
            finish()
        }, 2000) // 2 second delay
    }
}