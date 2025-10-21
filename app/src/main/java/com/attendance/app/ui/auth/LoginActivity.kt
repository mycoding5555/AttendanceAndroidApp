package com.attendance.app.ui.auth

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.attendance.app.databinding.ActivityLoginBinding
import com.attendance.app.data.models.LoginRequest
import com.attendance.app.data.repository.AttendanceRepository
import com.attendance.app.ui.main.MainActivity
import com.attendance.app.utils.AuthTokenManager
import kotlinx.coroutines.launch

class LoginActivity : AppCompatActivity() {
    
    private lateinit var binding: ActivityLoginBinding
    private val repository = AttendanceRepository()
    
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityLoginBinding.inflate(layoutInflater)
        setContentView(binding.root)
        
        setupViews()
    }
    
    private fun setupViews() {
        binding.btnLogin.setOnClickListener {
            login()
        }
        
        binding.tvRegisterLink.setOnClickListener {
            startActivity(Intent(this, RegisterActivity::class.java))
        }
        
        binding.tvForgotPassword.setOnClickListener {
            // TODO: Implement forgot password
            Toast.makeText(this, "Forgot password feature coming soon", Toast.LENGTH_SHORT).show()
        }
    }
    
    private fun login() {
        val username = binding.etUsername.text.toString().trim()
        val password = binding.etPassword.text.toString().trim()
        
        // Validation
        if (username.isEmpty()) {
            binding.tilUsername.error = "Username or email is required"
            return
        }
        
        if (password.isEmpty()) {
            binding.tilPassword.error = "Password is required"
            return
        }
        
        // Clear errors
        binding.tilUsername.error = null
        binding.tilPassword.error = null
        
        // Show loading
        showLoading(true)
        
        val loginRequest = LoginRequest(username, password)
        
        lifecycleScope.launch {
            repository.login(loginRequest).fold(
                onSuccess = { authResponse ->
                    // Save auth data
                    AuthTokenManager.saveToken(authResponse.token)
                    AuthTokenManager.saveUserInfo(
                        authResponse.teacherId,
                        authResponse.username,
                        authResponse.email,
                        authResponse.fullName
                    )
                    
                    showLoading(false)
                    
                    // Navigate to main activity
                    val intent = Intent(this@LoginActivity, MainActivity::class.java)
                    intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
                    startActivity(intent)
                    finish()
                },
                onFailure = { exception ->
                    showLoading(false)
                    Toast.makeText(
                        this@LoginActivity,
                        exception.message ?: "Login failed",
                        Toast.LENGTH_LONG
                    ).show()
                }
            )
        }
    }
    
    private fun showLoading(show: Boolean) {
        binding.progressBar.visibility = if (show) View.VISIBLE else View.GONE
        binding.btnLogin.isEnabled = !show
        binding.etUsername.isEnabled = !show
        binding.etPassword.isEnabled = !show
    }
}