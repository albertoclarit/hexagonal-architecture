package com.example.enrollment.application.port.inbound;

import com.example.enrollment.domain.model.Course;

import java.util.List;
import java.util.UUID;

public interface CourseUseCases {
    Course create(String code, String title);

    Course get(UUID courseId);

    List<Course> list();

    Course update(UUID courseId, String code, String title);

    void delete(UUID courseId);
}
