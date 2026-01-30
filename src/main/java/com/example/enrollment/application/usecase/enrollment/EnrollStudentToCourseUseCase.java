package com.example.enrollment.application.usecase.enrollment;

import com.example.enrollment.application.exception.ConflictException;
import com.example.enrollment.application.exception.NotFoundException;
import com.example.enrollment.domain.model.Enrollment;
import com.example.enrollment.domain.repository.CourseRepository;
import com.example.enrollment.domain.repository.EnrollmentRepository;
import com.example.enrollment.domain.repository.StudentRepository;

import java.time.Instant;
import java.util.UUID;

public class EnrollStudentToCourseUseCase {
    private final StudentRepository studentRepository;
    private final CourseRepository courseRepository;
    private final EnrollmentRepository enrollmentRepository;

    public EnrollStudentToCourseUseCase(
            StudentRepository studentRepository,
            CourseRepository courseRepository,
            EnrollmentRepository enrollmentRepository
    ) {
        this.studentRepository = studentRepository;
        this.courseRepository = courseRepository;
        this.enrollmentRepository = enrollmentRepository;
    }

    public Enrollment execute(UUID studentId, UUID courseId) {
        if (studentRepository.findById(studentId).isEmpty()) {
            throw new NotFoundException("Student not found: " + studentId);
        }
        if (courseRepository.findById(courseId).isEmpty()) {
            throw new NotFoundException("Course not found: " + courseId);
        }

        if (enrollmentRepository.existsByStudentIdAndCourseId(studentId, courseId)) {
            throw new ConflictException("Student already enrolled in course");
        }

        Enrollment enrollment = new Enrollment(UUID.randomUUID(), studentId, courseId, Instant.now());
        return enrollmentRepository.save(enrollment);
    }
}
