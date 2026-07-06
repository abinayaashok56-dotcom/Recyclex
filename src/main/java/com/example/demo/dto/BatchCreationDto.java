package com.example.demo.dto;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.util.List;

@Data
public class BatchCreationDto {

    @NotNull(message = "Facility ID is required")
    private Long facilityId;

    @NotEmpty(message = "Item IDs are required")
    private List<Long> itemIds;
}
