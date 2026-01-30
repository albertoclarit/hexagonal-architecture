package com.example.enrollment.adapters.web.dto;

import jakarta.validation.constraints.NotBlank;

public record CourseCreateRequest(
        @NotBlank String code,
        @NotBlank String title
) {
}
