package com.marwan.portfolio.repository;

import com.marwan.portfolio.entity.Order;
import com.marwan.portfolio.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface UserRepository extends JpaRepository<User, Long> {

	List<User> findByFirstName(String firstName);


	List<User> findByIdBetween(Long fromId, Long toId);



}
