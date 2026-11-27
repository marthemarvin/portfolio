package com.marwan.portfolio.dto;

import com.marwan.portfolio.entity.Order;

import java.util.List;

// response for the N+1 practice endpoints: a user together with their orders
public record UserWithOrders(Long id, String firstName, String lastName, List<Order> orders) {
}
