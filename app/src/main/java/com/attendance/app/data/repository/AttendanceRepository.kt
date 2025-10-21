package com.attendance.app.data.repository

import com.attendance.app.data.models.*
import com.attendance.app.network.ApiClient
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class AttendanceRepository {
    
    private val apiService = ApiClient.apiService
    
    // Authentication
    suspend fun login(request: LoginRequest): Result<AuthResponse> {
        return withContext(Dispatchers.IO) {
            try {
                val response = apiService.login(request)
                if (response.isSuccessful && response.body()?.success == true) {
                    response.body()?.data?.let {
                        Result.success(it)
                    } ?: Result.failure(Exception("No data received"))
                } else {
                    Result.failure(Exception(response.body()?.message ?: "Login failed"))
                }
            } catch (e: Exception) {
                Result.failure(e)
            }
        }
    }
    
    suspend fun register(request: RegisterRequest): Result<AuthResponse> {
        return withContext(Dispatchers.IO) {
            try {
                val response = apiService.register(request)
                if (response.isSuccessful && response.body()?.success == true) {
                    response.body()?.data?.let {
                        Result.success(it)
                    } ?: Result.failure(Exception("No data received"))
                } else {
                    Result.failure(Exception(response.body()?.message ?: "Registration failed"))
                }
            } catch (e: Exception) {
                Result.failure(e)
            }
        }
    }
    
    // Teachers
    suspend fun getAllTeachers(): Result<List<TeacherResponse>> {
        return withContext(Dispatchers.IO) {
            try {
                val response = apiService.getAllTeachers()
                if (response.isSuccessful && response.body()?.success == true) {
                    response.body()?.data?.let {
                        Result.success(it)
                    } ?: Result.failure(Exception("No data received"))
                } else {
                    Result.failure(Exception(response.body()?.message ?: "Failed to fetch teachers"))
                }
            } catch (e: Exception) {
                Result.failure(e)
            }
        }
    }
    
    // Students
    suspend fun getAllStudents(): Result<List<StudentResponse>> {
        return withContext(Dispatchers.IO) {
            try {
                val response = apiService.getAllStudents()
                if (response.isSuccessful && response.body()?.success == true) {
                    response.body()?.data?.let {
                        Result.success(it)
                    } ?: Result.failure(Exception("No data received"))
                } else {
                    Result.failure(Exception(response.body()?.message ?: "Failed to fetch students"))
                }
            } catch (e: Exception) {
                Result.failure(e)
            }
        }
    }
    
    suspend fun createStudent(request: CreateStudentRequest): Result<StudentResponse> {
        return withContext(Dispatchers.IO) {
            try {
                val response = apiService.createStudent(request)
                if (response.isSuccessful && response.body()?.success == true) {
                    response.body()?.data?.let {
                        Result.success(it)
                    } ?: Result.failure(Exception("No data received"))
                } else {
                    Result.failure(Exception(response.body()?.message ?: "Failed to create student"))
                }
            } catch (e: Exception) {
                Result.failure(e)
            }
        }
    }
    
    // Groups
    suspend fun getAllGroups(): Result<List<GroupResponse>> {
        return withContext(Dispatchers.IO) {
            try {
                val response = apiService.getAllGroups()
                if (response.isSuccessful && response.body()?.success == true) {
                    response.body()?.data?.let {
                        Result.success(it)
                    } ?: Result.failure(Exception("No data received"))
                } else {
                    Result.failure(Exception(response.body()?.message ?: "Failed to fetch groups"))
                }
            } catch (e: Exception) {
                Result.failure(e)
            }
        }
    }
    
    // Subjects
    suspend fun getAllSubjects(): Result<List<SubjectResponse>> {
        return withContext(Dispatchers.IO) {
            try {
                val response = apiService.getAllSubjects()
                if (response.isSuccessful && response.body()?.success == true) {
                    response.body()?.data?.let {
                        Result.success(it)
                    } ?: Result.failure(Exception("No data received"))
                } else {
                    Result.failure(Exception(response.body()?.message ?: "Failed to fetch subjects"))
                }
            } catch (e: Exception) {
                Result.failure(e)
            }
        }
    }
    
    // Attendance
    suspend fun markAttendance(request: MarkAttendanceRequest): Result<AttendanceResponse> {
        return withContext(Dispatchers.IO) {
            try {
                val response = apiService.markAttendance(request)
                if (response.isSuccessful && response.body()?.success == true) {
                    response.body()?.data?.let {
                        Result.success(it)
                    } ?: Result.failure(Exception("No data received"))
                } else {
                    Result.failure(Exception(response.body()?.message ?: "Failed to mark attendance"))
                }
            } catch (e: Exception) {
                Result.failure(e)
            }
        }
    }
    
    suspend fun getAttendanceForClass(groupId: Long, subjectId: Long): Result<List<AttendanceResponse>> {
        return withContext(Dispatchers.IO) {
            try {
                val response = apiService.getAttendanceForClass(groupId, subjectId)
                if (response.isSuccessful && response.body()?.success == true) {
                    response.body()?.data?.let {
                        Result.success(it)
                    } ?: Result.failure(Exception("No data received"))
                } else {
                    Result.failure(Exception(response.body()?.message ?: "Failed to fetch attendance"))
                }
            } catch (e: Exception) {
                Result.failure(e)
            }
        }
    }
    
    suspend fun getStudentAttendanceHistory(studentId: Long): Result<List<AttendanceResponse>> {
        return withContext(Dispatchers.IO) {
            try {
                val response = apiService.getStudentAttendanceHistory(studentId)
                if (response.isSuccessful && response.body()?.success == true) {
                    response.body()?.data?.let {
                        Result.success(it)
                    } ?: Result.failure(Exception("No data received"))
                } else {
                    Result.failure(Exception(response.body()?.message ?: "Failed to fetch attendance history"))
                }
            } catch (e: Exception) {
                Result.failure(e)
            }
        }
    }
}