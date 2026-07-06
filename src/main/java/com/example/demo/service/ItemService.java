package com.example.demo.service;

import com.example.demo.entity.RecyclableItem;

public interface ItemService {
    RecyclableItem updateWeight(Long id, Double weightKg);
}
