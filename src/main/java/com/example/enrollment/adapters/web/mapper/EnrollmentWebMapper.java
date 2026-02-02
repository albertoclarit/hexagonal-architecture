package com.example.enrollment.adapters.web.mapper;

import com.example.enrollment.adapters.web.dto.EnrollmentResponse;
import com.example.enrollment.domain.model.Enrollment;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface EnrollmentWebMapper {
    EnrollmentResponse toResponse(Enrollment enrollment);
}
