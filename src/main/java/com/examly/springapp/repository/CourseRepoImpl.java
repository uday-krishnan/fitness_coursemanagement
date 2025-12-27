package com.examly.springapp.repository;

import java.util.List;
import org.springframework.stereotype.Repository;
import com.examly.springapp.model.Course;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import org.springframework.transaction.annotation.Transactional;

@Repository
@Transactional
public class CourseRepoImpl implements CourseRepo {
    
    @PersistenceContext
    private EntityManager em;
    
    @Override
    public Course save(Course course) {
        if (em.find(Course.class, course.getId()) == null) {
            em.persist(course);
            return course;
        } else {
            return em.merge(course);
        }
    }
    
    @Override
    public Course findById(int id) {
        return em.find(Course.class, id);
    }
    
    @Override
    public List<Course> getAll() {
        return em.createQuery("SELECT c FROM Course c", Course.class).getResultList();
    }
    
    @Override
    public void deleteById(int id) {
        Course course = em.find(Course.class, id);
        if (course != null) {
            em.remove(course);
        }
    }
    
    @Override
    public boolean existsById(int id) {
        Long count = em.createQuery("SELECT COUNT(c) FROM Course c WHERE c.id = :id", Long.class)
                      .setParameter("id", id).getSingleResult();
        return count > 0;
    }
    
    @Override
    public List<Course> findByInstructorId(int instructorId) {
        return em.createQuery("SELECT c FROM Course c WHERE c.instructor.id = :instructorId", Course.class)
                .setParameter("instructorId", instructorId)
                .getResultList();
    }
    
    @Override
    public List<Course> findByLevel(String level) {
        return em.createQuery("SELECT c FROM Course c WHERE c.level = :level", Course.class)
                .setParameter("level", level)
                .getResultList();
    }
}