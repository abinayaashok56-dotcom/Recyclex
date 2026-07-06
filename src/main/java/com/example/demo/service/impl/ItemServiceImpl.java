package com.example.demo.service.impl;

import com.example.demo.entity.RecyclableItem;
import com.example.demo.exception.ResourceNotFoundException;
import com.example.demo.repository.RecyclableItemRepository;
import com.example.demo.service.ItemService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class ItemServiceImpl implements ItemService {

    private final RecyclableItemRepository itemRepository;

    @Override
    public RecyclableItem updateWeight(Long id, Double weightKg) {
        RecyclableItem item = itemRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Item not found: " + id));
        item.setWeightKg(weightKg);
        return itemRepository.save(item);
    }
}
