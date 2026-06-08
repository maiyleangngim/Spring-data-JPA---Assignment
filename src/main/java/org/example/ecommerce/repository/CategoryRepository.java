package org.example.ecommerce.repository;

import org.example.ecommerce.domain.Category;
import org.example.ecommerce.dto.CategoryResponse;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CategoryRepository extends JpaRepository<Category, Integer> {
    boolean existsByName(String name);

    List<Category> findAllCategoryByParentCategoryId(Integer id);
}
