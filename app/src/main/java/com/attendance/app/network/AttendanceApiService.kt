package com.attendance.app.network

import com.attendance.app.data.models.*
import retrofit2.Response
import retrofit2.http.*

interface AttendanceApiService {
    
    // Authentication Endpoints
    @POST("auth/login")
    suspend fun login(@Body request: LoginRequest): Response<ApiResponse<AuthResponse>>
    
    @POST("auth/register")
    suspend fun register(@Body request: RegisterRequest): Response<ApiResponse<AuthResponse>>
    
    // Teachers Endpoints
    @GET("teachers")
    suspend fun getAllTeachers(): Response<ApiResponse<List<TeacherResponse>>>
    
    @GET("teachers/{id}")
    suspend fun getTeacherById(@Path("id") id: Long): Response<ApiResponse<TeacherResponse>>
    
    @POST("teachers")
    suspend fun createTeacher(@Body request: CreateTeacherRequest): Response<ApiResponse<TeacherResponse>>
    
    // Students Endpoints
    @GET("students")
    suspend fun getAllStudents(): Response<ApiResponse<List<StudentResponse>>>
    
    @GET("students/{id}")
    suspend fun getStudentById(@Path("id") id: Long): Response<ApiResponse<StudentResponse>>
    
    @POST("students")
    suspend fun createStudent(@Body request: CreateStudentRequest): Response<ApiResponse<StudentResponse>>
    
    @PUT("students/{id}")
    suspend fun updateStudent(@Path("id") id: Long, @Body request: CreateStudentRequest): Response<ApiResponse<StudentResponse>>
    
    @DELETE("students/{id}")
    suspend fun deleteStudent(@Path("id") id: Long): Response<ApiResponse<String>>
    
    // Groups Endpoints
    @GET("groups")
    suspend fun getAllGroups(): Response<ApiResponse<List<GroupResponse>>>
    
    @GET("groups/{id}")
    suspend fun getGroupById(@Path("id") id: Long): Response<ApiResponse<GroupResponse>>
    
    @GET("groups/{id}/students")
    suspend fun getStudentsInGroup(@Path("id") id: Long): Response<ApiResponse<List<StudentResponse>>>
    
    @POST("groups")
    suspend fun createGroup(@Body request: CreateGroupRequest): Response<ApiResponse<GroupResponse>>
    
    // Subjects Endpoints
    @GET("subjects")
    suspend fun getAllSubjects(): Response<ApiResponse<List<SubjectResponse>>>
    
    @GET("subjects/{id}")
    suspend fun getSubjectById(@Path("id") id: Long): Response<ApiResponse<SubjectResponse>>
    
    @GET("subjects/teacher/{teacherId}")
    suspend fun getSubjectsByTeacher(@Path("teacherId") teacherId: Long): Response<ApiResponse<List<SubjectResponse>>>
    
    @POST("subjects")
    suspend fun createSubject(@Body request: CreateSubjectRequest): Response<ApiResponse<SubjectResponse>>
    
    // Timeslots Endpoints
    @GET("timeslots")
    suspend fun getAllTimeslots(): Response<ApiResponse<List<TimeslotResponse>>>
    
    @GET("timeslots/{id}")
    suspend fun getTimeslotById(@Path("id") id: Long): Response<ApiResponse<TimeslotResponse>>
    
    @GET("timeslots/group/{groupId}")
    suspend fun getTimeslotsByGroup(@Path("groupId") groupId: Long): Response<ApiResponse<List<TimeslotResponse>>>
    
    @GET("timeslots/group/{groupId}/subject/{subjectId}")
    suspend fun getTimeslotsByGroupAndSubject(
        @Path("groupId") groupId: Long,
        @Path("subjectId") subjectId: Long
    ): Response<ApiResponse<List<TimeslotResponse>>>
    
    @POST("timeslots")
    suspend fun createTimeslots(@Body request: CreateTimeslotRequest): Response<ApiResponse<List<TimeslotResponse>>>
    
    // Attendance Endpoints
    @POST("attendance/mark")
    suspend fun markAttendance(@Body request: MarkAttendanceRequest): Response<ApiResponse<AttendanceResponse>>
    
    @GET("attendance/group/{groupId}/subject/{subjectId}")
    suspend fun getAttendanceForClass(
        @Path("groupId") groupId: Long,
        @Path("subjectId") subjectId: Long
    ): Response<ApiResponse<List<AttendanceResponse>>>
    
    @GET("attendance/student/{studentId}")
    suspend fun getStudentAttendanceHistory(@Path("studentId") studentId: Long): Response<ApiResponse<List<AttendanceResponse>>>
    
    @GET("attendance/subject/{subjectId}")
    suspend fun getAttendanceForSubject(@Path("subjectId") subjectId: Long): Response<ApiResponse<List<AttendanceResponse>>>
    
    @GET("attendance/stats/student/{studentId}/subject/{subjectId}")
    suspend fun getAttendanceStats(
        @Path("studentId") studentId: Long,
        @Path("subjectId") subjectId: Long
    ): Response<ApiResponse<AttendanceStatsResponse>>
}