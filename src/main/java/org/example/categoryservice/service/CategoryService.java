package org.example.categoryservice.service;

import org.example.categoryservice.model.dto.request.CategoryRequest;
import org.example.categoryservice.model.dto.response.ApiResponseWithPagination;
import org.example.categoryservice.model.dto.response.CategoryResponse;
import org.example.categoryservice.model.enums.CategoryProperties;
import org.springframework.data.domain.Sort;

import java.util.UUID;

public interface CategoryService {
    CategoryResponse getCategoryById(UUID id);

    CategoryResponse createCategory(CategoryRequest categoryRequest);

    CategoryResponse updateCategoryById(UUID id, CategoryRequest categoryRequest);

    void deleteCategoryById(UUID id);

    ApiResponseWithPagination<CategoryResponse> getAllCategories(Integer page, Integer size, CategoryProperties properties, Sort.Direction direction);
}
