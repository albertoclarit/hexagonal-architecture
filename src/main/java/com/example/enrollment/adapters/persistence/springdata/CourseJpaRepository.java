package com.example.enrollment.adapters.persistence.springdata;

import com.example.enrollment.adapters.persistence.entity.CourseEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface CourseJpaRepository extends JpaRepository<CourseEntity, UUID> {
    boolean existsByCodeIgnoreCase(String code);
}
