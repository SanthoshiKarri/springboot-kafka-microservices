package com.santhoshikarri.common_lib.dto.product;

import java.io.Serializable;

public class ProductDTO implements Serializable {
    private Long productId;
    private Long variantId;
    private Integer stockQuantity;

    public ProductDTO() {
    }

    public ProductDTO(Long productId, Long variantId, Integer stockQuantity) {
        this.productId = productId;
        this.variantId = variantId;
        this.stockQuantity = stockQuantity;
    }

    public Long getProductId() {
        return productId;
    }

    public void setProductId(Long productId) {
        this.productId = productId;
    }

    public Long getVariantId() {
        return variantId;
    }

    public void setVariantId(Long variantId) {
        this.variantId = variantId;
    }

    public Integer getStockQuantity() {
        return stockQuantity;
    }

    public void setStockQuantity(Integer stockQuantity) {
        this.stockQuantity = stockQuantity;
    }
}
