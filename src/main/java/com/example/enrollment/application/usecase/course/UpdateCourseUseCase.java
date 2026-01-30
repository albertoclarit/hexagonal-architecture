package com.example.enrollment.application.usecase.course;

import com.example.enrollment.application.exception.ConflictException;
import com.example.enrollment.application.exception.NotFoundException;
import com.example.enrollment.domain.model.Course;
import com.example.enrollment.domain.repository.CourseRepository;

import java.util.UUID;

public class UpdateCourseUseCase {
    private final CourseRepository courseRepository;

    public UpdateCourseUseCase(CourseRepository courseRepository) {
        this.courseRepository = courseRepository;
    }

    public Course execute(UUID courseId, String code, String title) {
        Course existing = courseRepository.findById(courseId)
                .orElseThrow(() -> new NotFoundException("Course not found: " + courseId));

        if (!existing.code().equalsIgnoreCase(code) && courseRepository.existsByCode(code)) {
            throw new ConflictException("Course code already exists: " + code);
        }

        Course updated = existing.withUpdatedDetails(code, title);
        return courseRepository.save(updated);
    }
}
