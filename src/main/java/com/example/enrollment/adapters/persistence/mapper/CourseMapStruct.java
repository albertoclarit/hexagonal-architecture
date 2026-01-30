package com.example.enrollment.adapters.persistence.mapper;

import com.example.enrollment.adapters.persistence.entity.CourseEntity;
import com.example.enrollment.domain.model.Course;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface CourseMapStruct {
    Course toDomain(CourseEntity entity);

    CourseEntity toEntity(Course domain);
}
