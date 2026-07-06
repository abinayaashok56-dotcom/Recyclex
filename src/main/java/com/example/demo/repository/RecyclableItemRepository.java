package com.example.demo.repository;

import com.example.demo.entity.ItemStatus;
import com.example.demo.entity.RecyclableItem;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface RecyclableItemRepository extends JpaRepository<RecyclableItem, Long> {
    List<RecyclableItem> findByStatus(ItemStatus status);
    long countByStatus(ItemStatus status);
}
