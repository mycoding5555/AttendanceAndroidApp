package com.attendance.app.data.models

import android.os.Parcelable
import kotlinx.parcelize.Parcelize
import java.time.LocalDate

// Authentication Models
@Parcelize
data class LoginRequest(
    val usernameOrEmail: String,
    val password: String
) : Parcelable

@Parcelize
data class RegisterRequest(
    val username: String,
    val email: String,
    val password: String,
    val confirmPassword: String,
    val phoneNumber: String? = null,
    val securityQuestion: String? = null,
    val securityAnswer: String? = null,
    val fullName: String? = null
) : Parcelable

@Parcelize
data class AuthResponse(
    val token: String,
    val teacherId: Long,
    val username: String,
    val email: String,
    val fullName: String?
) : Parcelable

// Teacher Models
@Parcelize
data class TeacherResponse(
    val id: Long,
    val username: String,
    val email: String,
    val fullName: String?,
    val phoneNumber: String?,
    val description: String?,
    val avatar: String?
) : Parcelable

@Parcelize
data class CreateTeacherRequest(
    val fullName: String,
    val username: String,
    val email: String,
    val phoneNumber: String? = null,
    val description: String? = null,
    val avatar: String? = null,
    val password: String
) : Parcelable

// Student Models
@Parcelize
data class StudentResponse(
    val id: Long,
    val name: String,
    val studentId: String?,
    val email: String?,
    val phoneNumber: String?,
    val avatar: String?
) : Parcelable

@Parcelize
data class CreateStudentRequest(
    val name: String,
    val studentId: String? = null,
    val email: String? = null,
    val phoneNumber: String? = null,
    val avatar: String? = null
) : Parcelable

// Group Models
@Parcelize
data class GroupResponse(
    val id: Long,
    val name: String,
    val description: String?,
    val students: List<StudentResponse> = listOf()
) : Parcelable

@Parcelize
data class CreateGroupRequest(
    val name: String,
    val description: String? = null
) : Parcelable

// Subject Models
@Parcelize
data class SubjectResponse(
    val id: Long,
    val name: String,
    val description: String?,
    val teacher: TeacherResponse?
) : Parcelable

@Parcelize
data class CreateSubjectRequest(
    val name: String,
    val description: String? = null,
    val teacherId: Long? = null
) : Parcelable

// Timeslot Models
@Parcelize
data class TimeslotResponse(
    val id: Long,
    val group: GroupResponse,
    val subject: SubjectResponse,
    val date: String, // Will be converted to LocalDate
    val session: Int,
    val roomName: String?
) : Parcelable

@Parcelize
data class CreateTimeslotRequest(
    val groupId: Long,
    val subjectId: Long,
    val date: String, // Will be converted to LocalDate
    val sessions: List<Int>,
    val roomName: String? = null
) : Parcelable

// Attendance Models
enum class AttendanceStatus {
    PRESENT, LATE, ABSENT
}

@Parcelize
data class AttendanceResponse(
    val id: Long,
    val student: StudentResponse,
    val subject: SubjectResponse,
    val date: String, // Will be converted to LocalDate
    val session: Int,
    val status: AttendanceStatus
) : Parcelable

@Parcelize
data class MarkAttendanceRequest(
    val studentId: Long,
    val subjectId: Long,
    val date: String, // Will be converted to LocalDate
    val session: Int,
    val status: AttendanceStatus
) : Parcelable

@Parcelize
data class AttendanceStatsResponse(
    val studentId: Long,
    val studentName: String,
    val subjectId: Long,
    val subjectName: String,
    val totalClasses: Long,
    val presentCount: Long,
    val lateCount: Long,
    val absentCount: Long,
    val attendanceRate: Double
) : Parcelable

// Common Response Wrapper
data class ApiResponse<T>(
    val success: Boolean,
    val message: String,
    val data: T? = null
)