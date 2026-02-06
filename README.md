# LearnTrack - Student & Course Management System

A console-based Java application for managing students, courses, and enrollments, demonstrating core Java and OOP fundamentals.

## 📋 Project Overview

LearnTrack allows administrators to:
- ✅ Manage students (add, view, search, deactivate)
- ✅ Manage courses (add, view, activate/deactivate)
- ✅ Handle enrollments (enroll students, view enrollments, update status)

## 🎯 Learning Objectives

This project demonstrates:
- Core Java syntax and basics
- Object-Oriented Programming (encapsulation, inheritance, polymorphism)
- Collections (ArrayList)
- Exception handling
- Clean code practices and modular design

## 🏗️ Project Structure

```
LearnTrack/
├── src/
│   └── com/airtribe/learntrack/
│       ├── Main.java                    # Application entry point
│       ├── entity/                      # Domain models
│       │   ├── Person.java
│       │   ├── Student.java
│       │   ├── Course.java
│       │   └── Enrollment.java
│       ├── repository/                  # Data storage layer
│       │   ├── StudentRepository.java
│       │   ├── CourseRepository.java
│       │   └── EnrollmentRepository.java
│       ├── service/                     # Business logic
│       │   ├── StudentService.java
│       │   ├── CourseService.java
│       │   └── EnrollmentService.java
│       ├── exception/                   # Custom exceptions
│       │   ├── EntityNotFoundException.java
│       │   └── InvalidInputException.java
│       ├── util/                        # Utility classes
│       │   ├── IdGenerator.java
│       │   └── InputValidator.java
│       ├── constants/                   # Application constants
│       │   └── MenuOptions.java
│       └── enums/                       # Enumerations
│           └── EnrollmentStatus.java
└── docs/                                # Documentation
    ├── Setup_Instructions.md
    ├── JVM_Basics.md
    └── Design_Notes.md
```

## 🚀 How to Compile and Run

### Prerequisites
- JDK 8 or higher installed
- Terminal/Command Prompt access

### Compilation

**Windows:**
```cmd
cd D:\Airtribe\LearnTrack\src
javac com\airtribe\learntrack\Main.java
```

**Linux/Mac:**
```bash
cd /path/to/LearnTrack/src
javac com/airtribe/learntrack/Main.java
```

### Running

**Windows:**
```cmd
java com.airtribe.learntrack.Main
```

**Linux/Mac:**
```bash
java com.airtribe.learntrack.Main
```

### Using an IDE
1. Import the project into your IDE (IntelliJ IDEA, Eclipse, VS Code)
2. Locate `Main.java`
3. Right-click and select "Run"

## 📊 Class Diagram

```
┌─────────────────────────────────────────────────────────────────┐
│                         Person (Base)                           │
├─────────────────────────────────────────────────────────────────┤
│ - id: int                                                       │
│ - firstName: String                                             │
│ - lastName: String                                              │
│ - email: String                                                 │
├─────────────────────────────────────────────────────────────────┤
│ + getDisplayName(): String                                      │
└─────────────────────────────────────────────────────────────────┘
                              △
                              │ (inherits)
                              │
┌─────────────────────────────────────────────────────────────────┐
│                          Student                                │
├─────────────────────────────────────────────────────────────────┤
│ - batch: String                                                 │
│ - active: boolean                                               │
├─────────────────────────────────────────────────────────────────┤
│ + getDisplayName(): String (overridden)                         │
└─────────────────────────────────────────────────────────────────┘

┌─────────────────────────────────────────────────────────────────┐
│                          Course                                 │
├─────────────────────────────────────────────────────────────────┤
│ - id: int                                                       │
│ - courseName: String                                            │
│ - description: String                                           │
│ - durationInWeeks: int                                          │
│ - active: boolean                                               │
└─────────────────────────────────────────────────────────────────┘

┌─────────────────────────────────────────────────────────────────┐
│                        Enrollment                               │
├─────────────────────────────────────────────────────────────────┤
│ - id: int                                                       │
│ - studentId: int ────────────┐                                 │
│ - courseId: int ─────────┐   │                                 │
│ - enrollmentDate: LocalDate   │   │                             │
│ - status: EnrollmentStatus    │   │                             │
└───────────────────────────────┼───┼─────────────────────────────┘
                                │   │
                                │   └──> Student
                                └──────> Course

┌─────────────────────────────────────────────────────────────────┐
│              <<enumeration>> EnrollmentStatus                   │
├─────────────────────────────────────────────────────────────────┤
│ ACTIVE                                                          │
│ COMPLETED                                                       │
│ CANCELLED                                                       │
└─────────────────────────────────────────────────────────────────┘

┌─────────────────────────────────────────────────────────────────┐
│                   <<utility>> IdGenerator                       │
├─────────────────────────────────────────────────────────────────┤
│ - studentIdCounter: static int                                  │
│ - courseIdCounter: static int                                   │
│ - enrollmentIdCounter: static int                               │
├─────────────────────────────────────────────────────────────────┤
│ + getNextStudentId(): static int                                │
│ + getNextCourseId(): static int                                 │
│ + getNextEnrollmentId(): static int                             │
└─────────────────────────────────────────────────────────────────┘

Repository Layer:
StudentRepository ---manages---> ArrayList<Student>
CourseRepository ---manages---> ArrayList<Course>
EnrollmentRepository ---manages---> ArrayList<Enrollment>

Service Layer:
StudentService ---uses---> StudentRepository
CourseService ---uses---> CourseRepository
EnrollmentService ---uses---> StudentRepository, CourseRepository, EnrollmentRepository

UI Layer:
Main ---uses---> StudentService, CourseService, EnrollmentService
```

## ✨ Features Implemented

### Student Management
- Add new students with validation
- View all students
- Search student by ID
- Deactivate students (soft delete)

### Course Management
- Add new courses
- View all courses
- Toggle course active/inactive status

### Enrollment Management
- Enroll students in courses
- View enrollments for a specific student
- Update enrollment status (Active, Completed, Cancelled)

## 🛠️ Technical Highlights

### OOP Principles
- **Encapsulation**: Private fields with public getters/setters
- **Inheritance**: `Student extends Person`
- **Polymorphism**: Overridden `getDisplayName()` method
- **Constructor Overloading**: Multiple constructors in `Student` class

### Design Patterns
- **Repository Pattern**: Separation of data access logic
- **Service Layer Pattern**: Business logic isolated from UI
- **Utility Pattern**: Static helper classes for common tasks

### Exception Handling
- Custom exceptions for clear error messages
- Try-catch blocks for robust error handling
- Graceful handling of invalid input

## 📚 Documentation

- **[Setup Instructions](docs/Setup_Instructions.md)**: JDK installation and compilation guide
- **[JVM Basics](docs/JVM_Basics.md)**: Understanding JDK, JRE, JVM, and bytecode
- **[Design Notes](docs/Design_Notes.md)**: Architectural decisions and design rationale

## 🎓 Key Concepts Demonstrated

1. **Packages**: Organized code structure
2. **Classes and Objects**: Entity models
3. **Constructors**: Default and parameterized
4. **Static Members**: ID generation
5. **Collections**: ArrayList for dynamic data
6. **Exception Handling**: Custom exceptions
7. **Input Validation**: Data integrity
8. **Menu-Driven UI**: Console-based interaction

## 👥 Team Responsibilities

| Member | Module(s) |
|--------|-----------|
| Member 1 | Entities, constructors, inheritance, encapsulation |
| Member 2 | Services, business logic, menu flows |
| Member 3 | Utilities, exceptions, documentation |

## 🔮 Future Enhancements

- File-based persistence (save/load data)
- Database integration
- More advanced search and filtering
- Reporting features
- Authentication and authorization

## 📝 License

This is an educational project for Airtribe cohort training.

---


