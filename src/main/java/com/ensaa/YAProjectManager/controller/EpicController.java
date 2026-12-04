package com.ensaa.YAProjectManager.controller;

import com.ensaa.YAProjectManager.entity.Epic;
import com.ensaa.YAProjectManager.service.EpicService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
public class EpicController {

    private final EpicService service;

    @GetMapping("/backlogs/{backlogId}/epics")
    public List<Epic> findByBacklog(@PathVariable Long backlogId) {
        return service.findByBacklog(backlogId);
    }

    @PostMapping("/backlogs/{backlogId}/epics")
    public Epic create(@PathVariable Long backlogId, @Valid @RequestBody Epic data) {
        return service.create(backlogId, data);
    }

    @GetMapping("/epics/{id}")
    public Epic findById(@PathVariable Long id) {
        return service.findById(id);
    }

}
