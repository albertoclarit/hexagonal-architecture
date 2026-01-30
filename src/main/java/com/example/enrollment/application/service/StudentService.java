package com.example.enrollment.application.service;

import com.example.enrollment.application.exception.ConflictException;
import com.example.enrollment.application.exception.NotFoundException;
import com.example.enrollment.application.port.inbound.StudentUseCases;
import com.example.enrollment.application.port.outbound.StudentPersistencePort;
import com.example.enrollment.domain.model.Student;

import java.util.List;
import java.util.UUID;

public class StudentService implements StudentUseCases {

    private final StudentPersistencePort studentRepository;

    public StudentService(StudentPersistencePort studentRepository) {
        this.studentRepository = studentRepository;
    }

    @Override
    public Student create(String firstName, String lastName, String email) {
        if (studentRepository.existsByEmail(email)) {
            throw new ConflictException("Student email already exists: " + email);
        }
        Student student = new Student(UUID.randomUUID(), firstName, lastName, email);
        return studentRepository.save(student);
    }

    @Override
    public Student get(UUID studentId) {
        return studentRepository.findById(studentId)
                .orElseThrow(() -> new NotFoundException("Student not found: " + studentId));
    }

    @Override
    public List<Student> list() {
        return studentRepository.findAll();
    }

    @Override
    public Student update(UUID studentId, String firstName, String lastName, String email) {
        Student existing = studentRepository.findById(studentId)
                .orElseThrow(() -> new NotFoundException("Student not found: " + studentId));

        if (!existing.email().equalsIgnoreCase(email) && studentRepository.existsByEmail(email)) {
            throw new ConflictException("Student email already exists: " + email);
        }

        Student updated = existing.withUpdatedProfile(firstName, lastName, email);
        return studentRepository.save(updated);
    }

    @Override
    public void delete(UUID studentId) {
        studentRepository.deleteById(studentId);
    }
}
