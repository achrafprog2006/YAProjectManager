package com.ensaa.YAProjectManager.controller;

import com.ensaa.YAProjectManager.entity.UserStory;
import com.ensaa.YAProjectManager.service.UserStoryService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
public class UserStoryController {

    private final UserStoryService service;

    @GetMapping("/epics/{epicId}/userstories")
    public List<UserStory> findByEpic(@PathVariable Long epicId) {
        return service.findByEpic(epicId);
    }

    @PostMapping("/epics/{epicId}/userstories")
    public UserStory create(@PathVariable Long epicId, @Valid @RequestBody UserStory data) {
        return service.create(epicId, data);
    }

    @GetMapping("/userstories/{id}")
    public UserStory findById(@PathVariable Long id) {
        return service.findById(id);
    }

    @DeleteMapping("/userstories/{id}")
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }

}
