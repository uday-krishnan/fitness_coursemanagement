package com.examly.springapp.service;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.examly.springapp.model.Instructor;
import com.examly.springapp.repository.InstructorRepo;

@Service
public class InstructorServiceImpl implements InstructorService {

    private InstructorRepo instructorRepo;

    public InstructorServiceImpl(InstructorRepo instructorRepo) {
        this.instructorRepo = instructorRepo;
    }

    @Override
    public Instructor saveInstructor(Instructor instructor) {
        return instructorRepo.save(instructor);
    }

    @Override
    public Instructor getInstructorById(int id) {
        return instructorRepo.findById(id);
    }

    @Override
    public List<Instructor> getAllInstructors() {
        return instructorRepo.getAll();
    }

    @Override
    public boolean deleteInstructorById(int id) {
        Instructor instructor = instructorRepo.findById(id);
        if (instructor != null) {
            instructorRepo.deleteById(id);
            return true;
        }
        return false;
    }

    @Override
    public Page<Instructor> getInstructorsPaginated(Pageable pageable) {
        return instructorRepo.findAllPaginated(pageable);
    }
    
    @Override
    public List<Instructor> getInstructorsBySpecialization(String specialization) {
        return instructorRepo.findBySpecialization(specialization);
    }
}

