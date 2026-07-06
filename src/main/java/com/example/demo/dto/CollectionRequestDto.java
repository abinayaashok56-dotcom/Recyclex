package com.example.demo.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

import java.util.List;

@Data
public class CollectionRequestDto {

    @NotBlank(message = "Address is required")
    private String address;

    private String wasteDescription;

    private List<ItemDto> items;

    @Data
    public static class ItemDto {
        @NotBlank(message = "Item type is required")
        private String itemType;
        private Double weightKg;
    }
}
