package com.example.enrollment.adapters.web.controller;

import com.example.enrollment.adapters.web.dto.EnrollmentResponse;
import com.example.enrollment.adapters.web.mapper.EnrollmentWebMapper;
import com.example.enrollment.application.port.inbound.EnrollmentUseCases;
import com.example.enrollment.domain.model.Enrollment;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import java.util.UUID;

@RestController
@RequestMapping("/enrollments")
public class EnrollmentController {

    private final EnrollmentUseCases enrollmentUseCases;
    private final EnrollmentWebMapper enrollmentWebMapper;

    public EnrollmentController(EnrollmentUseCases enrollmentUseCases, EnrollmentWebMapper enrollmentWebMapper) {
        this.enrollmentUseCases = enrollmentUseCases;
        this.enrollmentWebMapper = enrollmentWebMapper;
    }

    @PostMapping("/students/{studentId}/courses/{courseId}")
    @ResponseStatus(HttpStatus.CREATED)
    public EnrollmentResponse enroll(@PathVariable UUID studentId, @PathVariable UUID courseId) {
        Enrollment enrollment = enrollmentUseCases.enroll(studentId, courseId);
        return enrollmentWebMapper.toResponse(enrollment);
    }
}
