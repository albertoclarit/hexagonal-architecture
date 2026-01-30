package com.example.enrollment.domain.model;

import java.util.Objects;
import java.util.UUID;

public final class Course {
    private final UUID id;
    private final String code;
    private final String title;

    public Course(UUID id, String code, String title) {
        this.id = Objects.requireNonNull(id, "id must not be null");
        this.code = requireNonBlank(code, "code must not be blank");
        this.title = requireNonBlank(title, "title must not be blank");
    }

    public UUID id() {
        return id;
    }

    public String code() {
        return code;
    }

    public String title() {
        return title;
    }

    public Course withUpdatedDetails(String code, String title) {
        return new Course(this.id, code, title);
    }

    private static String requireNonBlank(String value, String message) {
        if (value == null || value.isBlank()) {
            throw new IllegalArgumentException(message);
        }
        return value;
    }
}
