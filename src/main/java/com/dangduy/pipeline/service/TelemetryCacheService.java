package com.dangduy.pipeline.service;

import com.dangduy.pipeline.model.TelemetryEvent;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.util.Optional;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Service;

@Service
public class TelemetryCacheService {

    private static final String KEY_PREFIX = "vehicle:";

    private final StringRedisTemplate redisTemplate;
    private final ObjectMapper objectMapper;

    public TelemetryCacheService(StringRedisTemplate redisTemplate, ObjectMapper objectMapper) {
        this.redisTemplate = redisTemplate;
        this.objectMapper = objectMapper;
    }

    public void cacheLatest(TelemetryEvent event) {
        try {
            String key = KEY_PREFIX + event.getVehicleId() + ":latest";
            redisTemplate.opsForValue().set(key, objectMapper.writeValueAsString(event));
        } catch (JsonProcessingException e) {
            throw new IllegalStateException("Failed to cache telemetry", e);
        }
    }

    public Optional<TelemetryEvent> getLatest(String vehicleId) {
        String json = redisTemplate.opsForValue().get(KEY_PREFIX + vehicleId + ":latest");
        if (json == null) {
            return Optional.empty();
        }
        try {
            return Optional.of(objectMapper.readValue(json, TelemetryEvent.class));
        } catch (JsonProcessingException e) {
            throw new IllegalStateException("Failed to read cached telemetry", e);
        }
    }
}
