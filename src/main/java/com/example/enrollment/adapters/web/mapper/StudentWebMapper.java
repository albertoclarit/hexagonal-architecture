package com.example.enrollment.adapters.web.mapper;

import com.example.enrollment.adapters.web.dto.StudentResponse;
import com.example.enrollment.domain.model.Student;

public final class StudentWebMapper {
    private StudentWebMapper() {
    }

    public static StudentResponse toResponse(Student student) {
        return new StudentResponse(student.id(), student.firstName(), student.lastName(), student.email());
    }
}
