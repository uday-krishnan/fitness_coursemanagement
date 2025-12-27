package com.examly.springapp.service;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.examly.springapp.model.Instructor;

@Service
public interface InstructorService {

    Instructor saveInstructor(Instructor instructor);

    Instructor getInstructorById(int id);

    List<Instructor> getAllInstructors();

    boolean deleteInstructorById(int id);

    Page<Instructor> getInstructorsPaginated(Pageable pageable);
    
    List<Instructor> getInstructorsBySpecialization(String specialization);
}

