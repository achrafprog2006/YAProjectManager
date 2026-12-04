package com.ensaa.YAProjectManager.repository;

import com.ensaa.YAProjectManager.entity.UserStory;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface UserStoryRepository extends JpaRepository<UserStory, Long> {

    List<UserStory> findByEpic_Id(Long epicId);
}
