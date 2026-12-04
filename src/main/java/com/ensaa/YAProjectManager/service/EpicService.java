package com.ensaa.YAProjectManager.service;

import com.ensaa.YAProjectManager.entity.Epic;
import com.ensaa.YAProjectManager.repository.EpicRepository;
import com.ensaa.YAProjectManager.repository.UserStoryRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
@RequiredArgsConstructor
public class EpicService {

    private final EpicRepository epics;
    private final UserStoryRepository stories;
    private final ProductBacklogService backlogService;

    public List<Epic> findByBacklog(Long backlogId) {
        backlogService.findById(backlogId);
        return epics.findByProductBacklogId(backlogId);
    }

    public Epic findById(Long id) {
        return epics.findById(id).orElseThrow(() -> new NotFound("Epic", id));
    }

    public Epic create(Long backlogId, Epic data) {
        return epics.save(new Epic(null, data.getTitre(), data.getDescription(), false,
                backlogService.findById(backlogId)));
    }


}