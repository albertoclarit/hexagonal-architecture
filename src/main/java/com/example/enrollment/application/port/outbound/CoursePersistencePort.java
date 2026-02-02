package com.example.enrollment.application.port.outbound;

import com.example.enrollment.domain.model.Course;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface CoursePersistencePort {
    Course save(Course course);

    Optional<Course> findById(UUID id);

    List<Course> findAll();

    boolean existsByCode(String code);

    void deleteById(UUID id);
}
