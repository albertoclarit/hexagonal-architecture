package com.example.enrollment.adapters.persistence.mapper;

import com.example.enrollment.adapters.persistence.entity.EnrollmentEntity;
import com.example.enrollment.domain.model.Enrollment;

public final class EnrollmentMapper {
    private EnrollmentMapper() {
    }

    public static EnrollmentEntity toEntity(Enrollment enrollment) {
        return new EnrollmentEntity(enrollment.id(), enrollment.studentId(), enrollment.courseId(), enrollment.enrolledAt());
    }

    public static Enrollment toDomain(EnrollmentEntity entity) {
        return new Enrollment(entity.getId(), entity.getStudentId(), entity.getCourseId(), entity.getEnrolledAt());
    }
}
