package com.example.enrollment.adapters.kafka.event;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.UUID;

public record EnrollStudentEvent(
        @JsonProperty("student_id")
        UUID studentId,
        @JsonProperty("course_id")
        UUID courseId
) {
}
