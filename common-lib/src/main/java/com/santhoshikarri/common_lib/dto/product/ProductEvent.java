package com.santhoshikarri.common_lib.dto.product;

import java.io.Serializable;

public class ProductEvent implements Serializable {
    private ProductDTO productDTO;
    private ProductMethod method;

    public ProductEvent() {
    }

    public ProductEvent(ProductDTO productDTO, ProductMethod method) {
        this.productDTO = productDTO;
        this.method = method;
    }

    public ProductDTO getProductDTO() {
        return productDTO;
    }

    public void setProductDTO(ProductDTO productDTO) {
        this.productDTO = productDTO;
    }

    public ProductMethod getMethod() {
        return method;
    }

    public void setMethod(ProductMethod method) {
        this.method = method;
    }
}
