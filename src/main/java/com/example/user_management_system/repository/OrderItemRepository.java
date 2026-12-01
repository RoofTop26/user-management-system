package com.example.user_management_system.repository;

import com.example.user_management_system.dto.response.TopProductResponse;
import com.example.user_management_system.entity.OrderItem;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface OrderItemRepository extends JpaRepository<OrderItem, Long> {
    List<OrderItem> findByOrderId(Long orderId);

    @Query("SELECT new com.example.user_management_system.dto.response.TopProductResponse(oi.productName, SUM(oi.quantity)) FROM OrderItem oi GROUP BY oi.product.id, oi.productName ORDER BY SUM(oi.quantity) DESC")
    List<TopProductResponse> findTopProducts(Pageable pageable);
}
