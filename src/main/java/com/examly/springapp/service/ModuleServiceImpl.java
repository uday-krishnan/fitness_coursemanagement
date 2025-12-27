package com.examly.springapp.service;

import java.util.List;
import org.springframework.stereotype.Service;
import com.examly.springapp.model.Module;
import com.examly.springapp.repository.ModuleRepo;

@Service
public class ModuleServiceImpl implements ModuleService {

    private ModuleRepo moduleRepo;

    public ModuleServiceImpl(ModuleRepo moduleRepo) {
        this.moduleRepo = moduleRepo;
    }

    @Override
    public Module saveModule(Module module) {
        return moduleRepo.save(module);
    }

    @Override
    public Module getModuleById(int id) {
        return moduleRepo.findById(id);
    }

    @Override
    public List<Module> getAllModules() {
        return moduleRepo.getAll();
    }

    @Override
    public boolean deleteModuleById(int id) {
        Module module = moduleRepo.findById(id);
        if (module != null) {
            moduleRepo.deleteById(id);
            return true;
        }
        return false;
    }
}