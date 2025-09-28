package com.livebidding.shared.DTOs;

import java.time.Instant;
import java.util.Map;

public final class ErrorDtos {
    private ErrorDtos() {}

    public record ErrorResponse(
        Instant timestamp,
        int status,
        String error,
        String message,
        String path
    ) {}

    public record ValidationErrorResponse(
        Instant timestamp,
        int status,
        String error,
        String message,
        String path,
        Map<String, String> validationErrors
    ) {}
}