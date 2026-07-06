package com.example.demo.controller;

import com.example.demo.entity.RecyclingFacility;
import com.example.demo.service.FacilityService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/facilities")
@RequiredArgsConstructor
public class FacilityController {

    private final FacilityService facilityService;

    @GetMapping
    @PreAuthorize("hasAnyRole('ADMIN','FACILITY_MANAGER','RECYCLING_COORDINATOR','COLLECTION_AGENT','CONTRIBUTOR')")
    public ResponseEntity<List<RecyclingFacility>> getAll() {
        return ResponseEntity.ok(facilityService.getAll());
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN','FACILITY_MANAGER','RECYCLING_COORDINATOR','COLLECTION_AGENT','CONTRIBUTOR')")
    public ResponseEntity<RecyclingFacility> getById(@PathVariable Long id) {
        return ResponseEntity.ok(facilityService.getById(id));
    }

    @PostMapping
    @PreAuthorize("hasRole('ADMIN') or hasRole('FACILITY_MANAGER')")
    public ResponseEntity<RecyclingFacility> create(@RequestBody RecyclingFacility facility) {
        return ResponseEntity.ok(facilityService.create(facility));
    }
}
