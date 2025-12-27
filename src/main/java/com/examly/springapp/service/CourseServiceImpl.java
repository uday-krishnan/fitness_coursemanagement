package com.examly.springapp.service;

import java.util.List;
import org.springframework.stereotype.Service;
import com.examly.springapp.model.Course;
import com.examly.springapp.repository.CourseRepoImpl;

@Service
public class CourseServiceImpl implements CourseService {

    private CourseRepoImpl courseRepo;

    public CourseServiceImpl(CourseRepoImpl courseRepo) {
        this.courseRepo = courseRepo;
    }

    @Override
    public Course saveCourse(Course course) {
        return courseRepo.save(course);
    }

    @Override
    public Course getCourseById(int id) {
        return courseRepo.findById(id);
    }

    @Override
    public List<Course> getAllCourses() {
        return courseRepo.getAll();
    }

    @Override
    public boolean deleteCourseById(int id) {
        Course course = courseRepo.findById(id);
        if (course != null) {
            courseRepo.deleteById(id);
            return true;
        }
        return false;
    }
    
    @Override
    public List<Course> getCoursesByInstructor(int instructorId) {
        return courseRepo.findByInstructorId(instructorId);
    }
    
    @Override
    public List<Course> getCoursesByLevel(String level) {
        return courseRepo.findByLevel(level);
    }
}