package com.examly.springapp.controller;
import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.examly.springapp.model.Instructor;
import com.examly.springapp.service.InstructorService;

@RestController
@RequestMapping("/api/instructors")
public class InstructorController {
    private InstructorService instructorService;
    
    public InstructorController(InstructorService service){
        this.instructorService=service;
    }
    
    @PostMapping
    public ResponseEntity<Instructor> createInstructor(
            @RequestBody(required = false) Instructor instructor) {

        if (instructor == null) {
            return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
        }
        Instructor saved = instructorService.saveInstructor(instructor);
        return new ResponseEntity<>(saved, HttpStatus.CREATED);
    }
    
    @GetMapping
    public ResponseEntity<List<Instructor>> getAllInstructors() {

        List<Instructor> instructors = instructorService.getAllInstructors();
        if (instructors == null || instructors.isEmpty()) {
            return ResponseEntity.noContent().build();
        }
        return new ResponseEntity<>(instructors, HttpStatus.OK);
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<Instructor> getInstructorById(@PathVariable int id) {
        Instructor instructor = instructorService.getInstructorById(id);
        if (instructor == null) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        return new ResponseEntity<>(instructor, HttpStatus.OK);
    }
    
    @PutMapping("/{id}")
    public ResponseEntity<Instructor> updateInstructor(
            @PathVariable int id,
            @RequestBody(required = false) Instructor instructor) {

        if (instructor == null) {
            return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
        }

        Instructor existing = instructorService.getInstructorById(id);
        if (existing == null) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }

        instructor.setId(id);
        Instructor updated = instructorService.saveInstructor(instructor);
        return new ResponseEntity<>(updated, HttpStatus.OK);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteInstructor(@PathVariable int id) {

        boolean deleted = instructorService.deleteInstructorById(id);

        if (!deleted) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }

        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }
    
    @GetMapping("/page/{pageNumber}/{pageSize}")
    public ResponseEntity<Page<Instructor>> getInstructorsPaginated(
            @PathVariable int pageNumber, 
            @PathVariable int pageSize) {
        
        Pageable pageable = PageRequest.of(pageNumber, pageSize);
        Page<Instructor> instructorsPage = instructorService.getInstructorsPaginated(pageable);
        return new ResponseEntity<>(instructorsPage, HttpStatus.OK);
    }
    
    @GetMapping("/specialization/{specialization}")
    public ResponseEntity<String> getInstructorsBySpecialization(@PathVariable String specialization) {
        List<Instructor> instructors = instructorService.getInstructorsBySpecialization(specialization);
        if (instructors == null || instructors.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("No instructors found with specialization: " + specialization);
        }
        return new ResponseEntity(instructors, HttpStatus.OK);
    }
}
