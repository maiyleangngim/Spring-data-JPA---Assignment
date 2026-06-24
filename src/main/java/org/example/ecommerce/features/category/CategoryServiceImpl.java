package org.example.ecommerce.service.impl;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.example.ecommerce.domain.Category;
import org.example.ecommerce.dto.CategoryResponse;
import org.example.ecommerce.dto.CreateCategoryRequest;
import org.example.ecommerce.dto.RequestDto;
import org.example.ecommerce.mapper.CategoryMapper;
import org.example.ecommerce.repository.CategoryRepository;
import org.example.ecommerce.repository.CategoryRepositoryImpl;
import org.example.ecommerce.service.CategoryService;
import org.example.ecommerce.specification.FilterSpecification;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import java.util.List;
import java.util.stream.Collectors;

@Service
@Slf4j  // for log
@RequiredArgsConstructor // for constructor inject auto
public class CategoryServiceImpl implements CategoryService {
    private final CategoryRepository categoryRepository;
    private final CategoryMapper categoryMapper;
    private final List<Category> category;

    // specification advanced
    private final FilterSpecification<Category> categoryFilterSpecification;

    // @RequiredArgsConstructor this annotation (shortcut for code injection dependency)
//    inject dependency
//    public CategoryServiceImpl(CategoryRepository categoryRepository){
//        this.categoryRepository = categoryRepository;
//    }

    @Override
    public CategoryResponse createNew(CreateCategoryRequest createCategoryRequest) {
        log.info("createNew {}", createCategoryRequest);

        // validate category name before we can create new product
        boolean isExisting = categoryRepository.existsByName(createCategoryRequest.name());
        if(isExisting)
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "Category has already been used"
            );

        Category parentCategory =  null;

        // validate parent category
        if(createCategoryRequest.parentCategoryId() != null){
            parentCategory =  categoryRepository.findById(createCategoryRequest.parentCategoryId())
                    .orElseThrow(() -> new ResponseStatusException(
                            HttpStatus.NOT_FOUND,
                            "Parent category has not been found"
                    ));
        }

        Category category = categoryMapper.mapCreateCategoryRequestToCategory(createCategoryRequest);

        category.setIsDeleted(false);
        category.setParentCategory(parentCategory);


        // insert if primary key is null
        // update if primary key has value
        category = categoryRepository.save(category);

        return categoryMapper.mapCategoryToCategoryResponse(category);
    }

    @Override
    public Page<CategoryResponse> getAllCategory(int pageNumber, int pageSize) {
        Pageable pageable = PageRequest.of(pageNumber, pageSize);

        Page<Category> categoryResponsePage = categoryRepository.findAll(pageable);
        return categoryResponsePage.map(categoryMapper::mapCategoryToCategoryResponse);
    }


    @Override
    public CategoryResponse getCategoryById(Integer id) {
        Category category = categoryRepository.findById(id)
                .orElseThrow(()-> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Category code not found"
                ));
        return categoryMapper.mapCategoryToCategoryResponse(category);
    }

    @Override
    public CategoryResponse updateCategoryById(Integer id) {
        return null;
    }

    @Override
    public void deleteCategoryById(Integer id) {
        Category category = categoryRepository.findById(id)
                .orElseThrow(()-> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Category code not found"
                ));
        categoryRepository.delete(category);
    }

    @Override
    public List<CategoryResponse> getSubCategoryByCategoryId(Integer id) {
        Category category = categoryRepository.findById(id)
                .orElseThrow(()-> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Category code not found"
                ));
        return categoryRepository.findAllCategoryByParentCategoryId(category.getId())
                .stream()
                .map(categoryMapper::mapCategoryToCategoryResponse)
                .toList();

    }

    @Override
    public void softDeleteCategory(Integer id) {
        Category category = categoryRepository.findById(id)
                .orElseThrow(()-> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Category code not found"
                ));
        category.setIsDeleted(true);
        categoryRepository.save(category);
    }

    @Override
    public CategoryResponse updateCategory(Integer id, CreateCategoryRequest categoryReq) {
        Category category = categoryRepository.findById(id)
                .orElseThrow(()-> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Category code not found"
                ));
        category.setName(categoryReq.name());
        category.setDescription(categoryReq.description());
        category.setIcon(categoryReq.icon());
        Category updatedCategory = categoryRepository.save(category);

        return categoryMapper.mapCategoryToCategoryResponse(updatedCategory);
    }

    @Override
    public List<CategoryResponse> searchCategoryByName(String name) {
        List<Category> categoriesSearchByName = categoryRepository.findCategoriesByName(name);
        return categoriesSearchByName.stream().map(categoryMapper::mapCategoryToCategoryResponse).collect(Collectors.toList());
    }

    // specification
    @Override
    public Page<CategoryResponse> findByCreteria(RequestDto requestDto
            , Pageable pageable) {
        Specification<Category> searchSpecification = categoryFilterSpecification
                .getSearchSpecification(requestDto.getSearchRequestDto()
                        ,requestDto.getGlobalOperator());
        return categoryRepository
                .findAll(searchSpecification, pageable)
                .map(categoryMapper::mapCategoryToCategoryResponse);
    }
}



