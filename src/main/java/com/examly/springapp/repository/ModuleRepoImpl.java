package com.examly.springapp.repository;

import java.util.List;
import org.springframework.stereotype.Repository;
import com.examly.springapp.model.Module;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import org.springframework.transaction.annotation.Transactional;

@Repository
@Transactional
public class ModuleRepoImpl implements ModuleRepo {
    
    @PersistenceContext
    private EntityManager em;
    
    @Override
    public Module save(Module module) {
        if (em.find(Module.class, module.getId()) == null) {
            em.persist(module);
            return module;
        } else {
            return em.merge(module);
        }
    }
    
    @Override
    public Module findById(int id) {
        return em.find(Module.class, id);
    }
    
    @Override
    public List<Module> getAll() {
        return em.createQuery("SELECT m FROM Module m", Module.class).getResultList();
    }
    
    @Override
    public void deleteById(int id) {
        Module module = em.find(Module.class, id);
        if (module != null) {
            em.remove(module);
        }
    }
    
    @Override
    public boolean existsById(int id) {
        Long count = em.createQuery("SELECT COUNT(m) FROM Module m WHERE m.id = :id", Long.class)
                      .setParameter("id", id).getSingleResult();
        return count > 0;
    }
}