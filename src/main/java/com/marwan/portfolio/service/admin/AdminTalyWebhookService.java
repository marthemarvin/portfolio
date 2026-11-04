package com.marwan.portfolio.service.admin;

import com.marwan.portfolio.entity.TalyWebhookEvent;
import com.marwan.portfolio.repository.TalyWebhookEventRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AdminTalyWebhookService {

	private final TalyWebhookEventRepository talyWebhookEventRepository;

	public Page<TalyWebhookEvent> getAllWebhooks(Pageable pageable) {
		return talyWebhookEventRepository.findAll(pageable);
	}

}
