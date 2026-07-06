package com.example.demo.service.impl;

import com.example.demo.entity.CollectionStatus;
import com.example.demo.entity.ItemStatus;
import com.example.demo.repository.CollectionRequestRepository;
import com.example.demo.repository.RecyclableItemRepository;
import com.example.demo.repository.RecyclingFacilityRepository;
import com.example.demo.repository.SystemUserRepository;
import com.example.demo.service.AdminService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class AdminServiceImpl implements AdminService {

    private final SystemUserRepository userRepository;
    private final CollectionRequestRepository collectionRequestRepository;
    private final RecyclingFacilityRepository facilityRepository;
    private final RecyclableItemRepository itemRepository;

    @Override
    public Map<String, Object> getStats() {
        Map<String, Object> stats = new HashMap<>();
        stats.put("totalUsers", userRepository.count());
        stats.put("totalFacilities", facilityRepository.count());
        stats.put("totalCollectionRequests", collectionRequestRepository.count());
        stats.put("pendingRequests", collectionRequestRepository.countByStatus(CollectionStatus.PENDING));
        stats.put("approvedRequests", collectionRequestRepository.countByStatus(CollectionStatus.APPROVED));
        stats.put("totalItems", itemRepository.count());
        stats.put("processedItems", itemRepository.countByStatus(ItemStatus.PROCESSED));
        return stats;
    }
}
