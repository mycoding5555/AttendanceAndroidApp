package com.attendance.app.ui.students

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.attendance.app.databinding.ItemStudentBinding
import com.attendance.app.data.models.StudentResponse

class StudentsAdapter(
    private val onStudentClick: (StudentResponse) -> Unit,
    private val onMoreClick: (StudentResponse, View) -> Unit
) : ListAdapter<StudentResponse, StudentsAdapter.StudentViewHolder>(StudentDiffCallback()) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): StudentViewHolder {
        val binding = ItemStudentBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return StudentViewHolder(binding)
    }

    override fun onBindViewHolder(holder: StudentViewHolder, position: Int) {
        holder.bind(getItem(position))
    }

    inner class StudentViewHolder(
        private val binding: ItemStudentBinding
    ) : RecyclerView.ViewHolder(binding.root) {

        fun bind(student: StudentResponse) {
            binding.apply {
                tvStudentName.text = student.name
                
                // Show student ID if available, otherwise hide the view
                if (!student.studentId.isNullOrEmpty()) {
                    tvStudentId.text = student.studentId
                    tvStudentId.visibility = View.VISIBLE
                } else {
                    tvStudentId.visibility = View.GONE
                }
                
                // Show email if available, otherwise hide the view
                if (!student.email.isNullOrEmpty()) {
                    tvStudentEmail.text = student.email
                    tvStudentEmail.visibility = View.VISIBLE
                } else {
                    tvStudentEmail.visibility = View.GONE
                }
                
                // Click listeners
                root.setOnClickListener {
                    onStudentClick(student)
                }
                
                btnMore.setOnClickListener { view ->
                    onMoreClick(student, view)
                }
            }
        }
    }

    class StudentDiffCallback : DiffUtil.ItemCallback<StudentResponse>() {
        override fun areItemsTheSame(oldItem: StudentResponse, newItem: StudentResponse): Boolean {
            return oldItem.id == newItem.id
        }

        override fun areContentsTheSame(oldItem: StudentResponse, newItem: StudentResponse): Boolean {
            return oldItem == newItem
        }
    }
}