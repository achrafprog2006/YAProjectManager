package com.ensaa.YAProjectManager.controller;

import com.ensaa.YAProjectManager.entity.Project;
import com.ensaa.YAProjectManager.service.ProjectService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
public class ProjectController {

    private final ProjectService service;

    @GetMapping("/projects")
    public List<Project> findAll() {
        return service.findAll();
    }

    @GetMapping("/projects/{id}")
    public Project findById(@PathVariable Long id) {
        return service.findById(id);
    }

    @PostMapping("/projects")
    public Project create(@Valid @RequestBody Project project) {
        return service.create(project);
    }

    @DeleteMapping("/projects/{id}")
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }
}
