package org.example.kafka;

import org.example.model.OrderEvent;
import org.example.redis.RedisService;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
public class OrderProducer {

    private final KafkaTemplate<String, OrderEvent> kafkaTemplate;


    private final long ttlMinutes;

    private final RedisService redisService;


    public OrderProducer(KafkaTemplate<String, OrderEvent> kafkaTemplate, RedisService redisService, @Value("${data.redis.cache.ttl-minutes}") long ttlMinutes) {
        this.kafkaTemplate = kafkaTemplate;
        this.redisService = redisService;
        this.ttlMinutes = ttlMinutes;
    }

    public void send(OrderEvent event) {
        kafkaTemplate.send("orders", event.getOrderId().toString(), event);

        redisService.save("orderID:" + event.getOrderId() , event.getStatus() +"value", ttlMinutes);

    }
}
