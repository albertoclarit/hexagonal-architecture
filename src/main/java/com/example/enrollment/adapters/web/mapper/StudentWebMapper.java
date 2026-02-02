package com.example.enrollment.adapters.web.mapper;

import com.example.enrollment.adapters.web.dto.StudentResponse;
import com.example.enrollment.domain.model.Student;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface StudentWebMapper {
    StudentResponse toResponse(Student student);
}
