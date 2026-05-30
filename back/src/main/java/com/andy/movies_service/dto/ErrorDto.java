package com.andy.movies_service.dto;

import java.time.LocalDateTime;

public record ErrorDto(
        LocalDateTime timestamp,
        int status,
        String error,
        String path
) {
}
