package com.example.enrollment.adapters.web.mapper;

import com.example.enrollment.adapters.web.dto.CourseResponse;
import com.example.enrollment.domain.model.Course;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface CourseWebMapper {
    CourseResponse toResponse(Course course);
}
