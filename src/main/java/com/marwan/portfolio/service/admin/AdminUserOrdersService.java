package com.marwan.portfolio.service.admin;

import com.marwan.portfolio.dto.UserWithOrders;
import com.marwan.portfolio.entity.Order;
import com.marwan.portfolio.entity.User;
import com.marwan.portfolio.repository.OrderRepository;
import com.marwan.portfolio.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.aspectj.weaver.ast.Or;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.stream.Collectors;

// practice service for N+1 query experiments
@Service
@RequiredArgsConstructor
public class AdminUserOrdersService {

    private final UserRepository userRepository;

    private final OrderRepository orderRepository;


    // N+1: 1 query for the users + 1 query per user for their orders
    public List<UserWithOrders> getOrdersByUserNPlusOne(Long fromId, Long toId) {

        List<User> users = userRepository.findByIdBetween(fromId, toId);

        List<UserWithOrders> usersWithOrders = new ArrayList<>();

        for (User user : users) {
            UserWithOrders userWithOrders = new UserWithOrders(user.getId(), user.getFirstName(), user.getLastName(), orderRepository.findByUserId(user.getId()));
            usersWithOrders.add(userWithOrders);
        }

        return usersWithOrders;

    }


    public List<UserWithOrders> getOrdersByUserOptimized(Long fromId, Long toId) {

        List<User> users = userRepository.findByIdBetween(fromId, toId);

        List<Long> userIds = users.stream().map(User::getId).toList();

        List<Order> orders = orderRepository.findByUserIdIn(userIds);

        Map<Long, List<Order>> ordersByUser = orders.stream()
                .collect(Collectors.groupingBy(Order::getUserId));

        return users.stream().map((user) -> new UserWithOrders(
                user.getId(),
                user.getFirstName(),
                user.getLastName(),
                ordersByUser.getOrDefault(user.getId(), List.of()))).toList();


    }
}
