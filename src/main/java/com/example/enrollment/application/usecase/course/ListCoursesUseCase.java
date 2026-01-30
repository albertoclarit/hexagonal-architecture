package com.example.enrollment.application.usecase.course;

import com.example.enrollment.domain.model.Course;
import com.example.enrollment.domain.repository.CourseRepository;

import java.util.List;

public class ListCoursesUseCase {
    private final CourseRepository courseRepository;

    public ListCoursesUseCase(CourseRepository courseRepository) {
        this.courseRepository = courseRepository;
    }

    public List<Course> execute() {
        return courseRepository.findAll();
    }
}
