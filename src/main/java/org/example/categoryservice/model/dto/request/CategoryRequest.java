package org.example.categoryservice.model.dto.request;


import org.example.categoryservice.model.entity.Category;

public record CategoryRequest(
        String name,
        String description) {
    public Category toEntity(String userId) {
        return Category.builder()
                .name(name)
                .description(description)
                .userId(userId)
                .build();
    }
}
