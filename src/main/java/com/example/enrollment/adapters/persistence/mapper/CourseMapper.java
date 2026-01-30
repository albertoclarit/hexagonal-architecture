package com.example.enrollment.adapters.persistence.mapper;

import com.example.enrollment.adapters.persistence.entity.CourseEntity;
import com.example.enrollment.domain.model.Course;

public final class CourseMapper {
    private CourseMapper() {
    }

    public static CourseEntity toEntity(Course course) {
        return new CourseEntity(course.id(), course.code(), course.title());
    }

    public static Course toDomain(CourseEntity entity) {
        return new Course(entity.getId(), entity.getCode(), entity.getTitle());
    }
}
