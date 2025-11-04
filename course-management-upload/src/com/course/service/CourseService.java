package com.course.service;

import com.course.dao.*;
import com.course.model.*;
import java.math.BigDecimal;
import java.util.List;

public class CourseService {
    private UserDAO userDAO;
    private CourseDAO courseDAO;
    
    public CourseService() {
        this.userDAO = new UserDAO();
        this.courseDAO = new CourseDAO();
    }
    
    public boolean registerUser(String username, String email, String password, String firstName,
                               String lastName, String role, String phone) {
        User user = new User(username, email, password, firstName, lastName, role, phone);
        return userDAO.registerUser(user);
    }
    
    public User login(String username, String password) {
        return userDAO.authenticateUser(username, password);
    }
    
    public boolean createCourse(String title, String description, int instructorId, int categoryId,
                               BigDecimal price, int durationHours, String level) {
        Course course = new Course(title, description, instructorId, categoryId, price, durationHours, level);
        return courseDAO.createCourse(course);
    }
    
    public List<Course> getAllCourses() {
        return courseDAO.getAllCourses();
    }
    
    public List<Course> getAvailableCourses() {
        return courseDAO.getPublishedCourses();
    }
    
    public List<User> getInstructors() {
        return userDAO.getUsersByRole("Instructor");
    }
    
    public List<User> getStudents() {
        return userDAO.getUsersByRole("Student");
    }
}