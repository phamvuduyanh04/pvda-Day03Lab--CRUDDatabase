package com.k22cnt3.pvda.day03.repository;
import com.k22cnt3.pvda.day03.entity.Student;
import
        org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
@Repository
public interface StudentRepository extends
        JpaRepository<Student, Long> {
}