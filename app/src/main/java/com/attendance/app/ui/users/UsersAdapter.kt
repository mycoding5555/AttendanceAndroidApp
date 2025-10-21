package com.attendance.app.ui.users

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.attendance.app.databinding.ItemUserBinding
import com.attendance.app.data.models.TeacherResponse

class UsersAdapter(
    private val onUserClick: (TeacherResponse) -> Unit
) : ListAdapter<TeacherResponse, UsersAdapter.UserViewHolder>(UserDiffCallback()) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): UserViewHolder {
        val binding = ItemUserBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return UserViewHolder(binding)
    }

    override fun onBindViewHolder(holder: UserViewHolder, position: Int) {
        holder.bind(getItem(position))
    }

    inner class UserViewHolder(
        private val binding: ItemUserBinding
    ) : RecyclerView.ViewHolder(binding.root) {

        fun bind(teacher: TeacherResponse) {
            binding.apply {
                // Set name (full name or username as fallback)
                tvUserName.text = teacher.fullName ?: teacher.username
                
                // Set username with @ prefix
                tvUsername.text = "@${teacher.username}"
                
                // Set email
                tvEmail.text = teacher.email
                
                // Set description if available
                if (!teacher.description.isNullOrEmpty()) {
                    tvDescription.text = teacher.description
                    tvDescription.visibility = View.VISIBLE
                } else {
                    tvDescription.visibility = View.GONE
                }
                
                // Click listener
                root.setOnClickListener {
                    onUserClick(teacher)
                }
                
                // Hide more button for now
                btnMore.visibility = View.GONE
            }
        }
    }

    class UserDiffCallback : DiffUtil.ItemCallback<TeacherResponse>() {
        override fun areItemsTheSame(oldItem: TeacherResponse, newItem: TeacherResponse): Boolean {
            return oldItem.id == newItem.id
        }

        override fun areContentsTheSame(oldItem: TeacherResponse, newItem: TeacherResponse): Boolean {
            return oldItem == newItem
        }
    }
}