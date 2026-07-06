package com.example.demo.repository;

import com.example.demo.entity.RecyclingFacility;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RecyclingFacilityRepository extends JpaRepository<RecyclingFacility, Long> {
}
