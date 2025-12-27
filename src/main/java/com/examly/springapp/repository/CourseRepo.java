package com.examly.springapp.repository;

import java.util.List;
import org.springframework.stereotype.Repository;
import com.examly.springapp.model.Course;

@Repository
public interface CourseRepo {
    Course save(Course course);
    Course findById(int id);
    List<Course> getAll();
    void deleteById(int id);
    boolean existsById(int id);
    List<Course> findByInstructorId(int instructorId);
    List<Course> findByLevel(String level);
}
