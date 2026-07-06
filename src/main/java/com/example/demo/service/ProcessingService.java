package com.example.demo.service;

import com.example.demo.dto.BatchCreationDto;
import com.example.demo.entity.ProcessingBatch;
import com.example.demo.entity.RecyclableItem;
import com.example.demo.entity.SystemUser;

import java.util.List;

public interface ProcessingService {
    ProcessingBatch createBatch(BatchCreationDto dto, SystemUser coordinator);
    ProcessingBatch completeBatch(Long batchId);
    List<ProcessingBatch> getAllBatches();
    List<RecyclableItem> getAvailableItems();
    List<RecyclableItem> getAllItems();
}
