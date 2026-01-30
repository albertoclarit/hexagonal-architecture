package com.example.enrollment.adapters.persistence.adapter;

import com.example.enrollment.application.port.outbound.EnrollmentPersistencePort;
import com.example.enrollment.adapters.persistence.mapper.EnrollmentMapStruct;
import com.example.enrollment.adapters.persistence.springdata.EnrollmentJpaRepository;
import com.example.enrollment.domain.model.Enrollment;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public class EnrollmentRepositoryJpaAdapter implements EnrollmentPersistencePort {

    private final EnrollmentJpaRepository enrollmentJpaRepository;
    private final EnrollmentMapStruct enrollmentMapper;

    public EnrollmentRepositoryJpaAdapter(EnrollmentJpaRepository enrollmentJpaRepository, EnrollmentMapStruct enrollmentMapper) {
        this.enrollmentJpaRepository = enrollmentJpaRepository;
        this.enrollmentMapper = enrollmentMapper;
    }

    @Override
    public Enrollment save(Enrollment enrollment) {
        return enrollmentMapper.toDomain(enrollmentJpaRepository.save(enrollmentMapper.toEntity(enrollment)));
    }

    @Override
    public boolean existsByStudentIdAndCourseId(UUID studentId, UUID courseId) {
        return enrollmentJpaRepository.existsByStudentIdAndCourseId(studentId, courseId);
    }

    @Override
    public List<Enrollment> findByCourseId(UUID courseId) {
        return enrollmentJpaRepository.findByCourseId(courseId).stream().map(enrollmentMapper::toDomain).toList();
    }
}
