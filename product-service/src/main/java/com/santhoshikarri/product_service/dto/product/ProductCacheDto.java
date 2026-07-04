package com.santhoshikarri.product_service.dto.product;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import com.santhoshikarri.product_service.dto.category.CategoryResponseDto;
import com.santhoshikarri.product_service.dto.product_variant.ProductVariantResponseDto;
import com.santhoshikarri.product_service.entity.Category;

import java.math.BigDecimal;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ProductCacheDto {
    private String id;
    private String name;
    private String description;
    private String imageUrl;
    private BigDecimal price;
    private int version;
    private List<ProductVariantResponseDto> variants;
    private Set<CategoryResponseDto> categories;
}
