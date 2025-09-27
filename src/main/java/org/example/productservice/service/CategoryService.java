package org.example.productservice.service;

import org.example.productservice.model.dto.request.CategoryRequest;
import org.example.productservice.model.dto.response.ApiResponseWithPagination;
import org.example.productservice.model.dto.response.CategoryResponse;
import org.example.productservice.model.enums.CategoryProperties;
import org.springframework.data.domain.Sort;

import java.util.UUID;

public interface CategoryService {
    CategoryResponse getCategoryById(UUID id);

    CategoryResponse createCategory(CategoryRequest categoryRequest);

    CategoryResponse updateCategoryById(UUID id, CategoryRequest categoryRequest);

    void deleteCategoryById(UUID id);

    ApiResponseWithPagination<CategoryResponse> getAllCategories(Integer page, Integer size, CategoryProperties properties, Sort.Direction direction);
}
