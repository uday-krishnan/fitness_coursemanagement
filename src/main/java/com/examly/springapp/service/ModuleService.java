package com.examly.springapp.service;

import java.util.List;
import com.examly.springapp.model.Module;

public interface ModuleService {
    Module saveModule(Module module);
    Module getModuleById(int id);
    List<Module> getAllModules();
    boolean deleteModuleById(int id);
}