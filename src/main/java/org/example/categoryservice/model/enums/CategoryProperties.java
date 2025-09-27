package org.example.categoryservice.model.enums;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@Getter
public enum CategoryProperties {
    CATEGORY_ID("id"),
    CATEGORY_NAME("name");
    private final String fieldName;
}
