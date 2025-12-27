package com.examly.springapp.repository;

import java.util.List;
import org.springframework.stereotype.Repository;
import com.examly.springapp.model.Module;

@Repository
public interface ModuleRepo {
    Module save(Module module);
    Module findById(int id);
    List<Module> getAll();
    void deleteById(int id);
    boolean existsById(int id);
}
