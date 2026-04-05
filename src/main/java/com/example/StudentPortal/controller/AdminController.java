package com.example.StudentPortal.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.example.StudentPortal.entity.Student;
import com.example.StudentPortal.service.AdminService;
import java.util.List;

@RestController
@RequestMapping("/api/applications") // This is the base path
@CrossOrigin(origins = "http://localhost:3000") 
public class AdminController {

    @Autowired
    private AdminService adminService;

    // 1. Get all applications for the table
    @GetMapping
    public ResponseEntity<List<Student>> getAll() {
        return ResponseEntity.ok(adminService.getAllApplications());
    }

    // 2. Get a single student's status by email
    @GetMapping("/student/{email}")
    public ResponseEntity<Student> getStudentStatus(@PathVariable String email) {
        Student student = adminService.findByEmail(email);
        if (student != null) {
            return ResponseEntity.ok(student);
        }
        return ResponseEntity.notFound().build();
    }

    // 3. Update Status (PATCH) - Triggered by Approve/Reject buttons
    // Request: PATCH /api/applications/{id}?status=APPROVED
    @PatchMapping("/{id}")
    public ResponseEntity<?> updateStatus(@PathVariable String id, @RequestParam String status) {
        try {
            Student updatedApp = adminService.updateApplicationStatus(id, status);
            return ResponseEntity.ok(updatedApp);
        } catch (Exception e) {
            // Returns 404 if the ID is not found in MongoDB
            return ResponseEntity.status(404).body(e.getMessage());
        }
    }

    // 4. Delete Application
    @DeleteMapping("/{id}")
    public ResponseEntity<?> delete(@PathVariable String id) {
        try {
            adminService.deleteApplication(id);
            return ResponseEntity.ok("Deleted successfully");
        } catch (Exception e) {
            return ResponseEntity.status(500).body("Error deleting record");
        }
    }
}