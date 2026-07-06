package com.example.demo.controller;

import com.example.demo.entity.RecyclableItem;
import com.example.demo.service.ItemService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/items")
@RequiredArgsConstructor
public class ItemController {

    private final ItemService itemService;

    @PutMapping("/{id}/weight")
    @PreAuthorize("hasAnyRole('ADMIN','COLLECTION_AGENT','RECYCLING_COORDINATOR','FACILITY_MANAGER')")
    public ResponseEntity<RecyclableItem> updateWeight(
            @PathVariable Long id,
            @RequestBody Map<String, Double> body) {
        return ResponseEntity.ok(itemService.updateWeight(id, body.get("weightKg")));
    }
}
