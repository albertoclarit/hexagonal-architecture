package com.example.enrollment.adapters.web.dto;

import java.util.UUID;

public record CourseResponse(
        UUID id,
        String code,
        String title
) {
}
