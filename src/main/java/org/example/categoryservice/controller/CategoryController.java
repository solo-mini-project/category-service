package org.example.categoryservice.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.example.categoryservice.model.dto.request.CategoryRequest;
import org.example.categoryservice.model.dto.response.ApiResponse;
import org.example.categoryservice.model.dto.response.ApiResponseWithPagination;
import org.example.categoryservice.model.dto.response.BaseResponse;
import org.example.categoryservice.model.dto.response.CategoryResponse;
import org.example.categoryservice.model.enums.CategoryProperties;
import org.example.categoryservice.service.CategoryService;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;
@Tag(name = "Category")
@RestController
@RequiredArgsConstructor
@SecurityRequirement(name = "bearerAuth")
@RequestMapping("/api/v1/categories")
public class CategoryController extends BaseResponse {
    private final CategoryService categoryService;
    @Operation(summary = "Get all categories")
    @GetMapping
    public ResponseEntity<ApiResponse<ApiResponseWithPagination<CategoryResponse>>> getAllCategories(@RequestParam(defaultValue = "1") Integer page, @RequestParam(defaultValue = "10") Integer size, @RequestParam CategoryProperties properties, @RequestParam Sort.Direction direction) {
        return responseEntity(true, "All Categories retrieved successfully.", HttpStatus.OK, categoryService.getAllCategories(page,size,properties, direction));
    }
    @Operation(summary = "Get category by id")
    @GetMapping("{category-id}")
    public ResponseEntity<ApiResponse<CategoryResponse>> getCategoryById(@PathVariable("category-id") UUID id) {
        return responseEntity(true, "Category by id retrieved successfully.", HttpStatus.OK, categoryService.getCategoryById(id));
    }
    @Operation(summary = "Create a new category")
    @PostMapping
    public ResponseEntity<ApiResponse<CategoryResponse>> createCategory(@RequestBody CategoryRequest categoryRequest) {
        return responseEntity(true, "Category created successfully.", HttpStatus.OK, categoryService.createCategory(categoryRequest));
    }
    @Operation(summary = "Update category by id")
    @PutMapping("{category-id}")
    public ResponseEntity<ApiResponse<CategoryResponse>> updateCategoryById(@PathVariable("category-id") UUID id,@RequestBody CategoryRequest categoryRequest) {
        return responseEntity(true, "Category created successfully.", HttpStatus.OK, categoryService.updateCategoryById(id,categoryRequest));
    }

    @Operation(summary = "Delete category by id")
    @DeleteMapping("{category-id}")
    public ResponseEntity<ApiResponse<CategoryResponse>> deleteCategoryById(@PathVariable("category-id") UUID id) {
        categoryService.deleteCategoryById(id);
        return responseEntity(true, "Category by id deleted successfully.", HttpStatus.OK);
    }
}
