package com.akps.demo.mapper;

import com.akps.demo.model.Category;
import com.akps.demo.request.CategoryRequest;
import com.akps.demo.response.*;


public class CategoryMapper {

	 // Entity -> Response DTO
    public static CategoryResponse toResponse(Category category) {

        if (category == null) {
            return null;
        }

        return CategoryResponse.builder()
                .id(category.getId())
                .name(category.getName())
                .description(category.getDescription())
                .build();
    }

    // Request DTO -> Entity
    public static Category toEntity(CategoryRequest request) {

        if (request == null) {
            return null;
        }

        return Category.builder()
                .name(request.getName())
                .description(request.getDescription())
                .build();
    }
}
