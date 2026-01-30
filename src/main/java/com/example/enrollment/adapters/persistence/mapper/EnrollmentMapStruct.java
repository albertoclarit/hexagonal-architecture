package com.example.enrollment.adapters.persistence.mapper;

import com.example.enrollment.adapters.persistence.entity.EnrollmentEntity;
import com.example.enrollment.domain.model.Enrollment;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface EnrollmentMapStruct {
    Enrollment toDomain(EnrollmentEntity entity);

    EnrollmentEntity toEntity(Enrollment domain);
}
