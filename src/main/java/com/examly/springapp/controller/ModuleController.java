package com.examly.springapp.controller;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/modules")
public class ModuleController {
    
    @GetMapping("/{moduleId}")
    public String getModuleById(@PathVariable int moduleId) {
        return "module";
    }
}
