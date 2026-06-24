package org.example.ecommerce.features.category;

import org.example.ecommerce.features.category.dto.CategoryResponse;
import org.example.ecommerce.features.category.dto.CreateCategoryRequest;
import org.mapstruct.Mapper;


@Mapper(componentModel = "spring")
public interface CategoryMapper {
    Category mapCreateCategoryRequestToCategory(CreateCategoryRequest createCategoryRequest);

    CategoryResponse mapCategoryToCategoryResponse(Category category);

}


