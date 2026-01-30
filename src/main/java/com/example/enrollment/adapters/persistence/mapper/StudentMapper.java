package com.example.enrollment.adapters.persistence.mapper;

import com.example.enrollment.adapters.persistence.entity.StudentEntity;
import com.example.enrollment.domain.model.Student;

public final class StudentMapper {
    private StudentMapper() {
    }

    public static StudentEntity toEntity(Student student) {
        return new StudentEntity(student.id(), student.firstName(), student.lastName(), student.email());
    }

    public static Student toDomain(StudentEntity entity) {
        return new Student(entity.getId(), entity.getFirstName(), entity.getLastName(), entity.getEmail());
    }
}
