package com.marwan.portfolio.controller.admin;

import com.marwan.portfolio.entity.TalyWebhookEvent;
import com.marwan.portfolio.service.admin.AdminTalyWebhookService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/admin/taly-webhooks")
@RequiredArgsConstructor
public class AdminTalyWebhookController {

	private final AdminTalyWebhookService adminTalyWebhookService;

	@GetMapping
	public Page<TalyWebhookEvent> getAllWebhooks(@PageableDefault(sort = "receivedAt", direction = Sort.Direction.DESC) Pageable pageable) {
		return adminTalyWebhookService.getAllWebhooks(pageable);
	}

}
