package com.letswakeup.dto;

import com.fasterxml.jackson.annotation.JsonInclude;
import java.time.Instant;
import java.util.Map;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record ErrorResponse(
        boolean success,
        String errorCode,
        String message,
        Map<String, String> fieldErrors,
        Instant timestamp
) {
    public static ErrorResponse of(String errorCode, String message) {
        return new ErrorResponse(false, errorCode, message, null, Instant.now());
    }

    public static ErrorResponse validation(Map<String, String> fieldErrors) {
        return new ErrorResponse(
                false,
                "VALIDATION_ERROR",
                "Dữ liệu đầu vào không hợp lệ.",
                fieldErrors,
                Instant.now()
        );
    }
}
