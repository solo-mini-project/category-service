package org.example.categoryservice.model.entity;

import jakarta.persistence.*;
import lombok.*;
import org.example.categoryservice.model.dto.response.AppUserResponse;
import org.example.categoryservice.model.dto.response.CategoryResponse;

import java.util.UUID;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Table(name = "categories")
@Entity
public class Category {
    @Id
    @GeneratedValue
    @Column(name = "category_id")
    private UUID id;
    private String name;
    private String description;
    private String userId;

    public CategoryResponse toResponse(AppUserResponse user) {
        return CategoryResponse.builder()
                .categoryId(id)
                .name(name)
                .description(description)
                .userResponse(user)
                .build();
    }
}
