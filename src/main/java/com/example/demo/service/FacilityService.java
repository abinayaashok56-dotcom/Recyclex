package com.example.demo.service;

import com.example.demo.entity.RecyclingFacility;

import java.util.List;

public interface FacilityService {
    List<RecyclingFacility> getAll();
    RecyclingFacility getById(Long id);
    RecyclingFacility create(RecyclingFacility facility);
}
