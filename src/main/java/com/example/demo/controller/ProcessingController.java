package com.example.demo.controller;

import com.example.demo.dto.BatchCreationDto;
import com.example.demo.entity.ProcessingBatch;
import com.example.demo.entity.RecyclableItem;
import com.example.demo.entity.SystemUser;
import com.example.demo.service.ProcessingService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/processing")
@RequiredArgsConstructor
public class ProcessingController {

    private final ProcessingService processingService;

    @PostMapping("/batch")
    @PreAuthorize("hasRole('RECYCLING_COORDINATOR') or hasRole('ADMIN')")
    public ResponseEntity<ProcessingBatch> createBatch(
            @Valid @RequestBody BatchCreationDto dto,
            @AuthenticationPrincipal SystemUser coordinator) {
        return ResponseEntity.ok(processingService.createBatch(dto, coordinator));
    }

    @PutMapping("/batch/{id}/complete")
    @PreAuthorize("hasRole('RECYCLING_COORDINATOR') or hasRole('ADMIN')")
    public ResponseEntity<ProcessingBatch> completeBatch(@PathVariable Long id) {
        return ResponseEntity.ok(processingService.completeBatch(id));
    }

    @GetMapping("/batches")
    @PreAuthorize("hasAnyRole('ADMIN','RECYCLING_COORDINATOR','FACILITY_MANAGER')")
    public ResponseEntity<List<ProcessingBatch>> getAllBatches() {
        return ResponseEntity.ok(processingService.getAllBatches());
    }

    @GetMapping("/available-items")
    @PreAuthorize("hasAnyRole('ADMIN','RECYCLING_COORDINATOR','FACILITY_MANAGER')")
    public ResponseEntity<List<RecyclableItem>> getAvailableItems() {
        return ResponseEntity.ok(processingService.getAvailableItems());
    }

    @GetMapping("/all-items")
    @PreAuthorize("hasAnyRole('ADMIN','RECYCLING_COORDINATOR','FACILITY_MANAGER')")
    public ResponseEntity<List<RecyclableItem>> getAllItems() {
        return ResponseEntity.ok(processingService.getAllItems());
    }
}
