package org.example.ecommerce.repository;

import org.example.ecommerce.domain.Category;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface CategoryRepository extends JpaRepository<Category, Integer>, JpaSpecificationExecutor<Category> {
    boolean existsByName(String name);

    List<Category> findAllCategoryByParentCategoryId(Integer id);

    @Query("""
    SELECT c from Category c WHERE LOWER(c.name) = ?1""")
    List<Category> findCategoriesByName(String name);


}
