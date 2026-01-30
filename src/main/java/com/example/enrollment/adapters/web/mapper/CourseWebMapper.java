package com.example.enrollment.adapters.web.mapper;

import com.example.enrollment.adapters.web.dto.CourseResponse;
import com.example.enrollment.domain.model.Course;

public final class CourseWebMapper {
    private CourseWebMapper() {
    }

    public static CourseResponse toResponse(Course course) {
        return new CourseResponse(course.id(), course.code(), course.title());
    }
}
