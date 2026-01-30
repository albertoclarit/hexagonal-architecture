package com.example.enrollment.domain.repository;

import com.example.enrollment.domain.model.Enrollment;

import java.util.List;
import java.util.UUID;

public interface EnrollmentRepository {
    Enrollment save(Enrollment enrollment);

    boolean existsByStudentIdAndCourseId(UUID studentId, UUID courseId);

    List<Enrollment> findByCourseId(UUID courseId);
}
