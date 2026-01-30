package com.example.enrollment.adapters.persistence.mapper;

import com.example.enrollment.adapters.persistence.entity.StudentEntity;
import com.example.enrollment.domain.model.Student;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface StudentMapStruct {
    Student toDomain(StudentEntity entity);

    StudentEntity toEntity(Student domain);
}
