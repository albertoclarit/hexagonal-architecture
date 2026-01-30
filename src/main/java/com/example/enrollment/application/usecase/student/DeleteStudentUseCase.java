package com.example.enrollment.application.usecase.student;

import com.example.enrollment.domain.repository.StudentRepository;

import java.util.UUID;

public class DeleteStudentUseCase {
    private final StudentRepository studentRepository;

    public DeleteStudentUseCase(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    public void execute(UUID studentId) {
        studentRepository.deleteById(studentId);
    }
}
