package com.medrdv.rendezvous.client;

import com.medrdv.rendezvous.config.RabbitMQConfig;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

/**
 * Producteur asynchrone RabbitMQ (Jalon V5)
 * Publie sur la file 'notifications.email' après le commit SQL.
 */
@Component
@RequiredArgsConstructor
@Slf4j
public class NotificationRabbitPublisher {

    private final RabbitTemplate rabbitTemplate;

    public void publishEmailNotification(String email, String subject, String body, String type) {
        Map<String, Object> payload = new HashMap<>();
        payload.put("email", email);
        payload.put("subject", subject);
        payload.put("body", body);
        payload.put("type", type);

        try {
            rabbitTemplate.convertAndSend(RabbitMQConfig.QUEUE_EMAIL, payload);
            log.info("[RABBITMQ] Notification publiée sur '{}' pour {}", RabbitMQConfig.QUEUE_EMAIL, email);
        } catch (Exception ex) {
            log.warn("[RABBITMQ] Broker indisponible (notification non bloquante): {}", ex.getMessage());
        }
    }
}
