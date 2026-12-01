package com.example.user_management_system.specification;

import com.example.user_management_system.entity.Product;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Predicate;
import jakarta.persistence.criteria.Root;
import org.springframework.data.jpa.domain.Specification;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

public class ProductSpecification implements Specification<Product> {

    private final String keyword;
    private final BigDecimal minPrice;
    private final BigDecimal maxPrice;
    private final Long categoryId;
    private final Product.Status status;

    public ProductSpecification(String keyword, BigDecimal minPrice, BigDecimal maxPrice, Long categoryId, Product.Status status) {
        this.keyword = keyword;
        this.minPrice = minPrice;
        this.maxPrice = maxPrice;
        this.categoryId = categoryId;
        this.status = status;
    }

    @Override
    public Predicate toPredicate(Root<Product> root, CriteriaQuery<?> query, CriteriaBuilder criteriaBuilder) {
        List<Predicate> predicates = new ArrayList<>();

        if (keyword != null && !keyword.isBlank()) {
            String pattern = "%" + keyword + "%";
            predicates.add(criteriaBuilder.or(
                    criteriaBuilder.like(root.get("name"), pattern),
                    criteriaBuilder.like(root.get("description"), pattern)));
        }

        if (minPrice != null) {
            predicates.add(criteriaBuilder.greaterThanOrEqualTo(root.<BigDecimal>get("price"), minPrice));
        }

        if (maxPrice != null) {
            predicates.add(criteriaBuilder.lessThanOrEqualTo(root.<BigDecimal>get("price"), maxPrice));
        }

        if (categoryId != null) {
            predicates.add(criteriaBuilder.equal(root.get("category").get("id"), categoryId));
        }

        if (status != null) {
            predicates.add(criteriaBuilder.equal(root.get("status"), status));
        }

        return criteriaBuilder.and(predicates.toArray(new Predicate[0]));
    }
}
