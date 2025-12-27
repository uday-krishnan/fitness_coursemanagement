package com.examly.springapp.repository;

import java.util.List;
import org.springframework.stereotype.Repository;
import com.examly.springapp.model.Student;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import org.springframework.transaction.annotation.Transactional;

@Repository
@Transactional
public class StudentRepoImpl implements StudentRepo {
    
    @PersistenceContext
    private EntityManager em;
    
    @Override
    public Student save(Student student) {
        if (em.find(Student.class, student.getId()) == null) {
            em.persist(student);
            return student;
        } else {
            return em.merge(student);
        }
    }
    
    @Override
    public Student findById(int id) {
        return em.find(Student.class, id);
    }
    
    @Override
    public List<Student> getAll() {
        return em.createQuery("SELECT s FROM Student s", Student.class).getResultList();
    }
    
    @Override
    public void deleteById(int id) {
        Student student = em.find(Student.class, id);
        if (student != null) {
            em.remove(student);
        }
    }
    
    @Override
    public boolean existsById(int id) {
        Long count = em.createQuery("SELECT COUNT(s) FROM Student s WHERE s.id = :id", Long.class)
                      .setParameter("id", id).getSingleResult();
        return count > 0;
    }
    
    @Override
    public Student findByEmail(String email) {
        List<Student> students = em.createQuery("SELECT s FROM Student s WHERE s.email = :email", Student.class)
                .setParameter("email", email)
                .getResultList();
        return students.isEmpty() ? null : students.get(0);
    }
}