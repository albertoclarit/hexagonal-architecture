package com.example.enrollment.adapters.persistence.adapter;

import com.example.enrollment.application.port.outbound.StudentPersistencePort;
import com.example.enrollment.adapters.persistence.mapper.StudentMapStruct;
import com.example.enrollment.adapters.persistence.springdata.StudentJpaRepository;
import com.example.enrollment.domain.model.Student;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public class StudentRepositoryJpaAdapter implements StudentPersistencePort {

    private final StudentJpaRepository studentJpaRepository;
    private final StudentMapStruct studentMapper;

    public StudentRepositoryJpaAdapter(StudentJpaRepository studentJpaRepository, StudentMapStruct studentMapper) {
        this.studentJpaRepository = studentJpaRepository;
        this.studentMapper = studentMapper;
    }

    @Override
    public Student save(Student student) {
        return studentMapper.toDomain(studentJpaRepository.save(studentMapper.toEntity(student)));
    }

    @Override
    public Optional<Student> findById(UUID id) {
        return studentJpaRepository.findById(id).map(studentMapper::toDomain);
    }

    @Override
    public List<Student> findAll() {
        return studentJpaRepository.findAll().stream().map(studentMapper::toDomain).toList();
    }

    @Override
    public boolean existsByEmail(String email) {
        return studentJpaRepository.existsByEmailIgnoreCase(email);
    }

    @Override
    public void deleteById(UUID id) {
        studentJpaRepository.deleteById(id);
    }
}
