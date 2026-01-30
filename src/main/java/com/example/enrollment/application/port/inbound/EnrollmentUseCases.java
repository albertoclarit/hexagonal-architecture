package com.example.enrollment.application.port.inbound;

import com.example.enrollment.domain.model.Enrollment;
import com.example.enrollment.domain.model.Student;

import java.util.List;
import java.util.UUID;

public interface EnrollmentUseCases {
    Enrollment enroll(UUID studentId, UUID courseId);

    List<Student> listStudentsInCourse(UUID courseId);
}
