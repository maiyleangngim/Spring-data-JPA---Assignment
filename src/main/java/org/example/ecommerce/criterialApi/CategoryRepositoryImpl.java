package org.example.ecommerce.criterialApi;

import jakarta.persistence.EntityManager;
import jakarta.persistence.criteria.*;
import lombok.RequiredArgsConstructor;
import org.example.ecommerce.features.category.Category;
import org.example.ecommerce.features.category.dto.CreateCategoryRequest;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
@RequiredArgsConstructor
public class CategoryRepositoryImpl {
    private final EntityManager entityManager;
    public List<Category> searchCategoriesDynamicRawCriteria(CreateCategoryRequest filter) {
        CriteriaBuilder cb = entityManager.getCriteriaBuilder();
        CriteriaQuery<Category> query = cb.createQuery(Category.class);
        Root<Category> category = query.from(Category.class);
        List<Predicate> predicates = new ArrayList<>();


        // Always exclude softly deleted categories from active searches
        predicates.add(cb.equal(category.get("isDeleted"), false));

        // 1. Dynamic Filter by Category Name (Partial, Case-Insensitive match)
        if (filter.name() != null && !filter.name().isBlank()) {
            predicates.add(cb.like(
                    cb.lower(category.get("name")),
                    "%" + filter.name().toLowerCase() + "%"
            ));
        }

        // 2. Dynamic Filter by Description (Partial, Case-Insensitive match)
        if (filter.description() != null && !filter.description().isBlank()) {
            predicates.add(cb.like(
                    cb.lower(category.get("description")),
                    "%" + filter.description().toLowerCase() + "%"
            ));
        }

        // 3. Dynamic Filter by Icon String (Exact match)
        if (filter.icon() != null && !filter.icon().isBlank()) {
            predicates.add(cb.equal(category.get("icon"), filter.icon()));
        }

        // 4. Dynamic Parent ID Filter via self-join
        if (filter.parentCategoryId() != null) {
            Join<Category, Category> parentJoin = category.join("parentCategory");
            predicates.add(cb.equal(parentJoin.get("id"), filter.parentCategoryId()));
        }

        // Apply predicates, group, and sort alphabetically by category name
        query.select(category)
                .where(cb.and(predicates.toArray(new Predicate[0])))
                .orderBy(cb.asc(category.get("name")));

        return entityManager.createQuery(query).getResultList();
    }




}