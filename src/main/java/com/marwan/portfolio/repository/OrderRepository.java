package com.marwan.portfolio.repository;

import com.marwan.portfolio.entity.Order;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Collection;
import java.util.List;

public interface OrderRepository extends JpaRepository<Order, Long> {

	// one query per user: the N+1 way
	List<Order> findByUserId(Long userId);

	// one query for many users: WHERE user_id IN (...)
	List<Order> findByUserIdIn(Collection<Long> userIds);

}
