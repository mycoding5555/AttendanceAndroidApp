package com.attendance.app.ui.attendance

import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.attendance.app.databinding.ActivityAttendanceBinding

class AttendanceActivity : AppCompatActivity() {
    
    private lateinit var binding: ActivityAttendanceBinding
    
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityAttendanceBinding.inflate(layoutInflater)
        setContentView(binding.root)
        
        setupToolbar()
        
        // Show coming soon message
        Toast.makeText(this, "Attendance tracking feature coming soon!", Toast.LENGTH_LONG).show()
    }
    
    private fun setupToolbar() {
        setSupportActionBar(binding.toolbar)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        supportActionBar?.title = "Attendance"
        
        binding.toolbar.setNavigationOnClickListener {
            finish()
        }
    }
}