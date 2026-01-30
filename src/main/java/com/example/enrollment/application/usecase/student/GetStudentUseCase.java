package com.example.enrollment.application.usecase.student;

import com.example.enrollment.application.exception.NotFoundException;
import com.example.enrollment.domain.model.Student;
import com.example.enrollment.domain.repository.StudentRepository;

import java.util.UUID;

public class GetStudentUseCase {
    private final StudentRepository studentRepository;

    public GetStudentUseCase(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    public Student execute(UUID studentId) {
        return studentRepository.findById(studentId)
                .orElseThrow(() -> new NotFoundException("Student not found: " + studentId));
    }
}
