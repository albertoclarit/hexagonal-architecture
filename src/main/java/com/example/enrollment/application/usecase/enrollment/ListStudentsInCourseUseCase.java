package com.example.enrollment.application.usecase.enrollment;

import com.example.enrollment.application.exception.NotFoundException;
import com.example.enrollment.domain.model.Student;
import com.example.enrollment.domain.repository.CourseRepository;
import com.example.enrollment.domain.repository.EnrollmentRepository;
import com.example.enrollment.domain.repository.StudentRepository;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class ListStudentsInCourseUseCase {
    private final CourseRepository courseRepository;
    private final EnrollmentRepository enrollmentRepository;
    private final StudentRepository studentRepository;

    public ListStudentsInCourseUseCase(
            CourseRepository courseRepository,
            EnrollmentRepository enrollmentRepository,
            StudentRepository studentRepository
    ) {
        this.courseRepository = courseRepository;
        this.enrollmentRepository = enrollmentRepository;
        this.studentRepository = studentRepository;
    }

    public List<Student> execute(UUID courseId) {
        if (courseRepository.findById(courseId).isEmpty()) {
            throw new NotFoundException("Course not found: " + courseId);
        }

        List<Student> students = new ArrayList<>();
        enrollmentRepository.findByCourseId(courseId)
                .forEach(enrollment -> studentRepository.findById(enrollment.studentId()).ifPresent(students::add));

        return students;
    }
}
