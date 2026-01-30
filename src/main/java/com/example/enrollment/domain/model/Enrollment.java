package com.example.enrollment.domain.model;

import java.time.Instant;
import java.util.Objects;
import java.util.UUID;

public final class Enrollment {
    private final UUID id;
    private final UUID studentId;
    private final UUID courseId;
    private final Instant enrolledAt;

    public Enrollment(UUID id, UUID studentId, UUID courseId, Instant enrolledAt) {
        this.id = Objects.requireNonNull(id, "id must not be null");
        this.studentId = Objects.requireNonNull(studentId, "studentId must not be null");
        this.courseId = Objects.requireNonNull(courseId, "courseId must not be null");
        this.enrolledAt = Objects.requireNonNull(enrolledAt, "enrolledAt must not be null");
    }

    public UUID id() {
        return id;
    }

    public UUID studentId() {
        return studentId;
    }

    public UUID courseId() {
        return courseId;
    }

    public Instant enrolledAt() {
        return enrolledAt;
    }
}
