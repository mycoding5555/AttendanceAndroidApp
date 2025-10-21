package com.attendance.app.ui.students

import android.app.Dialog
import android.content.Intent
import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.view.View
import android.widget.PopupMenu
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import com.attendance.app.R
import com.attendance.app.databinding.ActivityStudentsBinding
import com.attendance.app.databinding.DialogAddStudentBinding
import com.attendance.app.data.models.CreateStudentRequest
import com.attendance.app.data.models.StudentResponse
import com.attendance.app.data.repository.AttendanceRepository
import com.google.android.material.dialog.MaterialAlertDialogBuilder
import kotlinx.coroutines.launch

class StudentsActivity : AppCompatActivity() {
    
    private lateinit var binding: ActivityStudentsBinding
    private lateinit var studentsAdapter: StudentsAdapter
    private val repository = AttendanceRepository()
    private var allStudents = listOf<StudentResponse>()
    
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityStudentsBinding.inflate(layoutInflater)
        setContentView(binding.root)
        
        setupToolbar()
        setupRecyclerView()
        setupSearchView()
        setupFab()
        loadStudents()
    }
    
    private fun setupToolbar() {
        setSupportActionBar(binding.toolbar)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        supportActionBar?.title = "Students"
        
        binding.toolbar.setNavigationOnClickListener {
            finish()
        }
    }
    
    private fun setupRecyclerView() {
        studentsAdapter = StudentsAdapter(
            onStudentClick = { student ->
                // TODO: Navigate to student details
                Toast.makeText(this, "Student: ${student.name}", Toast.LENGTH_SHORT).show()
            },
            onMoreClick = { student, view ->
                showStudentMenu(student, view)
            }
        )
        
        binding.recyclerViewStudents.apply {
            adapter = studentsAdapter
            layoutManager = LinearLayoutManager(this@StudentsActivity)
        }
    }
    
    private fun setupSearchView() {
        binding.etSearch.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {
                filterStudents(s.toString())
            }
            
            override fun afterTextChanged(s: Editable?) {}
        })
    }
    
    private fun setupFab() {
        binding.fabAddStudent.setOnClickListener {
            showAddStudentDialog()
        }
    }
    
    private fun loadStudents() {
        showLoading(true)
        
        lifecycleScope.launch {
            repository.getAllStudents().fold(
                onSuccess = { students ->
                    allStudents = students
                    studentsAdapter.submitList(students)
                    showLoading(false)
                    updateEmptyState(students.isEmpty())
                },
                onFailure = { exception ->
                    showLoading(false)
                    Toast.makeText(
                        this@StudentsActivity,
                        "Failed to load students: ${exception.message}",
                        Toast.LENGTH_LONG
                    ).show()
                    updateEmptyState(true)
                }
            )
        }
        
        // Setup swipe refresh
        binding.swipeRefresh.setOnRefreshListener {
            lifecycleScope.launch {
                repository.getAllStudents().fold(
                    onSuccess = { students ->
                        allStudents = students
                        studentsAdapter.submitList(students)
                        binding.swipeRefresh.isRefreshing = false
                        updateEmptyState(students.isEmpty())
                    },
                    onFailure = { exception ->
                        binding.swipeRefresh.isRefreshing = false
                        Toast.makeText(
                            this@StudentsActivity,
                            "Failed to refresh: ${exception.message}",
                            Toast.LENGTH_SHORT
                        ).show()
                    }
                )
            }
        }
    }
    
    private fun filterStudents(query: String) {
        if (query.isBlank()) {
            studentsAdapter.submitList(allStudents)
        } else {
            val filteredList = allStudents.filter { student ->
                student.name.contains(query, ignoreCase = true) ||
                student.studentId?.contains(query, ignoreCase = true) == true ||
                student.email?.contains(query, ignoreCase = true) == true
            }
            studentsAdapter.submitList(filteredList)
        }
    }
    
    private fun showStudentMenu(student: StudentResponse, view: View) {
        val popup = PopupMenu(this, view)
        popup.menuInflater.inflate(R.menu.student_menu, popup.menu)
        
        popup.setOnMenuItemClickListener { item ->
            when (item.itemId) {
                R.id.action_edit -> {
                    // TODO: Edit student
                    Toast.makeText(this, "Edit ${student.name}", Toast.LENGTH_SHORT).show()
                    true
                }
                R.id.action_delete -> {
                    confirmDeleteStudent(student)
                    true
                }
                R.id.action_view_attendance -> {
                    // TODO: View attendance
                    Toast.makeText(this, "View attendance for ${student.name}", Toast.LENGTH_SHORT).show()
                    true
                }
                else -> false
            }
        }
        
        popup.show()
    }
    
    private fun confirmDeleteStudent(student: StudentResponse) {
        MaterialAlertDialogBuilder(this)
            .setTitle("Delete Student")
            .setMessage("Are you sure you want to delete ${student.name}?")
            .setPositiveButton("Delete") { _, _ ->
                // TODO: Implement delete functionality
                Toast.makeText(this, "Delete functionality coming soon", Toast.LENGTH_SHORT).show()
            }
            .setNegativeButton("Cancel", null)
            .show()
    }
    
    private fun showAddStudentDialog() {
        val dialogBinding = DialogAddStudentBinding.inflate(layoutInflater)
        
        val dialog = MaterialAlertDialogBuilder(this)
            .setTitle("Add New Student")
            .setView(dialogBinding.root)
            .setPositiveButton("Add", null)
            .setNegativeButton("Cancel", null)
            .create()
        
        dialog.show()
        
        // Override positive button to prevent auto-dismiss
        dialog.getButton(Dialog.BUTTON_POSITIVE).setOnClickListener {
            val name = dialogBinding.etStudentName.text.toString().trim()
            val studentId = dialogBinding.etStudentId.text.toString().trim()
            val email = dialogBinding.etEmail.text.toString().trim()
            val phone = dialogBinding.etPhoneNumber.text.toString().trim()
            
            if (name.isEmpty()) {
                dialogBinding.tilStudentName.error = "Name is required"
                return@setOnClickListener
            }
            
            if (email.isNotEmpty() && !android.util.Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
                dialogBinding.tilEmail.error = "Invalid email format"
                return@setOnClickListener
            }
            
            // Clear errors
            dialogBinding.tilStudentName.error = null
            dialogBinding.tilEmail.error = null
            
            addStudent(
                CreateStudentRequest(
                    name = name,
                    studentId = studentId.ifEmpty { null },
                    email = email.ifEmpty { null },
                    phoneNumber = phone.ifEmpty { null }
                ),
                dialog
            )
        }
    }
    
    private fun addStudent(request: CreateStudentRequest, dialog: Dialog) {
        lifecycleScope.launch {
            repository.createStudent(request).fold(
                onSuccess = { newStudent ->
                    dialog.dismiss()
                    Toast.makeText(this@StudentsActivity, "Student added successfully", Toast.LENGTH_SHORT).show()
                    loadStudents() // Refresh the list
                },
                onFailure = { exception ->
                    Toast.makeText(
                        this@StudentsActivity,
                        "Failed to add student: ${exception.message}",
                        Toast.LENGTH_LONG
                    ).show()
                }
            )
        }
    }
    
    private fun showLoading(show: Boolean) {
        binding.progressBar.visibility = if (show) View.VISIBLE else View.GONE
        binding.recyclerViewStudents.visibility = if (show) View.GONE else View.VISIBLE
    }
    
    private fun updateEmptyState(isEmpty: Boolean) {
        binding.layoutEmpty.visibility = if (isEmpty) View.VISIBLE else View.GONE
        binding.recyclerViewStudents.visibility = if (isEmpty) View.GONE else View.VISIBLE
    }
}