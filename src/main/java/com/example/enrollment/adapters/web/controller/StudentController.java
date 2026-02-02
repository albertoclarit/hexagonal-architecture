package com.example.enrollment.adapters.web.controller;

import com.example.enrollment.adapters.web.dto.StudentCreateRequest;
import com.example.enrollment.adapters.web.dto.StudentResponse;
import com.example.enrollment.adapters.web.dto.StudentUpdateRequest;
import com.example.enrollment.adapters.web.mapper.StudentWebMapper;
import com.example.enrollment.application.port.inbound.StudentUseCases;
import com.example.enrollment.domain.model.Student;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/students")
public class StudentController {

    private final StudentUseCases studentUseCases;
    private final StudentWebMapper studentWebMapper;

    public StudentController(
            StudentUseCases studentUseCases,
            StudentWebMapper studentWebMapper
    ) {
        this.studentUseCases = studentUseCases;
        this.studentWebMapper = studentWebMapper;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public StudentResponse create(@Valid @RequestBody StudentCreateRequest request) {
        Student created = studentUseCases.create(request.firstName(), request.lastName(), request.email());
        return studentWebMapper.toResponse(created);
    }

    @GetMapping("/{studentId}")
    public StudentResponse get(@PathVariable UUID studentId) {
        return studentWebMapper.toResponse(studentUseCases.get(studentId));
    }

    @GetMapping
    public List<StudentResponse> list() {
        return studentUseCases.list().stream().map(studentWebMapper::toResponse).toList();
    }

    @PutMapping("/{studentId}")
    public StudentResponse update(@PathVariable UUID studentId, @Valid @RequestBody StudentUpdateRequest request) {
        Student updated = studentUseCases.update(studentId, request.firstName(), request.lastName(), request.email());
        return studentWebMapper.toResponse(updated);
    }

    @DeleteMapping("/{studentId}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable UUID studentId) {
        studentUseCases.delete(studentId);
    }
}
