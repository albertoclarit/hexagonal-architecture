package com.example.enrollment.application.usecase.course;

import com.example.enrollment.domain.repository.CourseRepository;

import java.util.UUID;

public class DeleteCourseUseCase {
    private final CourseRepository courseRepository;

    public DeleteCourseUseCase(CourseRepository courseRepository) {
        this.courseRepository = courseRepository;
    }

    public void execute(UUID courseId) {
        courseRepository.deleteById(courseId);
    }
}
