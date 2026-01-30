package com.example.enrollment.application.usecase.student;

import com.example.enrollment.domain.model.Student;
import com.example.enrollment.domain.repository.StudentRepository;

import java.util.List;

public class ListStudentsUseCase {
    private final StudentRepository studentRepository;

    public ListStudentsUseCase(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    public List<Student> execute() {
        return studentRepository.findAll();
    }
}
