package com.marwan.portfolio.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;
import org.hibernate.annotations.CreationTimestamp;

import java.time.Instant;

@Data
@Entity
@Table(name = "taly_webhook_events")
public class TalyWebhookEvent {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "id")
	private Long id;

	@Column(name = "webhook_id")
	private String webhookId;

	@Column(name = "delivery_attempt")
	private String deliveryAttempt;

	@Column(name = "signature")
	private String signature;

	@Column(name = "expected_signature")
	private String expectedSignature;

	@Column(name = "signature_valid")
	private Boolean signatureValid;

	@Column(name = "payload", columnDefinition = "TEXT")
	private String payload;

	@CreationTimestamp
	@Column(name = "received_at")
	private Instant receivedAt;

}
