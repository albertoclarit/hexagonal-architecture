package com.example.enrollment.config;

import com.example.enrollment.application.port.inbound.CourseUseCases;
import com.example.enrollment.application.port.inbound.EnrollmentUseCases;
import com.example.enrollment.application.port.inbound.StudentUseCases;
import com.example.enrollment.application.port.outbound.CoursePersistencePort;
import com.example.enrollment.application.port.outbound.EnrollmentEventPublisher;
import com.example.enrollment.application.port.outbound.EnrollmentPersistencePort;
import com.example.enrollment.application.port.outbound.StudentPersistencePort;
import com.example.enrollment.application.service.CourseService;
import com.example.enrollment.application.service.EnrollmentService;
import com.example.enrollment.application.service.StudentService;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class UseCaseConfig {

    @Bean
    public StudentUseCases studentUseCases(StudentPersistencePort studentRepository) {
        return new StudentService(studentRepository);
    }

    @Bean
    public CourseUseCases courseUseCases(CoursePersistencePort courseRepository) {
        return new CourseService(courseRepository);
    }

    @Bean
    public EnrollmentUseCases enrollmentUseCases(
            StudentPersistencePort studentRepository,
            CoursePersistencePort courseRepository,
            EnrollmentPersistencePort enrollmentRepository,
            EnrollmentEventPublisher eventPublisher
    ) {
        return new EnrollmentService(studentRepository, courseRepository, enrollmentRepository, eventPublisher);
    }
}
