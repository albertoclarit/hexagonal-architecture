package com.example.enrollment.adapters.web.controller;

import com.example.enrollment.adapters.web.dto.CourseCreateRequest;
import com.example.enrollment.adapters.web.dto.CourseResponse;
import com.example.enrollment.adapters.web.dto.CourseUpdateRequest;
import com.example.enrollment.adapters.web.dto.StudentResponse;
import com.example.enrollment.adapters.web.mapper.CourseWebMapper;
import com.example.enrollment.adapters.web.mapper.StudentWebMapper;
import com.example.enrollment.application.port.inbound.CourseUseCases;
import com.example.enrollment.application.port.inbound.EnrollmentUseCases;
import com.example.enrollment.domain.model.Course;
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
@RequestMapping("/courses")
public class CourseController {

    private final CourseUseCases courseUseCases;
    private final EnrollmentUseCases enrollmentUseCases;
    private final CourseWebMapper courseWebMapper;
    private final StudentWebMapper studentWebMapper;

    public CourseController(
            CourseUseCases courseUseCases,
            EnrollmentUseCases enrollmentUseCases,
            CourseWebMapper courseWebMapper,
            StudentWebMapper studentWebMapper
    ) {
        this.courseUseCases = courseUseCases;
        this.enrollmentUseCases = enrollmentUseCases;
        this.courseWebMapper = courseWebMapper;
        this.studentWebMapper = studentWebMapper;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public CourseResponse create(@Valid @RequestBody CourseCreateRequest request) {
        Course created = courseUseCases.create(request.code(), request.title());
        return courseWebMapper.toResponse(created);
    }

    @GetMapping("/{courseId}")
    public CourseResponse get(@PathVariable UUID courseId) {
        return courseWebMapper.toResponse(courseUseCases.get(courseId));
    }

    @GetMapping
    public List<CourseResponse> list() {
        return courseUseCases.list().stream().map(courseWebMapper::toResponse).toList();
    }

    @PutMapping("/{courseId}")
    public CourseResponse update(@PathVariable UUID courseId, @Valid @RequestBody CourseUpdateRequest request) {
        Course updated = courseUseCases.update(courseId, request.code(), request.title());
        return courseWebMapper.toResponse(updated);
    }

    @DeleteMapping("/{courseId}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable UUID courseId) {
        courseUseCases.delete(courseId);
    }

    @GetMapping("/{courseId}/students")
    public List<StudentResponse> listStudents(@PathVariable UUID courseId) {
        List<Student> students = enrollmentUseCases.listStudentsInCourse(courseId);
        return students.stream().map(studentWebMapper::toResponse).toList();
    }
}
