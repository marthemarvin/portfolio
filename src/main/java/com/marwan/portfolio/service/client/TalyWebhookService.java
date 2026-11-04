package com.marwan.portfolio.service.client;

import com.marwan.portfolio.entity.TalyWebhookEvent;
import com.marwan.portfolio.repository.TalyWebhookEventRepository;
import lombok.RequiredArgsConstructor;
import lombok.SneakyThrows;
import lombok.extern.slf4j.Slf4j;
import org.json.JSONObject;
import org.springframework.stereotype.Service;

import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;
import java.nio.charset.StandardCharsets;
import java.util.HexFormat;
import java.util.StringJoiner;
import java.util.TreeSet;

@Slf4j
@Service
@RequiredArgsConstructor
public class TalyWebhookService {

	private final TalyWebhookEventRepository talyWebhookEventRepository;

	// webhook secret of the test merchant	th
	private static final String WEBHOOK_SECRET = "e55b179f-65d4-4d1e-9e33-f54e04d532f1";

	public TalyWebhookEvent receiveWebhook(String payload, String signature, String webhookId, String deliveryAttempt) {
		String expectedSignature = sign(payload);

		TalyWebhookEvent event = new TalyWebhookEvent();
		event.setPayload(payload);
		event.setSignature(signature);
		event.setExpectedSignature(expectedSignature);
		event.setSignatureValid(expectedSignature.equals(signature));
		event.setWebhookId(webhookId);
		event.setDeliveryAttempt(deliveryAttempt);

		log.info("Taly webhook received, webhookId={}, attempt={}, signatureValid={}, payload={}",
				webhookId, deliveryAttempt, event.getSignatureValid(), payload);

		return talyWebhookEventRepository.save(event);
	}

	// signs the payload the way Taly does: values sorted by key and joined with "&", then HMAC-SHA256 in uppercase hex
	@SneakyThrows
	private String sign(String payload) {
		JSONObject json = new JSONObject(payload);
		// Taly signs the amount with 3 decimals (25.5 is signed as 25.500)
		json.put("amount", json.getBigDecimal("amount").setScale(3));

		StringJoiner values = new StringJoiner("&");
		for (String key : new TreeSet<>(json.keySet())) {
			Object value = json.get(key);
			if (!"".equals(value)) {
				values.add(String.valueOf(value));
			}
		}

		Mac mac = Mac.getInstance("HmacSHA256");
		mac.init(new SecretKeySpec(WEBHOOK_SECRET.getBytes(StandardCharsets.UTF_8), "HmacSHA256"));
		return HexFormat.of().withUpperCase().formatHex(mac.doFinal(values.toString().getBytes(StandardCharsets.UTF_8)));
	}

}
