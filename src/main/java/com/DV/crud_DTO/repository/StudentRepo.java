package com.DV.crud_DTO.repository;

import com.DV.crud_DTO.Entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StudentRepo extends JpaRepository<Student,Long> {
    boolean existsByEmail(String email);
}
