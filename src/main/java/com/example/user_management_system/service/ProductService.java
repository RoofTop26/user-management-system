package com.example.user_management_system.service;

import com.example.user_management_system.dto.request.ProductRequest;
import com.example.user_management_system.dto.response.ProductResponse;
import com.example.user_management_system.entity.Category;
import com.example.user_management_system.entity.Product;
import com.example.user_management_system.exception.CategoryNotFoundException;
import com.example.user_management_system.exception.ProductNotFoundException;
import com.example.user_management_system.repository.CategoryRepository;
import com.example.user_management_system.repository.ProductRepository;
import com.example.user_management_system.specification.ProductSpecification;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;

@Service
public class ProductService {

    private final ProductRepository productRepository;
    private final CategoryRepository categoryRepository;

    public ProductService(ProductRepository productRepository, CategoryRepository categoryRepository) {
        this.productRepository = productRepository;
        this.categoryRepository = categoryRepository;
    }

    public Page<ProductResponse> getAllProducts(Pageable pageable) {
        return productRepository.findAll(pageable)
                .map(this::toResponse);
    }

    public ProductResponse getProductById(Long id) {
        return toResponse(findProduct(id));
    }

    public List<ProductResponse> getProductsByCategoryId(Long categoryId) {
        return productRepository.findByCategoryId(categoryId).stream()
                .map(this::toResponse)
                .toList();
    }

    public Page<ProductResponse> getActiveProducts(Pageable pageable) {
        return productRepository.findByStatus(Product.Status.ACTIVE, pageable)
                .map(this::toResponse);
    }

    public ProductResponse getActiveProductById(Long id) {
        Product product = productRepository.findByIdAndStatus(id, Product.Status.ACTIVE)
                .orElseThrow(() -> new ProductNotFoundException(id));
        return toResponse(product);
    }

    public List<ProductResponse> getActiveProductsByCategoryId(Long categoryId) {
        return productRepository.findByCategoryIdAndStatus(categoryId, Product.Status.ACTIVE).stream()
                .map(this::toResponse)
                .toList();
    }

    public Page<ProductResponse> searchProducts(String keyword, BigDecimal minPrice, BigDecimal maxPrice, Long categoryId, Pageable pageable) {
        ProductSpecification specification = new ProductSpecification(keyword, minPrice, maxPrice, categoryId, Product.Status.ACTIVE);
        return productRepository.findAll(specification, pageable)
                .map(this::toResponse);
    }

    public Page<ProductResponse> searchAllProducts(String keyword, BigDecimal minPrice, BigDecimal maxPrice, Long categoryId, Pageable pageable) {
        ProductSpecification specification = new ProductSpecification(keyword, minPrice, maxPrice, categoryId, null);
        return productRepository.findAll(specification, pageable)
                .map(this::toResponse);
    }

    public ProductResponse createProduct(ProductRequest request) {
        Category category = findCategory(request.getCategoryId());

        Product product = new Product();
        product.setName(request.getName());
        product.setDescription(request.getDescription());
        product.setPrice(request.getPrice());
        product.setStock(request.getStock());
        product.setImageUrl(request.getImageUrl());
        product.setStatus(request.getStatus());
        product.setCategory(category);
        return toResponse(productRepository.save(product));
    }

    public ProductResponse updateProduct(Long id, ProductRequest request) {
        Product product = findProduct(id);
        Category category = findCategory(request.getCategoryId());

        product.setName(request.getName());
        product.setDescription(request.getDescription());
        product.setPrice(request.getPrice());
        product.setStock(request.getStock());
        product.setImageUrl(request.getImageUrl());
        product.setStatus(request.getStatus());
        product.setCategory(category);
        return toResponse(productRepository.save(product));
    }

    public ProductResponse patchProduct(Long id, ProductRequest request) {
        Product product = findProduct(id);

        if (request.getName() != null && !request.getName().isBlank()) {
            product.setName(request.getName());
        }
        if (request.getDescription() != null) {
            product.setDescription(request.getDescription());
        }
        if (request.getPrice() != null) {
            product.setPrice(request.getPrice());
        }
        if (request.getStock() != null) {
            product.setStock(request.getStock());
        }
        if (request.getImageUrl() != null) {
            product.setImageUrl(request.getImageUrl());
        }
        if (request.getStatus() != null) {
            product.setStatus(request.getStatus());
        }
        if (request.getCategoryId() != null) {
            product.setCategory(findCategory(request.getCategoryId()));
        }
        return toResponse(productRepository.save(product));
    }

    public void deleteProduct(Long id) {
        Product product = findProduct(id);
        productRepository.delete(product);
    }

    private Product findProduct(Long id) {
        return productRepository.findById(id)
                .orElseThrow(() -> new ProductNotFoundException(id));
    }

    private Category findCategory(Long id) {
        return categoryRepository.findById(id)
                .orElseThrow(() -> new CategoryNotFoundException(id));
    }

    private ProductResponse toResponse(Product product) {
        return new ProductResponse(
                product.getId(),
                product.getName(),
                product.getDescription(),
                product.getPrice(),
                product.getStock(),
                product.getImageUrl(),
                product.getStatus(),
                product.getCategory().getId(),
                product.getCategory().getName(),
                product.getCreatedAt(),
                product.getUpdatedAt());
    }
}
