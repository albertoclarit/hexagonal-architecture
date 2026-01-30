package com.example.enrollment.application.service;

import com.example.enrollment.adapters.kafka.event.EnrollmentSuccessfulEvent;
import com.example.enrollment.application.exception.ConflictException;
import com.example.enrollment.application.exception.NotFoundException;
import com.example.enrollment.application.port.inbound.EnrollmentUseCases;
import com.example.enrollment.application.port.outbound.CoursePersistencePort;
import com.example.enrollment.application.port.outbound.EnrollmentEventPublisher;
import com.example.enrollment.application.port.outbound.EnrollmentPersistencePort;
import com.example.enrollment.application.port.outbound.StudentPersistencePort;
import com.example.enrollment.domain.model.Enrollment;
import com.example.enrollment.domain.model.Student;

import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class EnrollmentService implements EnrollmentUseCases {

    private final StudentPersistencePort studentRepository;
    private final CoursePersistencePort courseRepository;
    private final EnrollmentPersistencePort enrollmentRepository;
    private final EnrollmentEventPublisher eventPublisher;

    public EnrollmentService(
            StudentPersistencePort studentRepository,
            CoursePersistencePort courseRepository,
            EnrollmentPersistencePort enrollmentRepository,
            EnrollmentEventPublisher eventPublisher
    ) {
        this.studentRepository = studentRepository;
        this.courseRepository = courseRepository;
        this.enrollmentRepository = enrollmentRepository;
        this.eventPublisher = eventPublisher;
    }

    @Override
    public Enrollment enroll(UUID studentId, UUID courseId) {
        if (studentRepository.findById(studentId).isEmpty()) {
            throw new NotFoundException("Student not found: " + studentId);
        }
        if (courseRepository.findById(courseId).isEmpty()) {
            throw new NotFoundException("Course not found: " + courseId);
        }

        if (enrollmentRepository.existsByStudentIdAndCourseId(studentId, courseId)) {
            throw new ConflictException("Student already enrolled in course");
        }

        Instant enrolledAt = Instant.now();
        Enrollment enrollment = new Enrollment(UUID.randomUUID(), studentId, courseId, enrolledAt);
        Enrollment savedEnrollment = enrollmentRepository.save(enrollment);
        
        EnrollmentSuccessfulEvent event = new EnrollmentSuccessfulEvent(
                savedEnrollment.id(),
                savedEnrollment.studentId(),
                savedEnrollment.courseId(),
                savedEnrollment.enrolledAt()
        );
        eventPublisher.publishEnrollmentSuccessful(event);
        
        return savedEnrollment;
    }

    @Override
    public List<Student> listStudentsInCourse(UUID courseId) {
        if (courseRepository.findById(courseId).isEmpty()) {
            throw new NotFoundException("Course not found: " + courseId);
        }

        List<Student> students = new ArrayList<>();
        enrollmentRepository.findByCourseId(courseId)
                .forEach(enrollment -> studentRepository.findById(enrollment.studentId()).ifPresent(students::add));

        return students;
    }
}
