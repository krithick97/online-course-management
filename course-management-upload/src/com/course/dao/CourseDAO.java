package com.course.dao;

import com.course.model.Course;
import com.course.util.DatabaseConnection;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class CourseDAO {
    
    public boolean createCourse(Course course) {
        String sql = "INSERT INTO courses (course_title, description, instructor_id, category_id, price, duration_hours, level, status) VALUES (?, ?, ?, ?, ?, ?, ?, ?)";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setString(1, course.getCourseTitle());
            stmt.setString(2, course.getDescription());
            stmt.setInt(3, course.getInstructorId());
            stmt.setInt(4, course.getCategoryId());
            stmt.setBigDecimal(5, course.getPrice());
            stmt.setInt(6, course.getDurationHours());
            stmt.setString(7, course.getLevel());
            stmt.setString(8, course.getStatus());
            
            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Error creating course: " + e.getMessage());
            return false;
        }
    }
    
    public List<Course> getAllCourses() {
        List<Course> courses = new ArrayList<>();
        String sql = "SELECT * FROM courses ORDER BY course_title";
        
        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            
            while (rs.next()) {
                Course course = new Course();
                course.setCourseId(rs.getInt("course_id"));
                course.setCourseTitle(rs.getString("course_title"));
                course.setDescription(rs.getString("description"));
                course.setInstructorId(rs.getInt("instructor_id"));
                course.setCategoryId(rs.getInt("category_id"));
                course.setPrice(rs.getBigDecimal("price"));
                course.setDurationHours(rs.getInt("duration_hours"));
                course.setLevel(rs.getString("level"));
                course.setStatus(rs.getString("status"));
                courses.add(course);
            }
        } catch (SQLException e) {
            System.err.println("Error retrieving courses: " + e.getMessage());
        }
        return courses;
    }
    
    public List<Course> getPublishedCourses() {
        List<Course> courses = new ArrayList<>();
        String sql = "SELECT * FROM courses WHERE status = 'Published' ORDER BY course_title";
        
        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            
            while (rs.next()) {
                Course course = new Course();
                course.setCourseId(rs.getInt("course_id"));
                course.setCourseTitle(rs.getString("course_title"));
                course.setDescription(rs.getString("description"));
                course.setInstructorId(rs.getInt("instructor_id"));
                course.setCategoryId(rs.getInt("category_id"));
                course.setPrice(rs.getBigDecimal("price"));
                course.setDurationHours(rs.getInt("duration_hours"));
                course.setLevel(rs.getString("level"));
                course.setStatus(rs.getString("status"));
                courses.add(course);
            }
        } catch (SQLException e) {
            System.err.println("Error retrieving published courses: " + e.getMessage());
        }
        return courses;
    }
}