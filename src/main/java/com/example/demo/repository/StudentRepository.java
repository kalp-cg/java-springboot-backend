package com.example.demo.repository;

import com.example.demo.entity.Student;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StudentRepository extends JpaRepository<Student, Long> {

    boolean existsByRollNoIgnoreCase(String rollNo);

    boolean existsByEmailIgnoreCase(String email);

    Optional<Student> findByRollNoIgnoreCase(String rollNo);
}
