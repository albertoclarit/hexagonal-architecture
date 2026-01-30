package com.example.enrollment.application.usecase.course;

import com.example.enrollment.application.exception.ConflictException;
import com.example.enrollment.domain.model.Course;
import com.example.enrollment.domain.repository.CourseRepository;

import java.util.UUID;

public class CreateCourseUseCase {
    private final CourseRepository courseRepository;

    public CreateCourseUseCase(CourseRepository courseRepository) {
        this.courseRepository = courseRepository;
    }

    public Course execute(String code, String title) {
        if (courseRepository.existsByCode(code)) {
            throw new ConflictException("Course code already exists: " + code);
        }

        Course course = new Course(UUID.randomUUID(), code, title);
        return courseRepository.save(course);
    }
}
