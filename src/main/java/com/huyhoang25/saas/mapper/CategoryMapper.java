package com.huyhoang25.saas.mapper;

import org.springframework.stereotype.Component;

import com.huyhoang25.saas.entity.Category;
import com.huyhoang25.saas.request.CategoryRequest;
import com.huyhoang25.saas.response.CategoryResponse;

@Component
public class CategoryMapper {

    public Category toEntity(final CategoryRequest request) {
        return Category.builder()
                .name(request.getName())
                .description(request.getDescription())
                .deleted(false)
                .build();
    }

    public CategoryResponse toResponse(final Category entity) {
        return CategoryResponse.builder()
                .id(entity.getId())
                .name(entity.getName())
                .description(entity.getDescription())
                .build();
    }
}
