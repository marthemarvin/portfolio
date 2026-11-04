package com.marwan.portfolio.controller.client;

import com.marwan.portfolio.entity.TalyWebhookEvent;
import com.marwan.portfolio.service.client.TalyWebhookService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

// test endpoint that acts as a merchant receiving Taly webhooks
@RestController
@RequestMapping("/api/webhooks/taly")
@RequiredArgsConstructor
public class TalyWebhookController {

	private final TalyWebhookService talyWebhookService;

	@PostMapping
	public TalyWebhookEvent receiveWebhook(@RequestBody String payload,
										   @RequestHeader(value = "Taly-Signature", required = false) String signature,
										   @RequestHeader(value = "Taly-Webhook-Id", required = false) String webhookId,
										   @RequestHeader(value = "Taly-Delivery-Attempt", required = false) String deliveryAttempt) {
		return talyWebhookService.receiveWebhook(payload, signature, webhookId, deliveryAttempt);
	}

}
