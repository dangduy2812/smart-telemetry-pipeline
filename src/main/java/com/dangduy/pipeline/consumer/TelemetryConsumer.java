package com.dangduy.pipeline.consumer;

import com.dangduy.pipeline.model.TelemetryEvent;
import com.dangduy.pipeline.service.TelemetryCacheService;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
public class TelemetryConsumer {

    private final TelemetryCacheService cacheService;

    public TelemetryConsumer(TelemetryCacheService cacheService) {
        this.cacheService = cacheService;
    }

    @KafkaListener(topics = "${app.kafka.topic}", groupId = "${spring.kafka.consumer.group-id}")
    public void consume(TelemetryEvent event) {
        cacheService.cacheLatest(event);
    }
}
