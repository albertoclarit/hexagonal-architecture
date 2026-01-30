package com.example.enrollment.adapters.kafka.event;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.time.Instant;
import java.util.UUID;

public record EnrollmentSuccessfulEvent(
        @JsonProperty("enrollment_id")
        UUID enrollmentId,
        @JsonProperty("student_id")
        UUID studentId,
        @JsonProperty("course_id")
        UUID courseId,
        @JsonProperty("enrolled_at")
        Instant enrolledAt
) {
}
