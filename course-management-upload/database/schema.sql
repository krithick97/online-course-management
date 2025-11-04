CREATE DATABASE IF NOT EXISTS course_management;
USE course_management;

CREATE TABLE users (
    user_id INT PRIMARY KEY AUTO_INCREMENT,
    username VARCHAR(50) UNIQUE NOT NULL,
    email VARCHAR(100) UNIQUE NOT NULL,
    password VARCHAR(255) NOT NULL,
    first_name VARCHAR(50) NOT NULL,
    last_name VARCHAR(50) NOT NULL,
    role ENUM('Student', 'Instructor', 'Admin') NOT NULL,
    phone VARCHAR(15),
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE categories (
    category_id INT PRIMARY KEY AUTO_INCREMENT,
    category_name VARCHAR(100) NOT NULL,
    description TEXT
);

CREATE TABLE courses (
    course_id INT PRIMARY KEY AUTO_INCREMENT,
    course_title VARCHAR(200) NOT NULL,
    description TEXT,
    instructor_id INT NOT NULL,
    category_id INT NOT NULL,
    price DECIMAL(10,2) NOT NULL DEFAULT 0.00,
    duration_hours INT NOT NULL,
    level ENUM('Beginner', 'Intermediate', 'Advanced') NOT NULL,
    status ENUM('Draft', 'Published', 'Archived') DEFAULT 'Draft',
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (instructor_id) REFERENCES users(user_id),
    FOREIGN KEY (category_id) REFERENCES categories(category_id)
);

CREATE TABLE enrollments (
    enrollment_id INT PRIMARY KEY AUTO_INCREMENT,
    student_id INT NOT NULL,
    course_id INT NOT NULL,
    enrollment_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    completion_date TIMESTAMP NULL,
    progress DECIMAL(5,2) DEFAULT 0.00,
    status ENUM('Active', 'Completed', 'Dropped') DEFAULT 'Active',
    FOREIGN KEY (student_id) REFERENCES users(user_id),
    FOREIGN KEY (course_id) REFERENCES courses(course_id),
    UNIQUE KEY unique_enrollment (student_id, course_id)
);

INSERT INTO categories (category_name, description) VALUES
('Programming', 'Software development and programming languages'),
('Data Science', 'Data analysis, machine learning, and statistics'),
('Web Development', 'Frontend and backend web technologies');

INSERT INTO users (username, email, password, first_name, last_name, role, phone) VALUES
('john_instructor', 'john@example.com', 'password123', 'John', 'Smith', 'Instructor', '555-0101'),
('mike_student', 'mike@example.com', 'password123', 'Mike', 'Brown', 'Student', '555-0103'),
('admin_user', 'admin@example.com', 'admin123', 'Admin', 'User', 'Admin', '555-0100');

INSERT INTO courses (course_title, description, instructor_id, category_id, price, duration_hours, level, status) VALUES
('Java Programming Fundamentals', 'Learn Java programming from basics to advanced concepts', 1, 1, 99.99, 40, 'Beginner', 'Published'),
('Web Development with HTML/CSS/JS', 'Complete web development course covering frontend technologies', 1, 3, 79.99, 35, 'Beginner', 'Published');