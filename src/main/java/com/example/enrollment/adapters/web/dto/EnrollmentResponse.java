package com.example.enrollment.adapters.web.dto;

import java.time.Instant;
import java.util.UUID;

public record EnrollmentResponse(
        UUID id,
        UUID studentId,
        UUID courseId,
        Instant enrolledAt
) {
}
