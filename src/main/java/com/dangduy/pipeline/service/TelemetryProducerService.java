package com.dangduy.pipeline.service;

import com.dangduy.pipeline.model.TelemetryEvent;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
public class TelemetryProducerService {

    private final KafkaTemplate<String, TelemetryEvent> kafkaTemplate;
    private final String topic;

    public TelemetryProducerService(
            KafkaTemplate<String, TelemetryEvent> kafkaTemplate,
            @Value("${app.kafka.topic}") String topic) {
        this.kafkaTemplate = kafkaTemplate;
        this.topic = topic;
    }

    public void publish(TelemetryEvent event) {
        kafkaTemplate.send(topic, event.getVehicleId(), event);
    }
}
