package com.huyhoang25.saas.controllers;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.huyhoang25.saas.common.PageResponse;
import com.huyhoang25.saas.request.CategoryRequest;
import com.huyhoang25.saas.response.CategoryResponse;
import com.huyhoang25.saas.service.CategoryService;

import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@RestController
@RequestMapping("/api/v1/categories")
@RequiredArgsConstructor
@Slf4j
@Tag(name = "Category", description = "Category API")
public class CategoryController {

    private final CategoryService service;

    @PostMapping
    public ResponseEntity<Void> createCategory(
            @Valid @RequestBody final CategoryRequest request) {
        this.service.create(request);
        return ResponseEntity.ok().build();
    }

    @GetMapping
    public ResponseEntity<PageResponse<CategoryResponse>> findAllCategories(
            @RequestParam(name = "page", defaultValue = "0") final int page,
            @RequestParam(name = "size", defaultValue = "10") final int size) {
        return ResponseEntity.ok(this.service.findAll(page, size));
    }

    @PutMapping("/{category-id}")
    public ResponseEntity<Void> updateCategory(
            @RequestBody @Valid final CategoryRequest request,
            @PathVariable("category-id") @NotNull(message = "Category ID cannot be null") final String id) {
        this.service.update(id, request);
        return ResponseEntity.ok().build();
    }

    @GetMapping("/{category-id}")
    public ResponseEntity<CategoryResponse> findCategoryById(
            @PathVariable("category-id") @NotNull(message = "Category ID cannot be null") final String id) {
        return ResponseEntity.ok(this.service.findById(id));
    }

    @DeleteMapping("/{category-id}")
    public ResponseEntity<Void> deleteCategory(
            @PathVariable("category-id") @NotNull(message = "Category ID cannot be null") final String id) {
        this.service.delete(id);
        return ResponseEntity.noContent().build();
    }
}
