package com.attendance.app.ui.auth

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.attendance.app.databinding.ActivityRegisterBinding
import com.attendance.app.data.models.RegisterRequest
import com.attendance.app.data.repository.AttendanceRepository
import com.attendance.app.ui.main.MainActivity
import com.attendance.app.utils.AuthTokenManager
import kotlinx.coroutines.launch

class RegisterActivity : AppCompatActivity() {
    
    private lateinit var binding: ActivityRegisterBinding
    private val repository = AttendanceRepository()
    
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityRegisterBinding.inflate(layoutInflater)
        setContentView(binding.root)
        
        setupViews()
    }
    
    private fun setupViews() {
        binding.btnBack.setOnClickListener {
            finish()
        }
        
        binding.btnRegister.setOnClickListener {
            register()
        }
        
        binding.tvLoginLink.setOnClickListener {
            finish()
        }
    }
    
    private fun register() {
        val fullName = binding.etFullName.text.toString().trim()
        val username = binding.etUsername.text.toString().trim()
        val email = binding.etEmail.text.toString().trim()
        val phoneNumber = binding.etPhoneNumber.text.toString().trim()
        val password = binding.etPassword.text.toString().trim()
        val confirmPassword = binding.etConfirmPassword.text.toString().trim()
        
        // Validation
        if (fullName.isEmpty()) {
            binding.tilFullName.error = "Full name is required"
            return
        }
        
        if (username.isEmpty()) {
            binding.tilUsername.error = "Username is required"
            return
        }
        
        if (email.isEmpty()) {
            binding.tilEmail.error = "Email is required"
            return
        }
        
        if (!android.util.Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
            binding.tilEmail.error = "Invalid email format"
            return
        }
        
        if (password.isEmpty()) {
            binding.tilPassword.error = "Password is required"
            return
        }
        
        if (password.length < 3) {
            binding.tilPassword.error = "Password must be at least 3 characters"
            return
        }
        
        if (confirmPassword.isEmpty()) {
            binding.tilConfirmPassword.error = "Confirm password is required"
            return
        }
        
        if (password != confirmPassword) {
            binding.tilConfirmPassword.error = "Passwords do not match"
            return
        }
        
        // Clear errors
        clearErrors()
        
        // Show loading
        showLoading(true)
        
        val registerRequest = RegisterRequest(
            username = username,
            email = email,
            password = password,
            confirmPassword = confirmPassword,
            phoneNumber = phoneNumber.ifEmpty { null },
            fullName = fullName
        )
        
        lifecycleScope.launch {
            repository.register(registerRequest).fold(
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
                    val intent = Intent(this@RegisterActivity, MainActivity::class.java)
                    intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
                    startActivity(intent)
                    finish()
                },
                onFailure = { exception ->
                    showLoading(false)
                    Toast.makeText(
                        this@RegisterActivity,
                        exception.message ?: "Registration failed",
                        Toast.LENGTH_LONG
                    ).show()
                }
            )
        }
    }
    
    private fun clearErrors() {
        binding.tilFullName.error = null
        binding.tilUsername.error = null
        binding.tilEmail.error = null
        binding.tilPhoneNumber.error = null
        binding.tilPassword.error = null
        binding.tilConfirmPassword.error = null
    }
    
    private fun showLoading(show: Boolean) {
        binding.progressBar.visibility = if (show) View.VISIBLE else View.GONE
        binding.btnRegister.isEnabled = !show
        binding.etFullName.isEnabled = !show
        binding.etUsername.isEnabled = !show
        binding.etEmail.isEnabled = !show
        binding.etPhoneNumber.isEnabled = !show
        binding.etPassword.isEnabled = !show
        binding.etConfirmPassword.isEnabled = !show
    }
}