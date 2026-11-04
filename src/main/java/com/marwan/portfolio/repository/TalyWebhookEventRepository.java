package com.marwan.portfolio.repository;

import com.marwan.portfolio.entity.TalyWebhookEvent;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TalyWebhookEventRepository extends JpaRepository<TalyWebhookEvent, Long> {
}
