package com.example.StudentPortal.service;







import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.StudentPortal.entity.Student;
import com.example.StudentPortal.repository.StudentRepository;

import java.util.List;
import java.util.Optional;

@Service
public class StudentService {

    @Autowired
    private StudentRepository studentRepository;

    // 1. Fetch all student records for the React Dashboard
    public List<Student> getAllStudents() {
        return studentRepository.findAll();
    }

    // 2. Save a new student record from the Application Form
    public Student saveStudent(Student student) {
        return studentRepository.save(student);
    }

    // 3. Delete a student record by MongoDB ID
    public void deleteStudent(String id) {
        studentRepository.deleteById(id);
    }

    // 4. Optional: Find a single student by ID (Useful for future 'Edit' features)
    public Optional<Student> getStudentById(String id) {
        return studentRepository.findById(id);
    }

	public  Optional<Student> findByEmail(String email) {
		return studentRepository.findById(email);
	}

	
	}

