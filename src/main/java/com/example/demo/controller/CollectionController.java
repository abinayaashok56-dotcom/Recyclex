package com.example.demo.controller;

import com.example.demo.dto.CollectionRequestDto;
import com.example.demo.entity.CollectionRequest;
import com.example.demo.entity.SystemUser;
import com.example.demo.service.CollectionRequestService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/collections")
@RequiredArgsConstructor
public class CollectionController {

    private final CollectionRequestService collectionRequestService;

    @PostMapping("/{userId}")
    @PreAuthorize("hasRole('CONTRIBUTOR') or hasRole('ADMIN')")
    public ResponseEntity<CollectionRequest> create(
            @PathVariable Long userId,
            @Valid @RequestBody CollectionRequestDto dto) {
        return ResponseEntity.ok(collectionRequestService.create(userId, dto));
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN','FACILITY_MANAGER','RECYCLING_COORDINATOR','COLLECTION_AGENT','CONTRIBUTOR')")
    public ResponseEntity<CollectionRequest> getById(@PathVariable Long id) {
        return ResponseEntity.ok(collectionRequestService.getById(id));
    }

    @PutMapping("/{id}/assign")
    @PreAuthorize("hasRole('ADMIN') or hasRole('FACILITY_MANAGER')")
    public ResponseEntity<CollectionRequest> assignAgent(
            @PathVariable Long id,
            @RequestParam Long agentId) {
        return ResponseEntity.ok(collectionRequestService.assignAgent(id, agentId));
    }

    @GetMapping("/my")
    @PreAuthorize("hasRole('CONTRIBUTOR')")
    public ResponseEntity<List<CollectionRequest>> getMyRequests(
            @AuthenticationPrincipal SystemUser user) {
        return ResponseEntity.ok(collectionRequestService.getMyRequests(user));
    }

    @GetMapping("/agent")
    @PreAuthorize("hasRole('COLLECTION_AGENT')")
    public ResponseEntity<List<CollectionRequest>> getAgentRequests(
            @AuthenticationPrincipal SystemUser user) {
        return ResponseEntity.ok(collectionRequestService.getAgentRequests(user));
    }

    @PutMapping("/user/{userId}/waste")
    @PreAuthorize("hasRole('CONTRIBUTOR') or hasRole('ADMIN')")
    public ResponseEntity<CollectionRequest> updateWaste(
            @PathVariable Long userId,
            @RequestBody Map<String, String> body) {
        return ResponseEntity.ok(collectionRequestService.updateWasteDescription(userId, body.get("wasteDescription")));
    }

    @PutMapping("/{id}/collect")
    @PreAuthorize("hasRole('COLLECTION_AGENT')")
    public ResponseEntity<CollectionRequest> markCollected(@PathVariable Long id) {
        return ResponseEntity.ok(collectionRequestService.markCollected(id));
    }

    @PostMapping("/agent/{agentId}/request-inspection")
    @PreAuthorize("hasRole('COLLECTION_AGENT')")
    public ResponseEntity<CollectionRequest> requestInspection(
            @PathVariable Long agentId,
            @RequestParam Long requestId) {
        return ResponseEntity.ok(collectionRequestService.requestInspection(agentId, requestId));
    }

    @PutMapping("/{id}/approve")
    @PreAuthorize("hasRole('RECYCLING_COORDINATOR') or hasRole('ADMIN')")
    public ResponseEntity<CollectionRequest> approve(@PathVariable Long id) {
        return ResponseEntity.ok(collectionRequestService.approve(id));
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        collectionRequestService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
