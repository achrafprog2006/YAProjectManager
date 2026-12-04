package com.ensaa.YAProjectManager.repository;

import com.ensaa.YAProjectManager.entity.Epic;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface EpicRepository extends JpaRepository<Epic, Long> {

    List<Epic> findByProductBacklogId(Long productBacklogId);

    Optional<Epic> findByProductBacklogIdAndIsDefaultTrue(Long productBacklogId);
}
