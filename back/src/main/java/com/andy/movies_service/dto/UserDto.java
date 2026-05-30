package com.andy.movies_service.dto;

import com.andy.movies_service.entity.enums.Roles;

public record UserDto(
        Long id,
        String username,
        String email,
        Roles role
) {
}
