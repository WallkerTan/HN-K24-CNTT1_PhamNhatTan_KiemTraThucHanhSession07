package com.example.java_web_service_20_5_2026.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.example.java_web_service_20_5_2026.model.entity.Student;

@Repository
public interface StudentRepository extends JpaRepository<Student, Long> {
    Page<Student> findByFullnameContains(String fullname, Pageable pageable);
}
