package com.attendance.app.ui.main

import android.content.Intent
import android.os.Bundle
import android.view.MenuItem
import android.widget.Toast
import androidx.appcompat.app.ActionBarDrawerToggle
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.GravityCompat
import androidx.lifecycle.lifecycleScope
import com.attendance.app.R
import com.attendance.app.databinding.ActivityMainBinding
import com.attendance.app.data.repository.AttendanceRepository
import com.attendance.app.ui.attendance.AttendanceActivity
import com.attendance.app.ui.auth.LoginActivity
import com.attendance.app.ui.students.StudentsActivity
import com.attendance.app.ui.users.UsersActivity
import com.attendance.app.utils.AuthTokenManager
import com.google.android.material.navigation.NavigationView
import kotlinx.coroutines.launch

class MainActivity : AppCompatActivity(), NavigationView.OnNavigationItemSelectedListener {
    
    private lateinit var binding: ActivityMainBinding
    private lateinit var toggle: ActionBarDrawerToggle
    private val repository = AttendanceRepository()
    
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)
        
        setupToolbar()
        setupNavigationDrawer()
        setupClickListeners()
        loadDashboardData()
        updateUserInfo()
    }
    
    private fun setupToolbar() {
        setSupportActionBar(binding.toolbar)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        supportActionBar?.title = "Dashboard"
    }
    
    private fun setupNavigationDrawer() {
        toggle = ActionBarDrawerToggle(
            this,
            binding.drawerLayout,
            binding.toolbar,
            R.string.app_name,
            R.string.app_name
        )
        binding.drawerLayout.addDrawerListener(toggle)
        toggle.syncState()
        
        binding.navigationView.setNavigationItemSelectedListener(this)
    }
    
    private fun setupClickListeners() {
        binding.cardStudents.setOnClickListener {
            startActivity(Intent(this, StudentsActivity::class.java))
        }
        
        binding.cardAttendance.setOnClickListener {
            startActivity(Intent(this, AttendanceActivity::class.java))
        }
        
        binding.cardUsers.setOnClickListener {
            startActivity(Intent(this, UsersActivity::class.java))
        }
        
        binding.cardProfile.setOnClickListener {
            // TODO: Implement profile activity
            Toast.makeText(this, "Profile feature coming soon", Toast.LENGTH_SHORT).show()
        }
    }
    
    private fun updateUserInfo() {
        val fullName = AuthTokenManager.getFullName() ?: AuthTokenManager.getUsername() ?: "Teacher"
        binding.tvTeacherName.text = fullName
        
        // Update navigation header
        val headerView = binding.navigationView.getHeaderView(0)
        val tvUserName = headerView.findViewById<android.widget.TextView>(R.id.tvUserName)
        val tvUserEmail = headerView.findViewById<android.widget.TextView>(R.id.tvUserEmail)
        
        tvUserName.text = fullName
        tvUserEmail.text = AuthTokenManager.getEmail() ?: ""
    }
    
    private fun loadDashboardData() {
        lifecycleScope.launch {
            // Load students count
            repository.getAllStudents().fold(
                onSuccess = { students ->
                    binding.tvStudentCount.text = "${students.size} students"
                },
                onFailure = {
                    binding.tvStudentCount.text = "- students"
                }
            )
            
            // Load teachers count
            repository.getAllTeachers().fold(
                onSuccess = { teachers ->
                    binding.tvTeacherCount.text = "${teachers.size} teachers"
                },
                onFailure = {
                    binding.tvTeacherCount.text = "- teachers"
                }
            )
        }
    }
    
    override fun onNavigationItemSelected(item: MenuItem): Boolean {
        when (item.itemId) {
            R.id.nav_dashboard -> {
                // Already on dashboard
            }
            R.id.nav_students -> {
                startActivity(Intent(this, StudentsActivity::class.java))
            }
            R.id.nav_attendance -> {
                startActivity(Intent(this, AttendanceActivity::class.java))
            }
            R.id.nav_users -> {
                startActivity(Intent(this, UsersActivity::class.java))
            }
            R.id.nav_profile -> {
                Toast.makeText(this, "Profile feature coming soon", Toast.LENGTH_SHORT).show()
            }
            R.id.nav_logout -> {
                logout()
            }
        }
        
        binding.drawerLayout.closeDrawer(GravityCompat.START)
        return true
    }
    
    private fun logout() {
        AuthTokenManager.clearAll()
        val intent = Intent(this, LoginActivity::class.java)
        intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
        startActivity(intent)
        finish()
    }
    
    override fun onBackPressed() {
        if (binding.drawerLayout.isDrawerOpen(GravityCompat.START)) {
            binding.drawerLayout.closeDrawer(GravityCompat.START)
        } else {
            super.onBackPressed()
        }
    }
}