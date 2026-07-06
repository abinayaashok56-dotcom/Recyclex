package com.example.demo.service.impl;

import com.example.demo.dto.CollectionRequestDto;
import com.example.demo.entity.*;
import com.example.demo.exception.BusinessValidationException;
import com.example.demo.exception.ResourceNotFoundException;
import com.example.demo.repository.CollectionRequestRepository;
import com.example.demo.repository.SystemUserRepository;
import com.example.demo.service.CollectionRequestService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class CollectionRequestServiceImpl implements CollectionRequestService {

    private final CollectionRequestRepository collectionRequestRepository;
    private final SystemUserRepository userRepository;

    @Override
    @Transactional
    public CollectionRequest create(Long userId, CollectionRequestDto dto) {
        SystemUser contributor = userRepository.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("User not found: " + userId));

        CollectionRequest request = CollectionRequest.builder()
                .contributor(contributor)
                .address(dto.getAddress())
                .wasteDescription(dto.getWasteDescription())
                .status(CollectionStatus.PENDING)
                .build();

        if (dto.getItems() != null) {
            List<RecyclableItem> items = new ArrayList<>();
            for (CollectionRequestDto.ItemDto itemDto : dto.getItems()) {
                RecyclableItem item = RecyclableItem.builder()
                        .itemType(itemDto.getItemType())
                        .weightKg(itemDto.getWeightKg())
                        .collectionRequest(request)
                        .build();
                items.add(item);
            }
            request.setItems(items);
        }

        return collectionRequestRepository.save(request);
    }

    @Override
    public CollectionRequest getById(Long id) {
        return collectionRequestRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Collection request not found: " + id));
    }

    @Override
    @Transactional
    public CollectionRequest assignAgent(Long requestId, Long agentId) {
        CollectionRequest request = getById(requestId);
        SystemUser agent = userRepository.findById(agentId)
                .orElseThrow(() -> new ResourceNotFoundException("Agent not found: " + agentId));
        if (agent.getRole() != Role.COLLECTION_AGENT) {
            throw new BusinessValidationException("User is not a collection agent");
        }
        request.setAgent(agent);
        request.setStatus(CollectionStatus.ASSIGNED);
        return collectionRequestRepository.save(request);
    }

    @Override
    public List<CollectionRequest> getMyRequests(SystemUser user) {
        return collectionRequestRepository.findByContributorId(user.getId());
    }

    @Override
    public List<CollectionRequest> getAgentRequests(SystemUser agent) {
        return collectionRequestRepository.findByAgentId(agent.getId());
    }

    @Override
    @Transactional
    public CollectionRequest updateWasteDescription(Long userId, String description) {
        List<CollectionRequest> requests = collectionRequestRepository.findByContributorId(userId);
        if (requests.isEmpty()) {
            throw new ResourceNotFoundException("No collection requests found for user: " + userId);
        }
        CollectionRequest request = requests.get(requests.size() - 1);
        request.setWasteDescription(description);
        return collectionRequestRepository.save(request);
    }

    @Override
    @Transactional
    public CollectionRequest markCollected(Long id) {
        CollectionRequest request = getById(id);
        if (request.getStatus() != CollectionStatus.ASSIGNED) {
            throw new BusinessValidationException("Request must be in ASSIGNED status to mark as collected");
        }
        request.setStatus(CollectionStatus.COLLECTED);
        request.setCollectedAt(LocalDateTime.now());
        return collectionRequestRepository.save(request);
    }

    @Override
    @Transactional
    public CollectionRequest requestInspection(Long agentId, Long requestId) {
        CollectionRequest request = getById(requestId);
        if (!request.getAgent().getId().equals(agentId)) {
            throw new BusinessValidationException("Agent is not assigned to this request");
        }
        request.setInspectionRequested(true);
        request.setStatus(CollectionStatus.INSPECTION_REQUESTED);
        return collectionRequestRepository.save(request);
    }

    @Override
    @Transactional
    public CollectionRequest approve(Long id) {
        CollectionRequest request = getById(id);
        request.setApproved(true);
        request.setStatus(CollectionStatus.APPROVED);
        return collectionRequestRepository.save(request);
    }

    @Override
    public void delete(Long id) {
        CollectionRequest request = getById(id);
        collectionRequestRepository.delete(request);
    }
}
