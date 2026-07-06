package com.example.demo.service.impl;

import com.example.demo.dto.BatchCreationDto;
import com.example.demo.entity.*;
import com.example.demo.exception.BusinessValidationException;
import com.example.demo.exception.ResourceNotFoundException;
import com.example.demo.repository.ProcessingBatchRepository;
import com.example.demo.repository.RecyclableItemRepository;
import com.example.demo.repository.RecyclingFacilityRepository;
import com.example.demo.service.ProcessingService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ProcessingServiceImpl implements ProcessingService {

    private final ProcessingBatchRepository batchRepository;
    private final RecyclableItemRepository itemRepository;
    private final RecyclingFacilityRepository facilityRepository;

    @Override
    @Transactional
    public ProcessingBatch createBatch(BatchCreationDto dto, SystemUser coordinator) {
        RecyclingFacility facility = facilityRepository.findById(dto.getFacilityId())
                .orElseThrow(() -> new ResourceNotFoundException("Facility not found: " + dto.getFacilityId()));

        ProcessingBatch batch = ProcessingBatch.builder()
                .facility(facility)
                .coordinator(coordinator)
                .status(BatchStatus.IN_PROGRESS)
                .build();

        ProcessingBatch savedBatch = batchRepository.save(batch);

        List<RecyclableItem> items = itemRepository.findAllById(dto.getItemIds());
        if (items.isEmpty()) {
            throw new BusinessValidationException("No valid items found for the provided IDs");
        }

        items.forEach(item -> {
            if (item.getStatus() != ItemStatus.PENDING) {
                throw new BusinessValidationException("Item " + item.getId() + " is not available for processing");
            }
            item.setBatch(savedBatch);
            item.setStatus(ItemStatus.IN_BATCH);
        });

        itemRepository.saveAll(items);
        return savedBatch;
    }

    @Override
    @Transactional
    public ProcessingBatch completeBatch(Long batchId) {
        ProcessingBatch batch = batchRepository.findById(batchId)
                .orElseThrow(() -> new ResourceNotFoundException("Batch not found: " + batchId));
        if (batch.getStatus() == BatchStatus.COMPLETED) {
            throw new BusinessValidationException("Batch is already completed");
        }
        batch.setStatus(BatchStatus.COMPLETED);
        batch.setCompletedAt(LocalDateTime.now());

        if (batch.getItems() != null) {
            batch.getItems().forEach(item -> item.setStatus(ItemStatus.PROCESSED));
            itemRepository.saveAll(batch.getItems());
        }

        return batchRepository.save(batch);
    }

    @Override
    public List<ProcessingBatch> getAllBatches() {
        return batchRepository.findAll();
    }

    @Override
    public List<RecyclableItem> getAvailableItems() {
        return itemRepository.findByStatus(ItemStatus.PENDING);
    }

    @Override
    public List<RecyclableItem> getAllItems() {
        return itemRepository.findAll();
    }
}
