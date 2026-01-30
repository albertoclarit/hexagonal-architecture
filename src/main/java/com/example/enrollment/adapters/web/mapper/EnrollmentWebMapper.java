package com.example.enrollment.adapters.web.mapper;

import com.example.enrollment.adapters.web.dto.EnrollmentResponse;
import com.example.enrollment.domain.model.Enrollment;

public final class EnrollmentWebMapper {
    private EnrollmentWebMapper() {
    }

    public static EnrollmentResponse toResponse(Enrollment enrollment) {
        return new EnrollmentResponse(
                enrollment.id(),
                enrollment.studentId(),
                enrollment.courseId(),
                enrollment.enrolledAt()
        );
    }
}
