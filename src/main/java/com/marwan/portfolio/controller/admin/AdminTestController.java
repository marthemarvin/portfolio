package com.marwan.portfolio.controller.admin;

import com.marwan.portfolio.dto.UserWithOrders;
import com.marwan.portfolio.service.admin.AdminUserOrdersService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

// practice endpoints for N+1 query experiments
@RestController
@RequestMapping("/api/admin/test")
@RequiredArgsConstructor
public class AdminTestController {

	private final AdminUserOrdersService adminUserOrdersService;

	@GetMapping("/n-plus-one")
	public List<UserWithOrders> getOrdersByUserNPlusOne(@RequestParam Long fromId, @RequestParam Long toId) {
		return adminUserOrdersService.getOrdersByUserNPlusOne(fromId, toId);
	}

	@GetMapping("/optimized")
	public List<UserWithOrders> getOrdersByUserOptimized(@RequestParam Long fromId, @RequestParam Long toId) {
		return adminUserOrdersService.getOrdersByUserOptimized(fromId, toId);
	}

}
