package com.course.ui;

import com.course.service.CourseService;
import com.course.model.*;
import java.math.BigDecimal;
import java.util.List;
import java.util.Scanner;

public class CourseManagementApp {
    private CourseService service;
    private Scanner scanner;
    private User currentUser;
    
    public CourseManagementApp() {
        this.service = new CourseService();
        this.scanner = new Scanner(System.in);
    }
    
    public void start() {
        System.out.println("=== Online Course Management System ===");
        
        while (true) {
            if (currentUser == null) {
                showLoginMenu();
            } else {
                showMainMenu();
            }
        }
    }
    
    private void showLoginMenu() {
        System.out.println("\n=== Login Menu ===");
        System.out.println("1. Login");
        System.out.println("2. Register");
        System.out.println("3. Exit");
        System.out.print("Enter your choice: ");
        
        int choice = scanner.nextInt();
        scanner.nextLine();
        
        switch (choice) {
            case 1:
                login();
                break;
            case 2:
                register();
                break;
            case 3:
                System.out.println("Thank you!");
                System.exit(0);
                break;
            default:
                System.out.println("Invalid choice.");
        }
    }
    
    private void login() {
        System.out.print("Username: ");
        String username = scanner.nextLine();
        System.out.print("Password: ");
        String password = scanner.nextLine();
        
        currentUser = service.login(username, password);
        if (currentUser != null) {
            System.out.println("Welcome, " + currentUser.getFirstName() + "!");
        } else {
            System.out.println("Invalid credentials.");
        }
    }
    
    private void register() {
        System.out.println("\n=== Registration ===");
        System.out.print("Username: ");
        String username = scanner.nextLine();
        System.out.print("Email: ");
        String email = scanner.nextLine();
        System.out.print("Password: ");
        String password = scanner.nextLine();
        System.out.print("First Name: ");
        String firstName = scanner.nextLine();
        System.out.print("Last Name: ");
        String lastName = scanner.nextLine();
        System.out.print("Role (Student/Instructor): ");
        String role = scanner.nextLine();
        System.out.print("Phone: ");
        String phone = scanner.nextLine();
        
        if (service.registerUser(username, email, password, firstName, lastName, role, phone)) {
            System.out.println("Registration successful!");
        } else {
            System.out.println("Registration failed.");
        }
    }
    
    private void showMainMenu() {
        System.out.println("\n=== Main Menu ===");
        System.out.println("1. View Courses");
        System.out.println("2. Create Course (Instructor only)");
        System.out.println("3. View Users");
        System.out.println("4. Logout");
        System.out.print("Enter your choice: ");
        
        int choice = scanner.nextInt();
        scanner.nextLine();
        
        switch (choice) {
            case 1:
                viewCourses();
                break;
            case 2:
                if ("Instructor".equals(currentUser.getRole())) {
                    createCourse();
                } else {
                    System.out.println("Only instructors can create courses.");
                }
                break;
            case 3:
                viewUsers();
                break;
            case 4:
                currentUser = null;
                break;
            default:
                System.out.println("Invalid choice.");
        }
    }
    
    private void viewCourses() {
        List<Course> courses = service.getAllCourses();
        System.out.println("\n=== Courses ===");
        for (Course course : courses) {
            System.out.printf("ID: %d | %s | Level: %s | Price: $%.2f%n",
                course.getCourseId(), course.getCourseTitle(), course.getLevel(), course.getPrice());
        }
    }
    
    private void createCourse() {
        System.out.println("\n=== Create Course ===");
        System.out.print("Title: ");
        String title = scanner.nextLine();
        System.out.print("Description: ");
        String description = scanner.nextLine();
        System.out.print("Category ID: ");
        int categoryId = scanner.nextInt();
        System.out.print("Price: ");
        BigDecimal price = scanner.nextBigDecimal();
        System.out.print("Duration (hours): ");
        int duration = scanner.nextInt();
        scanner.nextLine();
        System.out.print("Level: ");
        String level = scanner.nextLine();
        
        if (service.createCourse(title, description, currentUser.getUserId(), categoryId, price, duration, level)) {
            System.out.println("Course created successfully!");
        } else {
            System.out.println("Failed to create course.");
        }
    }
    
    private void viewUsers() {
        System.out.println("\n=== Instructors ===");
        List<User> instructors = service.getInstructors();
        for (User user : instructors) {
            System.out.println(user);
        }
        
        System.out.println("\n=== Students ===");
        List<User> students = service.getStudents();
        for (User user : students) {
            System.out.println(user);
        }
    }
    
    public static void main(String[] args) {
        new CourseManagementApp().start();
    }
}