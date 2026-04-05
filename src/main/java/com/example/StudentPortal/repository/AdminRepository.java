package com.example.StudentPortal.repository;




import java.util.Optional;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import com.example.StudentPortal.entity.Student;

@Repository
public interface AdminRepository extends MongoRepository<Student, String> {
    // You can add custom finders here if needed, e.g.:
    // List<StudentApplication> findByStatus(String status);
	Optional<Student> findByEmail(String email);
}