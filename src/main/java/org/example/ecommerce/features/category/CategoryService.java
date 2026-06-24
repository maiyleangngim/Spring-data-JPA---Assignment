package org.example.ecommerce.features.category;

import org.example.ecommerce.features.category.dto.CategoryResponse;
import org.example.ecommerce.features.category.dto.CreateCategoryRequest;
import org.example.ecommerce.features.category.dto.RequestDto;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;


public interface CategoryService {
    CategoryResponse createNew(CreateCategoryRequest createCategoryRequest);

    Page<CategoryResponse> getAllCategory(int pageNumber, int pageSize);
    CategoryResponse getCategoryById(Integer id);

    CategoryResponse updateCategoryById(Integer id);

    void deleteCategoryById(Integer id);


    List<CategoryResponse> getSubCategoryByCategoryId(Integer id);

    void softDeleteCategory(Integer id);

    CategoryResponse updateCategory(Integer id, CreateCategoryRequest categoryReq);


    List<CategoryResponse> searchCategoryByName(String name);

    Page<CategoryResponse> findByCreteria(RequestDto requestDto, Pageable pageable);




}
