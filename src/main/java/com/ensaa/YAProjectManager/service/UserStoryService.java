package com.ensaa.YAProjectManager.service;

import com.ensaa.YAProjectManager.entity.Epic;
import com.ensaa.YAProjectManager.entity.UserStory;
import com.ensaa.YAProjectManager.entity.enums.Statut;
import com.ensaa.YAProjectManager.repository.UserStoryRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDateTime;
import java.util.List;

@Service
@Transactional
@RequiredArgsConstructor
public class UserStoryService {

    private final UserStoryRepository stories;
    private final EpicService epicService;

    public List<UserStory> findByEpic(Long epicId) {
        epicService.findById(epicId);
        return stories.findByEpic_Id(epicId);
    }

    public UserStory findById(Long id) {
        return stories.findById(id).orElseThrow(() -> new NotFound("UserStory", id));
    }

    public UserStory create(Long epicId, UserStory data) {
        Statut statut = data.getStatut() == null ? Statut.TO_DO : data.getStatut();
        return stories.save(new UserStory(null, data.getTitre(), data.getDescription(),
                data.getPriorite(), statut, LocalDateTime.now(), epicService.findById(epicId)));
    }

    public void delete(Long id) {
        stories.delete(findById(id));
    }
}
