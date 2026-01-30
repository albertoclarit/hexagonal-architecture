package com.example.enrollment.application.usecase.student;

import com.example.enrollment.application.exception.ConflictException;
import com.example.enrollment.domain.model.Student;
import com.example.enrollment.domain.repository.StudentRepository;

import java.util.UUID;

public class CreateStudentUseCase {
    private final StudentRepository studentRepository;

    public CreateStudentUseCase(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    public Student execute(String firstName, String lastName, String email) {
        if (studentRepository.existsByEmail(email)) {
            throw new ConflictException("Student email already exists: " + email);
        }

        Student student = new Student(UUID.randomUUID(), firstName, lastName, email);
        return studentRepository.save(student);
    }
}
