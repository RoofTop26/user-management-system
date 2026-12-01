package com.example.user_management_system.repository;

import com.example.user_management_system.entity.Product;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

import java.util.List;
import java.util.Optional;

public interface ProductRepository extends JpaRepository<Product, Long>, JpaSpecificationExecutor<Product> {
    List<Product> findByCategoryId(Long categoryId);
    List<Product> findByStatus(Product.Status status);
    Page<Product> findByStatus(Product.Status status, Pageable pageable);
    List<Product> findByCategoryIdAndStatus(Long categoryId, Product.Status status);
    Optional<Product> findByIdAndStatus(Long id, Product.Status status);
}
