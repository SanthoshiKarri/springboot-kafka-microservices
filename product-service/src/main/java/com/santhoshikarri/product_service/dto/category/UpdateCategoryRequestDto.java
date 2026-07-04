package com.santhoshikarri.product_service.dto.category;

import lombok.Data;

@Data
public class UpdateCategoryRequestDto {
    private String id;
    private String name;
    private String parentId; // Nullable when this is a root category
}