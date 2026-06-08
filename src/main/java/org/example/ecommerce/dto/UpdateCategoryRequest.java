package org.example.ecommerce.dto;

public record UpdateCategoryRequest(
        String name,
        String icon,
        String description
) {

}
