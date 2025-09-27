package org.example.categoryservice.service.impl;

import lombok.RequiredArgsConstructor;
import org.example.categoryservice.client.UserClient;
import org.example.categoryservice.exception.NotFoundException;
import org.example.categoryservice.model.dto.request.CategoryRequest;
import org.example.categoryservice.model.dto.response.ApiResponseWithPagination;
import org.example.categoryservice.model.dto.response.AppUserResponse;
import org.example.categoryservice.model.dto.response.CategoryResponse;
import org.example.categoryservice.model.entity.Category;
import org.example.categoryservice.model.enums.CategoryProperties;
import org.example.categoryservice.repository.CategoryRepository;
import org.example.categoryservice.service.CategoryService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.UUID;

import static org.example.categoryservice.model.dto.response.ApiResponseWithPagination.itemsAndPaginationResponse;

@Service
@RequiredArgsConstructor
public class CategoryServiceImpl implements CategoryService {
    private final CategoryRepository categoryRepository;
    private final UserClient userClient;
    @Override
    public CategoryResponse getCategoryById(UUID id) {
        return getCategoryByCategoryId(id).toResponse(getCurrentUserProfile());
    }

    @Override
    public CategoryResponse createCategory(CategoryRequest categoryRequest) {
        AppUserResponse currentUserProfile = getCurrentUserProfile();
        return categoryRepository.save(categoryRequest.toEntity(currentUserProfile.getUserId())).toResponse(currentUserProfile);
    }

    @Override
    public CategoryResponse updateCategoryById(UUID id, CategoryRequest categoryRequest) {
        Category categoryByCategoryId = getCategoryByCategoryId(id);
        categoryByCategoryId.setName(categoryRequest.name());
        categoryByCategoryId.setDescription(categoryRequest.description());
        AppUserResponse currentUserProfile = getCurrentUserProfile();
        return categoryRepository.save(categoryByCategoryId).toResponse(currentUserProfile);
    }

    @Override
    public void deleteCategoryById(UUID id)
    {
        categoryRepository.delete(getCategoryByCategoryId(id));
    }

    @Override
    public ApiResponseWithPagination<CategoryResponse> getAllCategories(Integer page, Integer size, CategoryProperties properties, Sort.Direction direction) {
        AppUserResponse currentUserProfile = getCurrentUserProfile();
        Page<Category> pageOfCategory = categoryRepository
                .findAllByUserId(currentUserProfile.getUserId(),(PageRequest.of(page - 1, size, Sort.by(direction,properties.getFieldName()))));

        return itemsAndPaginationResponse(pageOfCategory.map(category -> category.toResponse(currentUserProfile)));
    }

    private Category getCategoryByCategoryId(UUID id){
        return categoryRepository.findById(id).orElseThrow(() -> new NotFoundException("Category with id `"+id+"` not found."));
    }
    private AppUserResponse getCurrentUserProfile() {
        AppUserResponse user = userClient.getCurrentUserProfile().getPayload();
        if (user == null) {
            throw new NotFoundException("Current user not found.");
        }
        return user;
    }
}
