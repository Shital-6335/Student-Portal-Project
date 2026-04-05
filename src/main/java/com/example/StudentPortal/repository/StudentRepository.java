package com.example.StudentPortal.repository;





import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import com.example.StudentPortal.entity.Student;

import java.util.Optional;

@Repository
public interface StudentRepository extends MongoRepository<Student, String> {
    
    // Standard CRUD methods are already included:
    // .findAll() -> Gets all students
    // .save()    -> Adds or updates a student
    // .deleteById(String id) -> Removes a student
    
    // Optional: Find a student by their custom Student ID string
    Optional<Student> findByStudentId(String studentId);
}
