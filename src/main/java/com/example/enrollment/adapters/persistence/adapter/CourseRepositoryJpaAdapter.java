package com.example.enrollment.adapters.persistence.adapter;

import com.example.enrollment.application.port.outbound.CoursePersistencePort;
import com.example.enrollment.adapters.persistence.mapper.CourseMapStruct;
import com.example.enrollment.adapters.persistence.springdata.CourseJpaRepository;
import com.example.enrollment.domain.model.Course;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public class CourseRepositoryJpaAdapter implements CoursePersistencePort {

    private final CourseJpaRepository courseJpaRepository;
    private final CourseMapStruct courseMapper;

    public CourseRepositoryJpaAdapter(CourseJpaRepository courseJpaRepository, CourseMapStruct courseMapper) {
        this.courseJpaRepository = courseJpaRepository;
        this.courseMapper = courseMapper;
    }

    @Override
    public Course save(Course course) {
        return courseMapper.toDomain(courseJpaRepository.save(courseMapper.toEntity(course)));
    }

    @Override
    public Optional<Course> findById(UUID id) {
        return courseJpaRepository.findById(id).map(courseMapper::toDomain);
    }

    @Override
    public List<Course> findAll() {
        return courseJpaRepository.findAll().stream().map(courseMapper::toDomain).toList();
    }

    @Override
    public boolean existsByCode(String code) {
        return courseJpaRepository.existsByCodeIgnoreCase(code);
    }

    @Override
    public void deleteById(UUID id) {
        courseJpaRepository.deleteById(id);
    }
}
