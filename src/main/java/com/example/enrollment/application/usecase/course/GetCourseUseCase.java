package com.example.enrollment.application.usecase.course;

import com.example.enrollment.application.exception.NotFoundException;
import com.example.enrollment.domain.model.Course;
import com.example.enrollment.domain.repository.CourseRepository;

import java.util.UUID;

public class GetCourseUseCase {
    private final CourseRepository courseRepository;

    public GetCourseUseCase(CourseRepository courseRepository) {
        this.courseRepository = courseRepository;
    }

    public Course execute(UUID courseId) {
        return courseRepository.findById(courseId)
                .orElseThrow(() -> new NotFoundException("Course not found: " + courseId));
    }
}
