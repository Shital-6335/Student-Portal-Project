package com.example.StudentPortal.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional; // Added for data consistency

import com.example.StudentPortal.entity.Student;
import com.example.StudentPortal.repository.AdminRepository;

import java.util.List;
import java.util.Optional;

@Service
public class AdminService {

    @Autowired
    private AdminRepository appRepository;

    /**
     * Retrieves all applications from MongoDB for the Admin Dashboard.
     */
    public List<Student> getAllApplications() {
        return appRepository.findAll();
    }

    /**
     * Finds a specific student application using their unique email.
     * This is critical for the Student Portal to load the correct status.
     */
    public Student findByEmail(String email) {
        return appRepository.findByEmail(email).orElse(null);
    }

    /**
     * Updates the status of an application.
     * Uses @Transactional to ensure the 'save' operation completes fully.
     */
    @Transactional
    public Student updateApplicationStatus(String id, String status) {
        Optional<Student> appOptional = appRepository.findById(id);
        
        if (appOptional.isPresent()) {
            Student app = appOptional.get();
            
            // Standardize status to UPPERCASE (APPROVED / REJECTED / PENDING)
            // This prevents CSS mismatch bugs in React
            app.setStatus(status.toUpperCase()); 
            
            // Persist the change to MongoDB
            return appRepository.save(app);
        }
        
        throw new RuntimeException("Application not found with id: " + id);
    }

    /**
     * Permanently removes an application record.
     */
    @Transactional
    public void deleteApplication(String id) {
        appRepository.deleteById(id);
    }
}