package com.example.demo.service.impl;

import com.example.demo.entity.RecyclingFacility;
import com.example.demo.exception.ResourceNotFoundException;
import com.example.demo.repository.RecyclingFacilityRepository;
import com.example.demo.service.FacilityService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class FacilityServiceImpl implements FacilityService {

    private final RecyclingFacilityRepository facilityRepository;

    @Override
    public List<RecyclingFacility> getAll() {
        return facilityRepository.findAll();
    }

    @Override
    public RecyclingFacility getById(Long id) {
        return facilityRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Facility not found: " + id));
    }

    @Override
    public RecyclingFacility create(RecyclingFacility facility) {
        return facilityRepository.save(facility);
    }
}
