package org.example.ecommerce.mapper;

import org.example.ecommerce.domain.Category;
import org.example.ecommerce.dto.CategoryResponse;
import org.example.ecommerce.dto.CreateCategoryRequest;
import org.mapstruct.Mapper;


@Mapper(componentModel = "spring")
public interface CategoryMapper {
    Category mapCreateCategoryRequestToCategory(CreateCategoryRequest createCategoryRequest);

    CategoryResponse mapCategoryToCategoryResponse(Category category);



}


