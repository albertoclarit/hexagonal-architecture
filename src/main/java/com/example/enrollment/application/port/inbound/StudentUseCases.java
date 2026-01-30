package com.example.enrollment.application.port.inbound;

import com.example.enrollment.domain.model.Student;

import java.util.List;
import java.util.UUID;

public interface StudentUseCases {
    Student create(String firstName, String lastName, String email);

    Student get(UUID studentId);

    List<Student> list();

    Student update(UUID studentId, String firstName, String lastName, String email);

    void delete(UUID studentId);
}
