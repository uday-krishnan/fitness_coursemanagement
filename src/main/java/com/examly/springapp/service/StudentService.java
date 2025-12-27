package com.examly.springapp.service;

import java.util.List;
import com.examly.springapp.model.Student;

public interface StudentService {
    Student saveStudent(Student student);
    Student getStudentById(int id);
    List<Student> getAllStudents();
    boolean deleteStudentById(int id);
    Student getStudentByEmail(String email);
}