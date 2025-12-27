package com.examly.springapp.repository;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import com.examly.springapp.model.Instructor;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.TypedQuery;

@Repository
@Transactional
public class InstructorRepo {
    @PersistenceContext
    private EntityManager em;
    
    public Instructor save(Instructor inst){
        if(em.find(Instructor.class,inst.getId())==null){
            em.persist(inst);
            return inst;
        }
        else return em.merge(inst);
    }

    public Instructor findById(int id){
        return em.find(Instructor.class,id);
    }
    
    public List<Instructor> getAll(){
        return em.createQuery("Select i from Instructor i",Instructor.class).getResultList();
    }
    
    public void deleteById(int id){
        Instructor einst=em.find(Instructor.class,id);
        if(einst!=null){
            em.remove(einst);
        }
    }
    
    public boolean existsById(int id){
        Long count=em.createQuery("Select COUNT(i) from Instructor i where i.id=id",Long.class).setParameter("id",id).getSingleResult();
        return count>0;
    }
    
    public Page<Instructor> findAllPaginated(Pageable pageable) {
        TypedQuery<Instructor> query = em.createQuery("SELECT i FROM Instructor i", Instructor.class);
        query.setFirstResult((int) pageable.getOffset());
        query.setMaxResults(pageable.getPageSize());
        List<Instructor> instructors = query.getResultList();
        
        Long total = em.createQuery("SELECT COUNT(i) FROM Instructor i", Long.class).getSingleResult();
        
        return new PageImpl<>(instructors, pageable, total);
    }
    
    public List<Instructor> findBySpecialization(String specialization) {
        return em.createQuery("SELECT i FROM Instructor i WHERE i.specialization = :specialization", Instructor.class)
                .setParameter("specialization", specialization)
                .getResultList();
    }
}
