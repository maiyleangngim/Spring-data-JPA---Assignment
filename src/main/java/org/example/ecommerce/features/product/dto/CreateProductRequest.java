package org.example.ecommerce.features.product.dto;

import jakarta.validation.constraints.*;
import org.example.ecommerce.features.category.dto.CategorySnippetResponse;

import java.math.BigDecimal;

public record CreateProductRequest(
        @NotBlank
        @Size(max = 255)
        String name,
        @Size(max = 500)
        String description,
        @Size(max = 255)
        String thumbnail,
        @NotNull(message = "Unit price is required")
        @Min(0)
        BigDecimal unitPrice,
        @NotNull(message = "Qty price is required")
        @Min(0)
        Integer qty,
        @NotNull(message = "Category Id is required")
        @Positive
        Integer categoryId
        ) {
}
