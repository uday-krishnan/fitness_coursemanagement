package com.examly.springapp.service;

import java.util.List;
import org.springframework.stereotype.Service;
import com.examly.springapp.model.Enrollment;
import com.examly.springapp.repository.EnrollmentRepo;

@Service
public class EnrollmentServiceImpl implements EnrollmentService {

    private EnrollmentRepo enrollmentRepo;

    public EnrollmentServiceImpl(EnrollmentRepo enrollmentRepo) {
        this.enrollmentRepo = enrollmentRepo;
    }

    @Override
    public Enrollment saveEnrollment(Enrollment enrollment) {
        return enrollmentRepo.save(enrollment);
    }

    @Override
    public Enrollment getEnrollmentById(int id) {
        return enrollmentRepo.findById(id);
    }

    @Override
    public List<Enrollment> getAllEnrollments() {
        return enrollmentRepo.getAll();
    }

    @Override
    public boolean deleteEnrollmentById(int id) {
        Enrollment enrollment = enrollmentRepo.findById(id);
        if (enrollment != null) {
            enrollmentRepo.deleteById(id);
            return true;
        }
        return false;
    }
}