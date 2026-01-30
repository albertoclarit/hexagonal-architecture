package com.example.enrollment.application.usecase.student;

import com.example.enrollment.application.exception.ConflictException;
import com.example.enrollment.application.exception.NotFoundException;
import com.example.enrollment.domain.model.Student;
import com.example.enrollment.domain.repository.StudentRepository;

import java.util.UUID;

public class UpdateStudentUseCase {
    private final StudentRepository studentRepository;

    public UpdateStudentUseCase(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    public Student execute(UUID studentId, String firstName, String lastName, String email) {
        Student existing = studentRepository.findById(studentId)
                .orElseThrow(() -> new NotFoundException("Student not found: " + studentId));

        if (!existing.email().equalsIgnoreCase(email) && studentRepository.existsByEmail(email)) {
            throw new ConflictException("Student email already exists: " + email);
        }

        Student updated = existing.withUpdatedProfile(firstName, lastName, email);
        return studentRepository.save(updated);
    }
}
