package com.examly.springapp.service;

import java.util.List;
import org.springframework.stereotype.Service;
import com.examly.springapp.model.Student;
import com.examly.springapp.repository.StudentRepo;

@Service
public class StudentServiceImpl implements StudentService {

    private StudentRepo studentRepo;

    public StudentServiceImpl(StudentRepo studentRepo) {
        this.studentRepo = studentRepo;
    }

    @Override
    public Student saveStudent(Student student) {
        return studentRepo.save(student);
    }

    @Override
    public Student getStudentById(int id) {
        return studentRepo.findById(id);
    }

    @Override
    public List<Student> getAllStudents() {
        return studentRepo.getAll();
    }

    @Override
    public boolean deleteStudentById(int id) {
        Student student = studentRepo.findById(id);
        if (student != null) {
            studentRepo.deleteById(id);
            return true;
        }
        return false;
    }
    
    @Override
    public Student getStudentByEmail(String email) {
        return studentRepo.findByEmail(email);
    }
}