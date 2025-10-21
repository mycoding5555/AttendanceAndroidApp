package com.attendance.app.ui.users

import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import com.attendance.app.databinding.ActivityUsersBinding
import com.attendance.app.data.repository.AttendanceRepository
import kotlinx.coroutines.launch

class UsersActivity : AppCompatActivity() {
    
    private lateinit var binding: ActivityUsersBinding
    private lateinit var usersAdapter: UsersAdapter
    private val repository = AttendanceRepository()
    
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityUsersBinding.inflate(layoutInflater)
        setContentView(binding.root)
        
        setupToolbar()
        setupRecyclerView()
        loadUsers()
    }
    
    private fun setupToolbar() {
        setSupportActionBar(binding.toolbar)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        supportActionBar?.title = "Teachers & Staff"
        
        binding.toolbar.setNavigationOnClickListener {
            finish()
        }
    }
    
    private fun setupRecyclerView() {
        usersAdapter = UsersAdapter { teacher ->
            Toast.makeText(this, "Teacher: ${teacher.fullName ?: teacher.username}", Toast.LENGTH_SHORT).show()
        }
        
        binding.recyclerViewUsers.apply {
            adapter = usersAdapter
            layoutManager = LinearLayoutManager(this@UsersActivity)
        }
    }
    
    private fun loadUsers() {
        showLoading(true)
        
        lifecycleScope.launch {
            repository.getAllTeachers().fold(
                onSuccess = { teachers ->
                    usersAdapter.submitList(teachers)
                    showLoading(false)
                    updateEmptyState(teachers.isEmpty())
                },
                onFailure = { exception ->
                    showLoading(false)
                    Toast.makeText(
                        this@UsersActivity,
                        "Failed to load teachers: ${exception.message}",
                        Toast.LENGTH_LONG
                    ).show()
                    updateEmptyState(true)
                }
            )
        }
        
        // Setup swipe refresh
        binding.swipeRefresh.setOnRefreshListener {
            lifecycleScope.launch {
                repository.getAllTeachers().fold(
                    onSuccess = { teachers ->
                        usersAdapter.submitList(teachers)
                        binding.swipeRefresh.isRefreshing = false
                        updateEmptyState(teachers.isEmpty())
                    },
                    onFailure = { exception ->
                        binding.swipeRefresh.isRefreshing = false
                        Toast.makeText(
                            this@UsersActivity,
                            "Failed to refresh: ${exception.message}",
                            Toast.LENGTH_SHORT
                        ).show()
                    }
                )
            }
        }
    }
    
    private fun showLoading(show: Boolean) {
        binding.progressBar.visibility = if (show) View.VISIBLE else View.GONE
        binding.recyclerViewUsers.visibility = if (show) View.GONE else View.VISIBLE
    }
    
    private fun updateEmptyState(isEmpty: Boolean) {
        binding.layoutEmpty.visibility = if (isEmpty) View.VISIBLE else View.GONE
        binding.recyclerViewUsers.visibility = if (isEmpty) View.GONE else View.VISIBLE
    }
}