package com.ensaa.YAProjectManager.service;

import com.ensaa.YAProjectManager.entity.Epic;
import com.ensaa.YAProjectManager.entity.ProductBacklog;
import com.ensaa.YAProjectManager.entity.Project;
import com.ensaa.YAProjectManager.repository.EpicRepository;
import com.ensaa.YAProjectManager.repository.ProductBacklogRepository;
import com.ensaa.YAProjectManager.repository.ProjectRepository;
import com.ensaa.YAProjectManager.repository.UserStoryRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;

@Service
@Transactional
@RequiredArgsConstructor
public class ProjectService {

    private final ProjectRepository projects;
    private final ProductBacklogRepository backlogs;
    private final EpicRepository epics;
    private final UserStoryRepository stories;

    public List<Project> findAll() {
        return projects.findAll();
    }

    public Project findById(Long id) {
        return projects.findById(id).orElseThrow(() -> new NotFound("Project", id));
    }

    // un projet est créé avec son Product Backlog et un epic par défaut
    public Project create(Project data) {
        Project project = projects.save(
                new Project(null, data.getNom(), data.getDescription(), LocalDate.now()));
        ProductBacklog backlog = backlogs.save(new ProductBacklog(
                null, "Backlog - " + project.getNom(), null, LocalDate.now(), project));
        epics.save(new Epic(null, "Epic par défaut", "contient les userStory sans-Epic", true, backlog));
        return project;
    }

    public void delete(Long id) {
        Project project = findById(id);
        backlogs.findByProjectId(id).ifPresent(backlog -> {
            for (Epic epic : epics.findByProductBacklogId(backlog.getId())) {
                stories.deleteAll(stories.findByEpic_Id(epic.getId()));
                epics.delete(epic);
            }
            backlogs.delete(backlog);
        });
        projects.delete(project);
    }
}
