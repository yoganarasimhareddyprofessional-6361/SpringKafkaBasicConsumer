package com.yog.test.kafkaconsumerapplication.service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
public class KafkaConsumerService {

    private static final Logger log = LoggerFactory.getLogger(KafkaConsumerService.class);

    // Listener for Topic 1: New Orders
    @KafkaListener(topics = "${app.kafka.topic.new-orders}", groupId = "${spring.kafka.consumer.group-id}")
    public void listenNewOrders(String message) {
        log.info("CONSUMED [New Orders]: {}", message);
        // Simulate business logic (e.g., saving to DB, triggering another service)
        // In a real application, this listener might also call the producer service
        // to send a message to the next topic: processing-updates.
    }

    // Listener for Topic 2: Processing Updates
    @KafkaListener(topics = "${app.kafka.topic.processing-updates}", groupId = "${spring.kafka.consumer.group-id}")
    public void listenProcessingUpdates(String message) {
        log.warn("CONSUMED [Processing Updates]: {}", message);
    }

    // Listener for Topic 3: Shipped Orders
    @KafkaListener(topics = "${app.kafka.topic.shipped-orders}", groupId = "${spring.kafka.consumer.group-id}")
    public void listenShippedOrders(String message) {
        log.error("CONSUMED [Shipped Orders]: {}", message);
    }
}