package com.ensaa.YAProjectManager.controller;

import com.ensaa.YAProjectManager.entity.ProductBacklog;
import com.ensaa.YAProjectManager.service.ProductBacklogService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
public class ProductBacklogController {

    private final ProductBacklogService service;

    @GetMapping("/projects/{projectId}/backlog")
    public ProductBacklog findByProject(@PathVariable Long projectId) {
        return service.findByProject(projectId);
    }

    @GetMapping("/backlogs/{id}")
    public ProductBacklog findById(@PathVariable Long id) {
        return service.findById(id);
    }

}
