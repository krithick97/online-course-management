# Online Course Management System

A Java-based course management system using JDBC and MySQL for managing courses, users, and enrollments.

## Features

- **User Management**: Registration and authentication for Students, Instructors, and Admins
- **Course Management**: Create, view, and manage courses with pricing and levels
- **Role-based Access**: Different features for Students, Instructors, and Admins
- **Database Integration**: MySQL database with JDBC connectivity

## Technology Stack

- Java 8+
- JDBC
- MySQL
- Console-based UI

## Setup Instructions

### Prerequisites
- Java 8 or higher
- MySQL Server
- MySQL JDBC Driver

### Database Setup
1. Install MySQL and create database:
```sql
mysql -u root -p < database/schema.sql
```

2. Update database credentials in `DatabaseConnection.java`:
```java
private static final String USERNAME = "your_username";
private static final String PASSWORD = "your_password";
```

### Running the Application
```bash
# Compile
javac -cp "mysql-connector-java.jar" src/com/course/**/*.java

# Run
java -cp ".:mysql-connector-java.jar" com.course.ui.CourseManagementApp
```

## Usage

1. **Register** as Student or Instructor
2. **Login** with credentials
3. **Students**: Browse and view courses
4. **Instructors**: Create and manage courses
5. **Admins**: Manage users and view all courses

## Sample Login Credentials

- **Instructor**: `john_instructor` / `password123`
- **Student**: `mike_student` / `password123`
- **Admin**: `admin_user` / `admin123`

## Project Structure

```
src/
├── com/course/
    ├── model/          # Data models
    ├── dao/            # Database access
    ├── service/        # Business logic
    ├── util/           # Utilities
    └── ui/             # User interface
database/
└── schema.sql          # Database schema
```

## Contributing

1. Fork the repository
2. Create feature branch
3. Commit changes
4. Push to branch
5. Create Pull Request

## License

MIT License