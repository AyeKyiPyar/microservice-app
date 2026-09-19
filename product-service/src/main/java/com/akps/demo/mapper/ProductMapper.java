package com.akps.demo.mapper;

import com.akps.demo.dto.CategoryDTO;
import com.akps.demo.model.Product;
import com.akps.demo.request.ProductRequest;
import com.akps.demo.response.ProductResponse;

public class ProductMapper {

	 // Request → Entity
    public static Product toEntity(ProductRequest request) {
        return Product.builder()
                .name(request.getName())
                .description(request.getDescription())
                .price(request.getPrice())
                .quantity(request.getQuantity())
                .categoryId(request.getCategoryId())
                .build();
    }

    // Entity → Response
    public static ProductResponse toResponse(Product savedProduct, CategoryDTO categoryDTO) {
        return ProductResponse.builder()
                .id(savedProduct.getId())
                .name(savedProduct.getName())
                .description(savedProduct.getDescription())
                .price(savedProduct.getPrice())
                .quantity(savedProduct.getQuantity())
                .category(categoryDTO)
                .build();
    }

}
