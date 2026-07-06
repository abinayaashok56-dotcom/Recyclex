package com.example.demo.service;

import com.example.demo.dto.CollectionRequestDto;
import com.example.demo.entity.CollectionRequest;
import com.example.demo.entity.SystemUser;

import java.util.List;

public interface CollectionRequestService {
    CollectionRequest create(Long userId, CollectionRequestDto dto);
    CollectionRequest getById(Long id);
    CollectionRequest assignAgent(Long requestId, Long agentId);
    List<CollectionRequest> getMyRequests(SystemUser user);
    List<CollectionRequest> getAgentRequests(SystemUser agent);
    CollectionRequest updateWasteDescription(Long userId, String description);
    CollectionRequest markCollected(Long id);
    CollectionRequest requestInspection(Long agentId, Long requestId);
    CollectionRequest approve(Long id);
    void delete(Long id);
}
