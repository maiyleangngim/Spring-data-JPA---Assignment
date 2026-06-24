package org.example.ecommerce.controller;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.example.ecommerce.dto.CategoryResponse;
import org.example.ecommerce.dto.CreateCategoryRequest;
import org.example.ecommerce.dto.RequestDto;
import org.example.ecommerce.service.CategoryService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/v1/categories")
@RequiredArgsConstructor
public class CategoryController {
    private final CategoryService categoryService;

    @ResponseStatus(HttpStatus.CREATED)
    @PostMapping
    public CategoryResponse createNew(@Valid @RequestBody CreateCategoryRequest createCategoryRequest){
        return categoryService.createNew(createCategoryRequest);
    }

    @GetMapping
    public Page<CategoryResponse> getAllCategory(
            @RequestParam(required = false, defaultValue = "0") int pageNumber,
            @RequestParam(required = false, defaultValue = "20") int pageSize
    ){
        return categoryService.getAllCategory(pageNumber, pageSize);
    }

    @GetMapping("/{id}")
    public CategoryResponse getCategoryById(@PathVariable Integer id){
        return categoryService.getCategoryById(id);
    }

    @ResponseStatus(HttpStatus.NO_CONTENT)
    @DeleteMapping("/{id}")
    public void deletedCategoryById(@PathVariable Integer id){
        categoryService.deleteCategoryById(id);
    }

    @GetMapping("/{id}/subcategories")
    public List<CategoryResponse> getSubcategoryByCategoryId(@PathVariable Integer id){
        return categoryService.getSubCategoryByCategoryId(id);

    }

    @PutMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void softDeleteCategory(@PathVariable Integer id){
        categoryService.softDeleteCategory(id);
    }

    @PatchMapping("/{id}")
    public CategoryResponse updateCategory(
            @PathVariable Integer id,
            @RequestBody CreateCategoryRequest createCategoryRequest){
        return categoryService.updateCategory(id, createCategoryRequest);
    }


    @GetMapping("/search")
    public List<CategoryResponse> searchByName(@RequestParam String name){
        return categoryService.searchCategoryByName(name);
    }

    @PostMapping("/search")
    public Page<CategoryResponse> searchCategories(
            @RequestBody RequestDto requestDto,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "5") int size
       ){
        Pageable pageable = PageRequest.of(page, size);
        return categoryService.findByCreteria(requestDto, pageable);
    };


}