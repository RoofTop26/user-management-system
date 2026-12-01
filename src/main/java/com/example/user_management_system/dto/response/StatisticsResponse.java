package com.example.user_management_system.dto.response;

import java.math.BigDecimal;
import java.util.List;

public class StatisticsResponse {

    private BigDecimal totalRevenue;
    private Long pendingOrders;
    private Long confirmedOrders;
    private Long cancelledOrders;
    private Long totalUsers;
    private Long totalProducts;
    private Long totalCategories;
    private List<TopProductResponse> topProducts;

    public StatisticsResponse(BigDecimal totalRevenue, Long pendingOrders, Long confirmedOrders, Long cancelledOrders, Long totalUsers, Long totalProducts, Long totalCategories, List<TopProductResponse> topProducts) {
        this.totalRevenue = totalRevenue;
        this.pendingOrders = pendingOrders;
        this.confirmedOrders = confirmedOrders;
        this.cancelledOrders = cancelledOrders;
        this.totalUsers = totalUsers;
        this.totalProducts = totalProducts;
        this.totalCategories = totalCategories;
        this.topProducts = topProducts;
    }

    public BigDecimal getTotalRevenue() { return totalRevenue; }
    public Long getPendingOrders() { return pendingOrders; }
    public Long getConfirmedOrders() { return confirmedOrders; }
    public Long getCancelledOrders() { return cancelledOrders; }
    public Long getTotalUsers() { return totalUsers; }
    public Long getTotalProducts() { return totalProducts; }
    public Long getTotalCategories() { return totalCategories; }
    public List<TopProductResponse> getTopProducts() { return topProducts; }
}
