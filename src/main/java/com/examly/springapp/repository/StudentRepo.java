package com.examly.springapp.repository;

import java.util.List;
import org.springframework.stereotype.Repository;
import com.examly.springapp.model.Student;

@Repository
public interface StudentRepo {
    Student save(Student student);
    Student findById(int id);
    List<Student> getAll();
    void deleteById(int id);
    boolean existsById(int id);
    Student findByEmail(String email);
}
