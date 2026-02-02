package com.example.enrollment.application.port.outbound;

import com.example.enrollment.domain.model.Student;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface StudentPersistencePort {
    Student save(Student student);

    Optional<Student> findById(UUID id);

    List<Student> findAll();

    boolean existsByEmail(String email);

    void deleteById(UUID id);
}
