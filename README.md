# Attendance Manager Android App

## Overview
This is a modern, beautiful Android application built with Kotlin that connects to your Spring Boot attendance system backend. The app provides a comprehensive solution for teachers to manage students and track attendance.

## Features
✅ **Authentication System**
- Beautiful login/register screens with Material Design
- JWT token management
- Secure session handling

✅ **Modern Dashboard**
- Quick access to all features
- Real-time statistics
- Beautiful card-based UI with gradients

✅ **Project Structure**
- Clean MVVM architecture
- Retrofit for API communication
- Material Design 3 components
- Responsive layouts

## Project Structure
```
app/src/main/java/com/attendance/app/
├── data/
│   ├── models/           # Data models matching backend DTOs
│   └── repository/       # Repository layer for API calls
├── network/              # Retrofit API service
├── ui/
│   ├── auth/            # Login/Register activities
│   ├── main/            # Dashboard activity
│   ├── splash/          # Splash screen
│   ├── students/        # Student management (to be implemented)
│   ├── attendance/      # Attendance tracking (to be implemented)
│   └── users/           # User management (to be implemented)
└── utils/               # Utility classes (AuthTokenManager, etc.)
```

## Key Components

### 1. Authentication System
- **LoginActivity**: Beautiful login form with validation
- **RegisterActivity**: Teacher registration with form validation
- **AuthTokenManager**: JWT token storage and management
- **SplashActivity**: App startup with automatic login check

### 2. API Integration
- **AttendanceApiService**: Retrofit interface matching your backend
- **ApiClient**: HTTP client with JWT authentication interceptor
- **AttendanceRepository**: Repository pattern for data access

### 3. Modern UI Components
- **Material Design 3** theme with custom colors
- **Gradient backgrounds** and beautiful card layouts
- **Navigation drawer** with user profile
- **Responsive design** for different screen sizes

### 4. Data Models
Complete Kotlin data classes matching your backend DTOs:
- AuthResponse, LoginRequest, RegisterRequest
- StudentResponse, TeacherResponse
- AttendanceResponse, AttendanceStatus
- GroupResponse, SubjectResponse, TimeslotResponse

## Setup Instructions

### 1. Import Project
1. Open Android Studio
2. Select "Open an existing project"
3. Navigate to `/Users/sarotmoniodom/AttendanceAndroidApp`
4. Wait for Gradle sync to complete

### 2. Configure Backend URL
In `ApiClient.kt`, update the BASE_URL:
```kotlin
private const val BASE_URL = "http://10.0.2.2:8080/api/" // For emulator
// or
private const val BASE_URL = "http://YOUR_IP:8080/api/" // For physical device
```

### 3. Build and Run
1. Connect Android device or start emulator
2. Click "Run" button in Android Studio
3. App will install and launch

## Backend Integration
The app is fully integrated with your Spring Boot backend:

### Authentication Endpoints
- `POST /api/auth/login` - Teacher login
- `POST /api/auth/register` - Teacher registration

### Data Endpoints
- `GET /api/students` - Fetch all students
- `GET /api/teachers` - Fetch all teachers
- `GET /api/groups` - Fetch all groups
- `GET /api/subjects` - Fetch all subjects
- `POST /api/attendance/mark` - Mark attendance
- `GET /api/attendance/...` - Various attendance queries

## Features Implemented
✅ Splash screen with auto-login
✅ Beautiful login/register forms
✅ JWT authentication
✅ Modern dashboard with statistics
✅ Navigation drawer
✅ Material Design 3 theming
✅ API service layer
✅ Repository pattern
✅ Error handling

## Next Steps (Planned Features)
🔄 **Student Management Activity**
- View all students in a RecyclerView
- Add new students
- Edit/delete students
- Search functionality

🔄 **Attendance Tracking Activity**
- Calendar view for date selection
- Student list with attendance status
- Quick attendance marking
- Attendance history

🔄 **User Management Activity**
- View all teachers
- Teacher profiles
- Statistics and reports

## Testing with Backend
1. Ensure your Spring Boot server is running on `localhost:8080`
2. Use the test credentials from your backend:
   - Username: `john_doe`, Password: `password123`
   - Username: `jane_smith`, Password: `password123`
   - Username: `bob_wilson`, Password: `password123`

## Technical Details
- **Minimum SDK**: 24 (Android 7.0)
- **Target SDK**: 34 (Android 14)
- **Kotlin Version**: 1.9.20
- **Architecture**: MVVM with Repository pattern
- **Networking**: Retrofit 2.9.0 + OkHttp 4.12.0
- **UI**: Material Design 3 + ViewBinding
- **Coroutines**: For asynchronous operations

## Screenshots Description
The app features:
- **Splash Screen**: Blue gradient with app logo
- **Login Screen**: Card-based form with gradient background
- **Register Screen**: Multi-field form with validation
- **Dashboard**: Modern card grid with statistics
- **Navigation Drawer**: User profile and menu items

This is a production-ready foundation that can be extended with additional features as needed!