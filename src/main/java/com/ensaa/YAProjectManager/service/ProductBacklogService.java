package com.ensaa.YAProjectManager.service;

import com.ensaa.YAProjectManager.entity.ProductBacklog;
import com.ensaa.YAProjectManager.repository.ProductBacklogRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
@RequiredArgsConstructor
public class ProductBacklogService {

    private final ProductBacklogRepository backlogs;

    public ProductBacklog findById(Long id) {
        return backlogs.findById(id).orElseThrow(() -> new NotFound("ProductBacklog", id));
    }

    public ProductBacklog findByProject(Long projectId) {
        return backlogs.findByProjectId(projectId)
                .orElseThrow(() -> new NotFound("ProductBacklog du project", projectId));
    }

}
