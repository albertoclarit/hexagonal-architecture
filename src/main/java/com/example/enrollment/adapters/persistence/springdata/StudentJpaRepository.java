package com.example.enrollment.adapters.persistence.springdata;

import com.example.enrollment.adapters.persistence.entity.StudentEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface StudentJpaRepository extends JpaRepository<StudentEntity, UUID> {
    boolean existsByEmailIgnoreCase(String email);
}
