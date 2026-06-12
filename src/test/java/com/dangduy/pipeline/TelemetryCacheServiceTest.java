package com.dangduy.pipeline;

import com.dangduy.pipeline.model.TelemetryEvent;
import com.dangduy.pipeline.service.TelemetryCacheService;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.data.redis.core.ValueOperations;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

class TelemetryCacheServiceTest {

    private StringRedisTemplate redisTemplate;
    private ValueOperations<String, String> valueOps;
    private TelemetryCacheService cacheService;

    @BeforeEach
    void setUp() {
        redisTemplate = mock(StringRedisTemplate.class);
        valueOps = mock(ValueOperations.class);
        when(redisTemplate.opsForValue()).thenReturn(valueOps);
        cacheService = new TelemetryCacheService(redisTemplate, new ObjectMapper());
    }

    @Test
    void cacheAndReadLatest() throws Exception {
        TelemetryEvent event = new TelemetryEvent();
        event.setVehicleId("VF800001");
        event.setSpeed(80);
        event.setTemperature(42);

        when(valueOps.get("vehicle:VF800001:latest")).thenReturn(
                new ObjectMapper().writeValueAsString(event));

        cacheService.cacheLatest(event);
        verify(valueOps).set(eq("vehicle:VF800001:latest"), anyString());

        Optional<TelemetryEvent> latest = cacheService.getLatest("VF800001");
        assertTrue(latest.isPresent());
        assertEquals(80, latest.get().getSpeed());
    }
}
