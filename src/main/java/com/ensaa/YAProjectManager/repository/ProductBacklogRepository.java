package com.ensaa.YAProjectManager.repository;

import com.ensaa.YAProjectManager.entity.ProductBacklog;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface ProductBacklogRepository extends JpaRepository<ProductBacklog, Long> {

    Optional<ProductBacklog> findByProjectId(Long projectId);
}
