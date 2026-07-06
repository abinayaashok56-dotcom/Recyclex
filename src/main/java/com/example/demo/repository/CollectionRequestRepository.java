package com.example.demo.repository;

import com.example.demo.entity.CollectionRequest;
import com.example.demo.entity.CollectionStatus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CollectionRequestRepository extends JpaRepository<CollectionRequest, Long> {
    List<CollectionRequest> findByContributorId(Long contributorId);
    List<CollectionRequest> findByAgentId(Long agentId);
    List<CollectionRequest> findByStatus(CollectionStatus status);
    long countByStatus(CollectionStatus status);
}
