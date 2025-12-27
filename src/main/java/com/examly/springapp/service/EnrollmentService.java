package com.examly.springapp.service;

import java.util.List;
import com.examly.springapp.model.Enrollment;

public interface EnrollmentService {
    Enrollment saveEnrollment(Enrollment enrollment);
    Enrollment getEnrollmentById(int id);
    List<Enrollment> getAllEnrollments();
    boolean deleteEnrollmentById(int id);
}