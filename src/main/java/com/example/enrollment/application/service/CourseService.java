package com.example.enrollment.application.service;

import com.example.enrollment.application.exception.ConflictException;
import com.example.enrollment.application.exception.NotFoundException;
import com.example.enrollment.application.port.inbound.CourseUseCases;
import com.example.enrollment.application.port.outbound.CoursePersistencePort;
import com.example.enrollment.domain.model.Course;

import java.util.List;
import java.util.UUID;

public class CourseService implements CourseUseCases {

    private final CoursePersistencePort courseRepository;

    public CourseService(CoursePersistencePort courseRepository) {
        this.courseRepository = courseRepository;
    }

    @Override
    public Course create(String code, String title) {
        if (courseRepository.existsByCode(code)) {
            throw new ConflictException("Course code already exists: " + code);
        }

        Course course = new Course(UUID.randomUUID(), code, title);
        return courseRepository.save(course);
    }

    @Override
    public Course get(UUID courseId) {
        return courseRepository.findById(courseId)
                .orElseThrow(() -> new NotFoundException("Course not found: " + courseId));
    }

    @Override
    public List<Course> list() {
        return courseRepository.findAll();
    }

    @Override
    public Course update(UUID courseId, String code, String title) {
        Course existing = courseRepository.findById(courseId)
                .orElseThrow(() -> new NotFoundException("Course not found: " + courseId));

        if (!existing.code().equalsIgnoreCase(code) && courseRepository.existsByCode(code)) {
            throw new ConflictException("Course code already exists: " + code);
        }

        Course updated = existing.withUpdatedDetails(code, title);
        return courseRepository.save(updated);
    }

    @Override
    public void delete(UUID courseId) {
        courseRepository.deleteById(courseId);
    }
}
