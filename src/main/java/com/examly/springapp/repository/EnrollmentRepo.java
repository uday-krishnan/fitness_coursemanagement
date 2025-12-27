package com.examly.springapp.repository;

import java.util.List;
import org.springframework.stereotype.Repository;
import com.examly.springapp.model.Enrollment;

@Repository
public interface EnrollmentRepo {
    Enrollment save(Enrollment enrollment);
    Enrollment findById(int id);
    List<Enrollment> getAll();
    void deleteById(int id);
    boolean existsById(int id);
}
