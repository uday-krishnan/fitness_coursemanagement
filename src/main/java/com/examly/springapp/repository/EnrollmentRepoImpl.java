package com.examly.springapp.repository;

import java.util.List;
import org.springframework.stereotype.Repository;
import com.examly.springapp.model.Enrollment;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import org.springframework.transaction.annotation.Transactional;

@Repository
@Transactional
public class EnrollmentRepoImpl implements EnrollmentRepo {
    
    @PersistenceContext
    private EntityManager em;
    
    @Override
    public Enrollment save(Enrollment enrollment) {
        if (em.find(Enrollment.class, enrollment.getId()) == null) {
            em.persist(enrollment);
            return enrollment;
        } else {
            return em.merge(enrollment);
        }
    }
    
    @Override
    public Enrollment findById(int id) {
        return em.find(Enrollment.class, id);
    }
    
    @Override
    public List<Enrollment> getAll() {
        return em.createQuery("SELECT e FROM Enrollment e", Enrollment.class).getResultList();
    }
    
    @Override
    public void deleteById(int id) {
        Enrollment enrollment = em.find(Enrollment.class, id);
        if (enrollment != null) {
            em.remove(enrollment);
        }
    }
    
    @Override
    public boolean existsById(int id) {
        Long count = em.createQuery("SELECT COUNT(e) FROM Enrollment e WHERE e.id = :id", Long.class)
                      .setParameter("id", id).getSingleResult();
        return count > 0;
    }
}