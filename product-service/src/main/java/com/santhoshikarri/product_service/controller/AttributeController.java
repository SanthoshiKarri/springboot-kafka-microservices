package com.santhoshikarri.product_service.controller;

import lombok.RequiredArgsConstructor;
import com.santhoshikarri.common_lib.dto.ApiResponse;
import com.santhoshikarri.product_service.dto.attribute.UpdateAttributeRequestDto;
import com.santhoshikarri.product_service.entity.Attribute;
import com.santhoshikarri.product_service.service.AttributeService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/v1/attributes")
@RequiredArgsConstructor
public class AttributeController {


    private final AttributeService attributeService;

    // --- Attribute APIs ---

    /**
     * Add a new attribute
     */
    @PostMapping
    public ResponseEntity<ApiResponse<?>> createAttribute(
            @RequestBody UpdateAttributeRequestDto requestDto) {
        Attribute createdAttribute = attributeService.createAttribute(requestDto.getName(), requestDto.getDataType());
        return new ResponseEntity<>(new ApiResponse<>(createdAttribute, HttpStatus.CREATED.value()), HttpStatus.CREATED);
    }

    /**
     * Update existing attribute
     */
    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<?>> updateAttribute(
            @PathVariable Long id,
            @RequestBody UpdateAttributeRequestDto requestDto) {
        Attribute updatedAttribute = attributeService.updateAttribute(id, requestDto.getName(), requestDto.getDataType());
        return new ResponseEntity<>(new ApiResponse<>(updatedAttribute, HttpStatus.OK.value()), HttpStatus.OK);
    }

    /**
     * Delete attribute
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteAttribute(@PathVariable Long id) {
        attributeService.deleteAttribute(id);
        return ResponseEntity.noContent().build();
    }

    /**
     * Get all attributes
     */
    @GetMapping
    public ResponseEntity<ApiResponse<?>> getAllAttributes() {
        List<Attribute> attributes = attributeService.getAllAttributes();
        return new ResponseEntity<>(new ApiResponse<>(attributes, HttpStatus.OK.value()), HttpStatus.OK);
    }
}
