package com.example.enrollment.adapters.web.dto;

import java.util.UUID;

public record StudentResponse(
        UUID id,
        String firstName,
        String lastName,
        String email
) {
}
