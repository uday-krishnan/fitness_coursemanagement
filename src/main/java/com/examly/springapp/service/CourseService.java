package com.examly.springapp.service;

import java.util.List;
import com.examly.springapp.model.Course;

public interface CourseService {
    Course saveCourse(Course course);
    Course getCourseById(int id);
    List<Course> getAllCourses();
    boolean deleteCourseById(int id);
    List<Course> getCoursesByInstructor(int instructorId);
    List<Course> getCoursesByLevel(String level);
}