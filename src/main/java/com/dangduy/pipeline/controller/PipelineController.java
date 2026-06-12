package com.dangduy.pipeline.controller;

import com.dangduy.pipeline.model.TelemetryEvent;
import com.dangduy.pipeline.service.TelemetryCacheService;
import com.dangduy.pipeline.service.TelemetryProducerService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

@RestController
@RequestMapping("/api/pipeline")
public class PipelineController {

    private final TelemetryProducerService producerService;
    private final TelemetryCacheService cacheService;

    public PipelineController(
            TelemetryProducerService producerService,
            TelemetryCacheService cacheService) {
        this.producerService = producerService;
        this.cacheService = cacheService;
    }

    @PostMapping("/events")
    @ResponseStatus(HttpStatus.ACCEPTED)
    public void publish(@Valid @RequestBody TelemetryEvent event) {
        producerService.publish(event);
    }

    @GetMapping("/vehicles/{vehicleId}/latest")
    public TelemetryEvent latest(@PathVariable String vehicleId) {
        return cacheService.getLatest(vehicleId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "No cached telemetry"));
    }
}
