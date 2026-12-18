package com.letswakeup.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import java.time.Instant;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/health")
@Tag(name = "Health", description = "Kiểm tra trạng thái hoạt động của server")
public class HealthController {

    @GetMapping
    @Operation(summary = "Kiểm tra server đang chạy")
    public HealthResponse health() {
        return new HealthResponse("UP", "letswakeup-backend", Instant.now());
    }

    public record HealthResponse(String status, String service, Instant timestamp) {
    }
}
