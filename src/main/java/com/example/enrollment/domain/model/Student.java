package com.example.enrollment.domain.model;

import java.util.Objects;
import java.util.UUID;

public final class Student {
    private final UUID id;
    private final String firstName;
    private final String lastName;
    private final String email;

    public Student(UUID id, String firstName, String lastName, String email) {
        this.id = Objects.requireNonNull(id, "id must not be null");
        this.firstName = requireNonBlank(firstName, "firstName must not be blank");
        this.lastName = requireNonBlank(lastName, "lastName must not be blank");
        this.email = requireNonBlank(email, "email must not be blank");
    }

    public UUID id() {
        return id;
    }

    public String firstName() {
        return firstName;
    }

    public String lastName() {
        return lastName;
    }

    public String email() {
        return email;
    }

    public Student withUpdatedProfile(String firstName, String lastName, String email) {
        return new Student(this.id, firstName, lastName, email);
    }

    private static String requireNonBlank(String value, String message) {
        if (value == null || value.isBlank()) {
            throw new IllegalArgumentException(message);
        }
        return value;
    }
}
