package com.example.enrollment.adapters.persistence.springdata;

import com.example.enrollment.adapters.persistence.entity.EnrollmentEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface EnrollmentJpaRepository extends JpaRepository<EnrollmentEntity, UUID> {
    boolean existsByStudentIdAndCourseId(UUID studentId, UUID courseId);

    List<EnrollmentEntity> findByCourseId(UUID courseId);
}
